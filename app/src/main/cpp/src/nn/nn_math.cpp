#include "fox/nn_math.h"

#include <cmath>
#include <cstring>

namespace fox::nn {

void makeUnitMatrix(Matrix44* out) {
    if (out == nullptr) {
        return;
    }
    std::memset(out->m, 0, sizeof(out->m));
    out->m[0][0] = 1.0f;
    out->m[1][1] = 1.0f;
    out->m[2][2] = 1.0f;
    out->m[3][3] = 1.0f;
}

void multiplyMatrix(Matrix44* out, const Matrix44* a, const Matrix44* b) {
    if (out == nullptr || a == nullptr || b == nullptr) {
        return;
    }
    // Matches nnMultiplyMatrix: out->col[c] = sum_k a->col[k] * b->col[c][k].
    Matrix44 tmp{};
    for (int col = 0; col < 4; ++col) {
        for (int row = 0; row < 4; ++row) {
            tmp.m[col][row] =
                a->m[0][row] * b->m[col][0] +
                a->m[1][row] * b->m[col][1] +
                a->m[2][row] * b->m[col][2] +
                a->m[3][row] * b->m[col][3];
        }
    }
    *out = tmp;
}

void transposeMatrix(Matrix44* out, const Matrix44* in) {
    if (out == nullptr || in == nullptr) {
        return;
    }
    Matrix44 tmp{};
    for (int i = 0; i < 4; ++i) {
        for (int j = 0; j < 4; ++j) {
            tmp.m[i][j] = in->m[j][i];
        }
    }
    *out = tmp;
}

void makeQuaternionMatrix(Matrix44* out, const Quaternion* q) {
    if (out == nullptr || q == nullptr) {
        return;
    }
    const float xx = q->x * q->x;
    const float yy = q->y * q->y;
    const float zz = q->z * q->z;
    const float xy = q->x * q->y;
    const float xz = q->x * q->z;
    const float yz = q->y * q->z;
    const float wx = q->w * q->x;
    const float wy = q->w * q->y;
    const float wz = q->w * q->z;

    makeUnitMatrix(out);
    out->m[0][0] = 1.0f - 2.0f * (yy + zz);
    out->m[0][1] = 2.0f * (xy + wz);
    out->m[0][2] = 2.0f * (xz - wy);

    out->m[1][0] = 2.0f * (xy - wz);
    out->m[1][1] = 1.0f - 2.0f * (xx + zz);
    out->m[1][2] = 2.0f * (yz + wx);

    out->m[2][0] = 2.0f * (xz + wy);
    out->m[2][1] = 2.0f * (yz - wx);
    out->m[2][2] = 1.0f - 2.0f * (xx + yy);
}

void makeTranslateMatrix(Matrix44* out, float x, float y, float z) {
    makeUnitMatrix(out);
    if (out != nullptr) {
        out->m[3][0] = x;
        out->m[3][1] = y;
        out->m[3][2] = z;
    }
}

void makeScaleMatrix(Matrix44* out, float sx, float sy, float sz) {
    makeUnitMatrix(out);
    if (out != nullptr) {
        out->m[0][0] = sx;
        out->m[1][1] = sy;
        out->m[2][2] = sz;
    }
}

void makePerspectiveMatrix(Matrix44* out, float fovy_rad, float aspect, float z_near, float z_far) {
    if (out == nullptr) {
        return;
    }
    std::memset(out->m, 0, sizeof(out->m));
    const float f = 1.0f / std::tan(fovy_rad * 0.5f);
    out->m[0][0] = f / aspect;
    out->m[1][1] = f;
    out->m[2][2] = (z_far + z_near) / (z_near - z_far);
    out->m[2][3] = -1.0f;
    out->m[3][2] = (2.0f * z_far * z_near) / (z_near - z_far);
}

void makeOrthoMatrix(Matrix44* out, float left, float right, float bottom, float top, float z_near, float z_far) {
    if (out == nullptr) {
        return;
    }
    makeUnitMatrix(out);
    out->m[0][0] = 2.0f / (right - left);
    out->m[1][1] = 2.0f / (top - bottom);
    out->m[2][2] = -2.0f / (z_far - z_near);
    out->m[3][0] = -(right + left) / (right - left);
    out->m[3][1] = -(top + bottom) / (top - bottom);
    out->m[3][2] = -(z_far + z_near) / (z_far - z_near);
}

float dotProduct(const Vector3& a, const Vector3& b) {
    return a.x * b.x + a.y * b.y + a.z * b.z;
}

Vector3 crossProduct(const Vector3& a, const Vector3& b) {
    return {
        a.y * b.z - a.z * b.y,
        a.z * b.x - a.x * b.z,
        a.x * b.y - a.y * b.x,
    };
}

Vector3 normalizeVector(const Vector3& v) {
    const float len_sq = dotProduct(v, v);
    if (len_sq <= 1e-12f) {
        return {0.0f, 0.0f, 0.0f};
    }
    const float inv = 1.0f / std::sqrt(len_sq);
    return {v.x * inv, v.y * inv, v.z * inv};
}

} // namespace fox::nn
