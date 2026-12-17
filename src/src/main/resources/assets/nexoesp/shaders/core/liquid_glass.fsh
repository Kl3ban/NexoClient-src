#version 330

uniform sampler2D Sampler0;

in vec2 local;
in vec2 screenUv;
in vec4 tint;
in vec3 rimColor;
flat in vec2 halfSize;
flat in float radius;
flat in int mode;
flat in float fade;
flat in float phase;

out vec4 fragColor;

const vec2 LIGHT = vec2(-0.5523, -0.8336);

float roundBox(vec2 p) {
    vec2 q = abs(p) - halfSize + radius;
    return length(max(q, 0.0)) + min(max(q.x, q.y), 0.0) - radius;
}

vec2 edgeNormal(vec2 p) {
    vec2 q = abs(p) - halfSize + radius;
    vec2 n = (q.x > 0.0 && q.y > 0.0) ? normalize(q) : (q.x > q.y ? vec2(1.0, 0.0) : vec2(0.0, 1.0));
    return n * vec2(p.x < 0.0 ? -1.0 : 1.0, p.y < 0.0 ? -1.0 : 1.0);
}

vec3 scene(vec2 uv) {
    return texture(Sampler0, clamp(uv, vec2(0.001), vec2(0.999))).rgb;
}

vec4 over(vec4 base, vec3 rgb, float a) {
    float outA = a + base.a * (1.0 - a);
    return vec4((rgb * a + base.rgb * base.a * (1.0 - a)) / max(outA, 0.0001), outA);
}

void main() {
    // pochodne liczymy przed jakimkolwiek rozgalezieniem
    float px = max(length(vec2(dFdx(local.x), dFdy(local.x))), 0.0001);
    float dux = dFdx(local.x);
    float dvy = dFdy(local.y);
    vec2 toUv = vec2(dFdx(screenUv.x) / (abs(dux) < 0.00001 ? 0.00001 : dux), dFdy(screenUv.y) / (abs(dvy) < 0.00001 ? 0.00001 : dvy));

    float d = roundBox(local);
    float cover = clamp(0.5 - d / px, 0.0, 1.0);
    float down = clamp((local.y + halfSize.y) / max(2.0 * halfSize.y, 0.001), 0.0, 1.0);

    if (mode == 2) { // gladki ksztalt: przyciski, przelaczniki, podswietlenia
        vec4 c = over(tint, vec3(1.0), 0.10 * (1.0 - down) * tint.a);
        c.a *= cover * fade;
        if (c.a <= 0.002) discard;
        fragColor = c;
        return;
    }

    float breath = 0.87 + 0.13 * sin(phase * 25.132741);

    if (mode > 3) { // samo swiatlo: promien (4) i gwiazda (5)
        vec2 q = local / halfSize;
        float core, halo;
        if (mode == 4) {
            float taper = pow(max(1.0 - q.x * q.x, 0.0), 1.4);
            float run = q.x - (fract(phase * 3.0) * 4.0 - 2.0);
            core = exp(-local.y * local.y * 5.0) * taper * (0.72 + 0.6 * exp(-run * run * 12.0));
            halo = exp(-abs(local.y) / max(halfSize.y * 0.32, 0.001)) * pow(max(1.0 - q.y * q.y, 0.0), 2.0) * taper * 0.75;
        } else {
            float r = length(q);
            float edge = pow(max(1.0 - r, 0.0), 2.0);
            float a = atan(q.y, q.x);
            float rays = pow(abs(cos(a * 3.0 + phase * 6.2831853)), 5.0);
            float cross = exp(-abs(q.y) * 24.0) * max(1.0 - abs(q.x), 0.0) + exp(-abs(q.x) * 24.0) * max(1.0 - abs(q.y), 0.0);
            core = min(exp(-r * r * 34.0) + cross * 0.7, 1.0);
            halo = edge * (0.6 + 0.55 * rays);
        }
        core = clamp(core, 0.0, 1.0);
        float a = clamp(core + halo * breath, 0.0, 1.0) * tint.a * fade;
        if (a <= 0.003) discard;
        fragColor = vec4(mix(mix(tint.rgb, vec3(1.0), 0.25), vec3(1.0), core * 0.9), a);
        return;
    }
    vec2 n = edgeNormal(local);
    float facing = dot(n, LIGHT);
    float shine = 0.16 + 0.84 * pow(abs(facing), 2.2) * (facing > 0.0 ? 1.0 : 0.55);
    float rim = smoothstep(-1.15, -0.2, d);

    if (mode == 1) { // tafla lezaca na szkle: karty modulow, pasek boczny
        vec4 c = over(tint, vec3(1.0), 0.09 * (1.0 - smoothstep(0.0, 0.7, down)));
        c = over(c, vec3(1.0), rim * shine * 0.42);
        c.a *= cover * fade;
        if (c.a <= 0.002) discard;
        fragColor = c;
        return;
    }

    // prawdziwe szklo: obraz gry zalamany przy krawedzi i lekko rozmyty
    float small = min(halfSize.x, halfSize.y);
    float bezel = min(small * 0.9, 12.0);
    float t = clamp(1.0 + d / bezel, 0.0, 1.0);
    float lens = 1.0 - sqrt(max(1.0 - t * t, 0.0));
    vec2 shift = -n * lens * bezel * 1.5;
    float blur = clamp(small * 0.1, 1.2, 4.5);
    float split = lens * 1.6;

    vec3 col = vec3(0.0);
    for (int i = 0; i < 22; i++) {
        float a = float(i) * 2.399963;
        vec2 o = vec2(cos(a), sin(a)) * sqrt((float(i) + 0.5) / 22.0) * blur;
        vec2 uv = screenUv + (shift + o) * toUv;
        if (split > 0.05) { // rozszczepienie barw na samej krawedzi
            col += vec3(scene(uv - n * split * toUv).r, scene(uv).g, scene(uv + n * split * toUv).b);
        } else {
            col += scene(uv);
        }
    }
    col /= 22.0;
    float luma = dot(col, vec3(0.2126, 0.7152, 0.0722));
    col = max(mix(vec3(luma), col, 1.25), vec3(0.0));
    col = mix(col, tint.rgb, tint.a);
    col += 0.085 * (1.0 - smoothstep(0.0, 0.55, down));
    col += 0.07 * t * t * t;
    col = mix(col, mix(vec3(1.0), rimColor, 0.3), rim * shine * 0.8);

    if (mode == 3) { // swiatlo z gory: smugi w srodku, jasny brzeg i poswiata dookola; fade = sila blasku
        vec3 light = mix(rimColor, vec3(1.0), 0.55);
        float glow = fade * breath;
        float side = local.x / halfSize.x;
        float wide = exp(-side * side * 1.6);
        vec2 ray = local + vec2(0.0, halfSize.y + 8.0 + small * 0.6);
        float angle = atan(ray.x, ray.y);
        float rays = (0.5 + 0.5 * sin(angle * 12.0 + phase * 6.2831853)) * (0.6 + 0.4 * sin(angle * 21.0 - phase * 12.5663706));
        rays = smoothstep(0.1, 0.95, rays);
        float lit = rays * wide * exp(-down * 2.4) * 0.34 + wide * exp(-down * 6.0) * 0.20;
        float top = 1.0 - down;
        col += light * lit * glow;
        col = mix(col, light, clamp(exp(min(d, 0.0) / 1.7) * (0.14 + 0.42 * top) * glow, 0.0, 1.0));
        float away = max(d, 0.0);
        float halo = exp(-away / clamp(small * 0.24, 1.5, 4.2)) * (0.22 + 0.40 * top) * glow * smoothstep(11.0, 5.0, away);
        float dark = 0.30 * exp(-max(roundBox(local - vec2(0.0, 1.0)), 0.0) / 1.8) * smoothstep(6.0, 3.0, d);
        vec4 around = over(vec4(0.0, 0.0, 0.0, dark), light, halo);
        float a = cover + (1.0 - cover) * around.a;
        if (a <= 0.002) discard;
        fragColor = vec4((min(col, vec3(1.0)) * cover + around.rgb * around.a * (1.0 - cover)) / max(a, 0.0001), a);
        return;
    }
    float shadow = 0.30 * exp(-max(roundBox(local - vec2(0.0, 1.0)), 0.0) / 1.8) * smoothstep(6.0, 3.0, d);
    float alpha = cover + (1.0 - cover) * shadow;
    if (alpha * fade <= 0.002) discard;
    fragColor = vec4(min(col, vec3(1.0)) * cover / max(alpha, 0.0001), alpha * fade);
}
