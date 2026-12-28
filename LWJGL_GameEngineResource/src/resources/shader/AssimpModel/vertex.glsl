#version 410 core

layout(location = 0) in vec3 position;
layout(location = 1) in vec2 texCoord;
layout(location = 2) in vec3 aNormal;
layout(location = 3) in ivec4 boneIds;
layout(location = 4) in vec4 weights;

uniform mat4 modelMatrix;
uniform mat4 viewMatrix;
uniform mat4 projectionMatrix;

const int MAX_BONES = 100;
uniform mat4 boneMatrices[MAX_BONES];
uniform bool useBones;

out vec4 fragPos;
out vec4 uvCoord;
out vec4 normal;

void main()
{
    mat4 boneTransform = mat4(1.0);
    if (useBones) {
        float totalWeight = weights[0] + weights[1] + weights[2] + weights[3];
        if (totalWeight > 0.0) {
            boneTransform = boneMatrices[boneIds[0]] * weights[0];
            boneTransform += boneMatrices[boneIds[1]] * weights[1];
            boneTransform += boneMatrices[boneIds[2]] * weights[2];
            boneTransform += boneMatrices[boneIds[3]] * weights[3];
            boneTransform /= totalWeight;
        }
    }

    vec4 worldPos = modelMatrix * boneTransform * vec4(position, 1.0);
    gl_Position = projectionMatrix * viewMatrix * worldPos;
    fragPos = worldPos;
    // mat3 instead of transpose(inverse(...)): same direction for rotation + uniform scale
    // (all models here), without a 4x4 matrix inverse per vertex.
    normal = vec4(normalize(mat3(modelMatrix * boneTransform) * aNormal), 0.0);
    uvCoord = vec4(texCoord, 0.0, 1.0);
}
