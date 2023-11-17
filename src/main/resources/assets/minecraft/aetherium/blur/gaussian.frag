#version 120

uniform sampler2D textureIn;
uniform vec2 texelSize, direction;
uniform float radius;
uniform float weights[256];

#define offset texelSize * direction

void main() {
    vec3 blr = texture2D(textureIn, gl_TexCoord[0].st).rgb * weights[0];

    for (float f = 1.0; f <= radius; f++) {
        float weight = weights[int(f)];
        vec2 offsetPos = gl_TexCoord[0].st + f * offset;
        vec2 offsetNeg = gl_TexCoord[0].st - f * offset;

        blr += texture2D(textureIn, offsetPos).rgb * weight;
        blr += texture2D(textureIn, offsetNeg).rgb * weight;
    }

    gl_FragColor = vec4(blr, 1.0);
}
