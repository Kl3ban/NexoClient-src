#version 330

#moj_import <minecraft:globals.glsl>

uniform sampler2D InSampler;

layout(std140) uniform SamplerInfo {
    vec2 OutSize;
    vec2 InSize;
};

layout(std140) uniform HandConfig {
    float Mode;
};

in vec2 texCoord;

out vec4 fragColor;

// ShaderEffects: wygląd przedmiotów w rękach. InSampler = sylwetki przedmiotów w kolorze z ustawień (w środku alfa 1,
// poza nimi zera). Dwa najniższe bity R, G i B niosą siłę efektu (kod: FireSize). Wymiary w pikselach ekranu 1080p.
// Mode: 0 poświata, 1 kontur, 2 chams, 3 tęcza, 4 galaktyka, 5 hologram.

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

float fbm(vec2 p) {
    float v = 0.0, a = 0.5;
    for (int i = 0; i < 4; i++) {
        v += a * noise(p);
        p = p * 2.03 + vec2(17.1, 9.4);
        a *= 0.5;
    }
    return v;
}

vec3 hue(float h) {
    return clamp(abs(mod(h * 6.0 + vec3(0.0, 4.0, 2.0), 6.0) - 3.0) - 1.0, 0.0, 1.0);
}

vec4 body(vec2 offset, vec2 px) {
    return texture(InSampler, texCoord + offset * px);
}

vec4 pixel(vec2 offset, vec2 px) {
    ivec2 size = ivec2(InSize);
    return texelFetch(InSampler, clamp(ivec2((texCoord + offset * px) * InSize), ivec2(0), size - 1), 0);
}

void main() {
    float unit = InSize.y / 1080.0;
    vec2 px = unit / InSize;
    float time = GameTime * 1200.0;
    int mode = int(Mode + 0.5);
    vec4 here = texture(InSampler, texCoord);
    float inside = smoothstep(0.35, 0.65, here.a);

    // otoczenie: wąski pierścień (kontur), szerszy (poświata) i kolor najbliższej sylwetki
    float ring = here.a, glow = 0.0, weight = here.a;
    vec3 sum = here.rgb;
    vec2 inner = vec2(0.0);
    float innerA = here.a;
    for (int i = 0; i < 12; i++) {
        float angle = float(i) * 0.5235988;
        vec2 dir = vec2(cos(angle), sin(angle));
        vec4 a = body(dir * max(1.6, 1.0 / unit), px);
        vec4 b = body(dir * 7.0, px);
        vec4 c = body(dir * 15.0, px);
        ring += a.a;
        glow += b.a * 0.6 + c.a * 0.4;
        sum += a.rgb + b.rgb + c.rgb;
        weight += a.a + b.a + c.a;
        if (c.a > innerA) {
            innerA = c.a;
            inner = dir * 15.0;
        }
        if (b.a > innerA) {
            innerA = b.a;
            inner = dir * 7.0;
        }
    }
    if (weight < 0.001) discard;
    vec3 color = sum / weight;
    ring /= 13.0;
    glow /= 12.0;
    float line = clamp(4.0 * ring * (1.0 - ring) * 1.3, 0.0, 1.0);

    // siła z bitów koloru (z piksela wewnątrz sylwetki)
    vec4 src = pixel(here.a > 0.99 ? vec2(0.0) : inner, px);
    float power = 0.75;
    if (src.a > 0.99) {
        ivec3 bits = ivec3(src.rgb * 255.0 + 0.5) & 3;
        power = float(bits.r * 16 + bits.g * 4 + bits.b) / 63.0;
        power = max(0.08, power * power);
    }

    vec2 p = texCoord * InSize / unit; // piksele ekranu 1080p
    float outside = 1.0 - inside;
    vec3 rgb = color;
    float alpha = 0.0;

    if (mode == 0) {
        // poświata: miękki blask wokół i lekko podświetlony przedmiot
        float halo = glow * outside;
        float pulse = 0.85 + 0.15 * sin(time * 2.4);
        rgb = mix(color, vec3(1.0), 0.18 * inside + 0.25 * line);
        alpha = max(inside * 0.22, max(line * 0.9, halo * 1.6 * pulse));
    } else if (mode == 1) {
        // kontur: ostra linia z przesuwającym się błyskiem
        float sweep = 0.5 + 0.5 * sin((p.x + p.y) * 0.025 - time * 3.0);
        rgb = mix(color, vec3(1.0), 0.45 * sweep * sweep * sweep);
        alpha = max(line, inside * 0.06);
    } else if (mode == 2) {
        // chams: przedmiot zalany kolorem, jaśniejszy brzeg
        float shade = 0.82 + 0.18 * (1.0 - texCoord.y);
        rgb = mix(color * shade, vec3(1.0), line * 0.35);
        alpha = max(inside * 0.85, line);
    } else if (mode == 3) {
        // tęcza płynąca po przedmiocie
        vec3 rainbow = hue(fract((p.x * 0.7 + p.y) * 0.0022 - time * 0.22));
        rgb = mix(rainbow, vec3(1.0), 0.2 * line);
        alpha = max(inside * 0.62, max(line, glow * outside * 0.9));
    } else if (mode == 4) {
        // galaktyka: mgławica i migające gwiazdy w środku, poświata w kolorze z ustawień
        vec2 q = p * 0.006 + vec2(time * 0.02, -time * 0.013);
        float n = fbm(q * 3.0);
        float n2 = fbm(q * 5.0 + 7.3);
        vec3 deep = vec3(0.03, 0.01, 0.09);
        vec3 nebula = mix(deep, color * 0.9, smoothstep(0.35, 0.85, n));
        nebula = mix(nebula, vec3(0.25, 0.55, 1.0) * 0.8, smoothstep(0.55, 0.95, n2) * 0.6);
        vec2 cell = floor(p / 9.0);
        vec2 local = fract(p / 9.0) - 0.5;
        float r = hash(cell);
        vec2 off = vec2(hash(cell + 3.1), hash(cell + 7.7)) - 0.5;
        float star = r > 0.86 ? smoothstep(0.16, 0.0, length(local - off * 0.6)) : 0.0;
        star *= 0.55 + 0.45 * sin(time * (2.0 + r * 5.0) + r * 40.0);
        rgb = nebula + vec3(star);
        rgb = mix(rgb, color * 1.2 + 0.2, line * 0.8);
        alpha = max(inside * 0.92, max(line, glow * outside * 0.8));
        if (inside < 0.5) rgb = mix(color, vec3(1.0), 0.15);
    } else {
        // hologram: linie skanu, przesuwający się pas i lekkie migotanie
        float scan = 0.5 + 0.5 * sin(p.y * 1.4 - time * 9.0);
        float band = smoothstep(0.0, 0.08, 0.08 - abs(fract(p.y * 0.0035 - time * 0.35) - 0.5) + 0.04);
        float flicker = 0.9 + 0.1 * noise(vec2(time * 17.0, 0.0));
        rgb = mix(color, vec3(0.85, 1.0, 1.0), 0.25 * band + 0.3 * line);
        alpha = max(inside * (0.28 + 0.3 * scan + 0.35 * band) * flicker, max(line, glow * outside * 0.55));
    }

    fragColor = vec4(rgb, clamp(alpha * power, 0.0, 1.0));
}
