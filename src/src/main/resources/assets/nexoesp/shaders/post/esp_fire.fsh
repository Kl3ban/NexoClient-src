#version 330

#moj_import <minecraft:globals.glsl>

uniform sampler2D InSampler;

layout(std140) uniform SamplerInfo {
    vec2 OutSize;
    vec2 InSize;
};

layout(std140) uniform FireConfig {
    float Height;
    float Power;
};

in vec2 texCoord;

out vec4 fragColor;

// Obwódka sylwetki i lekki ogień, który z niej leci w górę (ESP i przedmioty w rękach).
// InSampler = sylwetki w ich kolorze: w środku alfa 1, poza nimi same zera, więc na wygładzonej krawędzi kolor jest już
// przemnożony przez alfę. Dwa najniższe bity R, G i B niosą wielkość płomieni tego bytu (kod: FireSize), bo każdy
// jest w innej odległości. Wymiary liczymy w pikselach ekranu o wysokości 1080.

const int STEPS = 20;

float hash(vec2 p) {
    p = fract(p * vec2(123.34, 456.21));
    p += dot(p, p + 45.32);
    return fract(p.x * p.y);
}

float noise(vec2 p) {
    vec2 i = floor(p);
    vec2 f = fract(p);
    f = f * f * (3.0 - 2.0 * f);
    return mix(mix(hash(i), hash(i + vec2(1.0, 0.0)), f.x), mix(hash(i + vec2(0.0, 1.0)), hash(i + vec2(1.0, 1.0)), f.x), f.y);
}

vec4 body(vec2 offset, vec2 px) {
    return texture(InSampler, texCoord + offset * px);
}

// pojedynczy piksel bez wygładzania: prawdziwy kolor i zapisana w nim wielkość
vec4 pixel(vec2 offset, vec2 px) {
    ivec2 size = ivec2(InSize);
    return texelFetch(InSampler, clamp(ivec2((texCoord + offset * px) * InSize), ivec2(0), size - 1), 0);
}

// czy w tym miejscu (albo tuż obok, żeby język ognia był szerszy od krawędzi) jest sylwetka
float touch(vec2 at, float side, vec2 px) {
    return max(body(at, px).a, max(body(at - vec2(side, 0.0), px).a, body(at + vec2(side, 0.0), px).a));
}

float sideAt(float down) {
    return 0.5 + down * 0.32;
}

// języki ognia: x = długość, y = drobne szczegóły; f zagęszcza je dla małych (dalekich) sylwetek
vec2 tongues(vec2 p, float sway, float time, float f) {
    return vec2(noise(vec2(p.x * 0.085 * f + sway * 1.2, p.y * 0.016 * f - time * 1.9)), noise(vec2(p.x * 0.19 * f, p.y * 0.052 * f - time * 3.4)));
}

void main() {
    float unit = InSize.y / 1080.0;
    vec2 px = unit / InSize;
    vec4 here = texture(InSampler, texCoord);

    // linia na krawędzi: miękka, ok. 2 px na zewnątrz i 1 px do środka
    vec3 ringColor = here.rgb;
    float ring = here.a;
    for (int i = 0; i < 8; i++) {
        float angle = float(i) * 0.7853982;
        vec4 s = body(vec2(cos(angle), sin(angle)) * max(1.6, 1.0 / unit), px);
        ringColor += s.rgb;
        ring += s.a;
    }
    vec3 color = ring > 0.001 ? ringColor / ring : vec3(0.0);
    ring /= 9.0;
    float line = clamp(4.0 * ring * (1.0 - ring) * 1.25, 0.0, 1.0);

    // ogień: szukamy krawędzi pod tym pikselem; im niżej jest, tym bliżej końca płomyka jesteśmy
    float flame = 0.0;
    if (here.a < 0.5) {
        float time = GameTime * 1200.0;
        vec2 p = texCoord * InSize / unit;
        float sway = noise(vec2(p.x * 0.021, p.y * 0.026 - time * 1.5)) - 0.5;
        float reach = Height * 1.45;
        float before = 0.0;
        for (int i = 1; i <= STEPS; i++) {
            float t = float(i) / float(STEPS);
            float down = reach * t * t; // blisko gęsto (małe sylwetki), dalej rzadziej
            vec2 at = vec2(sway * down * 0.9, -down);
            if (touch(at, sideAt(down), px) <= 0.5) {
                before = down;
                continue;
            }
            // dokładne miejsce krawędzi, żeby w płomieniu nie było schodków
            float near = before, far = down;
            for (int j = 0; j < 4; j++) {
                float mid = (near + far) * 0.5;
                if (touch(vec2(sway * mid * 0.9, -mid), sideAt(mid), px) > 0.5) far = mid; else near = mid;
            }
            at = vec2(sway * far * 0.9, -far - 0.75 / unit);
            float side = sideAt(far);
            vec4 hit = pixel(at, px);
            float share = 1.0;
            if (hit.a < 0.5) {
                vec4 l = pixel(at - vec2(side, 0.0), px), r = pixel(at + vec2(side, 0.0), px);
                hit = l.a > r.a ? l : r;
                share = 0.8;
            }
            if (hit.a < 0.5) {
                before = down;
                continue;
            }
            ivec3 bits = ivec3(hit.rgb * 255.0 + 0.5) & 3;
            float size = float(bits.r * 16 + bits.g * 4 + bits.b) / 63.0;
            size = max(0.03, size * size);
            if (far < Height * size * 1.45) {
                float octave = log2(1.0 / size);
                float f = exp2(floor(octave));
                vec2 n = mix(tongues(p, sway, time, f), tongues(p, sway, time, f * 2.0), smoothstep(0.0, 1.0, fract(octave)));
                float height = Height * size * (0.18 + 1.0 * n.x * n.x + 0.27 * n.y);
                float life = clamp(1.0 - far / max(0.5, height), 0.0, 1.0);
                flame = life * sqrt(life) * share * (0.55 + 0.6 * n.y);
                color = mix(hit.rgb, color, clamp(line * 2.0, 0.0, 1.0));
                // u nasady jaśniej, jak w prawdziwym ogniu
                color = mix(color, vec3(1.0), 0.38 * life * life * life);
            }
            break;
        }
    }
    float alpha = clamp(max(line, flame), 0.0, 1.0) * Power;
    fragColor = vec4(color, alpha);
}