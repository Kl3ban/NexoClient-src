#version 330

uniform sampler2D InSampler;
uniform sampler2D PrevSampler;

layout(std140) uniform BlurConfig {
    float Strength;
};

in vec2 texCoord;

out vec4 fragColor;

// MotionBlur: nowa klatka zmieszana z poprzednim wynikiem (Strength = ile poprzedniej klatki zostaje).
void main() {
    vec3 now = texture(InSampler, texCoord).rgb;
    vec3 prev = texture(PrevSampler, texCoord).rgb;
    fragColor = vec4(mix(now, prev, Strength), 1.0);
}