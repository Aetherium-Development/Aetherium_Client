#version 120

uniform sampler2D inTexture, textureToCheck;
uniform vec2 texelSize, direction;
uniform float radius;
uniform float weights[256];
#define offset texelSize * direction

void main() {
    vec2 st = gl_TexCoord[0].st;

    if (direction.y > 0.0) {
        gl_FragColor = vec4(0.0, 0.0, 0.0, 0.0);
        return;
    }

    float blr = texture(inTexture, st).a * weights[0];

    float totalWeight = weights[0];
    for (int i = 1; i <= int(radius); i++) {
        float weight = weights[i];
        blr += (texture(inTexture, st + float(i) * offset).a + texture(inTexture, st - float(i) * offset).a) * weight;
        totalWeight += 2.0 * weight;
    }

    blr /= totalWeight;

    gl_FragColor = vec4(0.0, 0.0, 0.0, blr);
}
