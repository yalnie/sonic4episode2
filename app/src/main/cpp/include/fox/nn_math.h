#pragma once

#include <cstdint>

namespace fox::nn {

struct Vector3 {
    float x = 0.0f;
    float y = 0.0f;
    float z = 0.0f;
};

struct Vector4 {
    float x = 0.0f;
    float y = 0.0f;
    float z = 0.0f;
    float w = 0.0f;
};

struct Quaternion {
    float x = 0.0f;
    float y = 0.0f;
    float z = 0.0f;
    float w = 1.0f;
};

// Column-major 4x4 matrix (16 floats, 16-byte aligned) matching NNS_MATRIX in libfox.so.c.
struct alignas(16) Matrix44 {
    float m[4][4]{};
};

void makeUnitMatrix(Matrix44* out);
void multiplyMatrix(Matrix44* out, const Matrix44* a, const Matrix44* b);
void transposeMatrix(Matrix44* out, const Matrix44* in);
void makeQuaternionMatrix(Matrix44* out, const Quaternion* q);
void makeTranslateMatrix(Matrix44* out, float x, float y, float z);
void makeScaleMatrix(Matrix44* out, float sx, float sy, float sz);
void makePerspectiveMatrix(Matrix44* out, float fovy_rad, float aspect, float z_near, float z_far);
void makeOrthoMatrix(Matrix44* out, float left, float right, float bottom, float top, float z_near, float z_far);

float dotProduct(const Vector3& a, const Vector3& b);
Vector3 crossProduct(const Vector3& a, const Vector3& b);
Vector3 normalizeVector(const Vector3& v);

} // namespace fox::nn
