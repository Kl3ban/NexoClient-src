#version 330

#moj_import <minecraft:dynamictransforms.glsl>
#moj_import <minecraft:projection.glsl>

in vec3 Position;
in vec4 Color;
in vec2 UV0;
in ivec2 UV1;
in ivec2 UV2;
in vec3 Normal;

out vec2 local;
out vec2 screenUv;
out vec4 tint;
out vec3 rimColor;
flat out vec2 halfSize;
flat out float radius;
flat out int mode;
flat out float fade;
flat out float phase;

// UV0 = punkt wzgledem srodka panelu (px GUI), UV1 = polowa rozmiaru * 8,
// UV2 = (promien rogow * 8, tryb * 256 + krycie), Normal = kolor krawedzi
void main() {
    gl_Position = ProjMat * ModelViewMat * vec4(Position, 1.0);
    screenUv = gl_Position.xy / gl_Position.w * 0.5 + 0.5;
    local = UV0;
    tint = Color;
    rimColor = max(Normal, vec3(0.0));
    halfSize = vec2(UV1) / 8.0;
    mode = (UV2.y / 256) % 8;
    radius = float(mode > 2 ? UV2.x % 256 : UV2.x) / 8.0;
    fade = float(UV2.y % 256) / 255.0;
    // faza animacji swiatla (tryby 3-5) siedzi w gornych bitach
    phase = mode > 2 ? float(UV2.y / 2048 * 128 + UV2.x / 256) / 2048.0 : 0.0;
}
