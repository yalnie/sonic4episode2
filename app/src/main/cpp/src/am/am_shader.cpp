#include "fox/am_shader.h"
#include "fox/types.h"

#include <vector>

namespace fox::am {

std::string stripShaderComments(const char* src, size_t len) {
    if (src == nullptr || len == 0) {
        return {};
    }
    std::string out;
    out.reserve(len);
    for (size_t i = 0; i < len; ++i) {
        if (src[i] == '/' && i + 1 < len) {
            if (src[i + 1] == '/') {
                i += 2;
                while (i < len && src[i] != '\n') {
                    ++i;
                }
                if (i < len) {
                    out.push_back('\n');
                }
                continue;
            }
            if (src[i + 1] == '*') {
                i += 2;
                while (i + 1 < len && !(src[i] == '*' && src[i + 1] == '/')) {
                    ++i;
                }
                ++i; // skip '/'
                continue;
            }
        }
        out.push_back(src[i]);
    }
    return out;
}

GLuint compileShader(GLenum type, const std::string& source) {
    GLuint shader = glCreateShader(type);
    if (shader == 0) {
        return 0;
    }
    const char* ptr = source.c_str();
    const GLint len = static_cast<GLint>(source.size());
    glShaderSource(shader, 1, &ptr, &len);
    glCompileShader(shader);

    GLint compiled = 0;
    glGetShaderiv(shader, GL_COMPILE_STATUS, &compiled);
    if (compiled == GL_FALSE) {
        GLint info_len = 0;
        glGetShaderiv(shader, GL_INFO_LOG_LENGTH, &info_len);
        if (info_len > 1) {
            std::vector<char> log(static_cast<size_t>(info_len));
            glGetShaderInfoLog(shader, info_len, nullptr, log.data());
            FOX_LOGE("Shader compile error: %s", log.data());
        }
        glDeleteShader(shader);
        return 0;
    }
    return shader;
}

GLuint linkProgram(GLuint vertex_shader, GLuint fragment_shader) {
    GLuint program = glCreateProgram();
    if (program == 0) {
        return 0;
    }
    glAttachShader(program, vertex_shader);
    glAttachShader(program, fragment_shader);
    glLinkProgram(program);

    GLint linked = 0;
    glGetProgramiv(program, GL_LINK_STATUS, &linked);
    if (linked == GL_FALSE) {
        GLint info_len = 0;
        glGetProgramiv(program, GL_INFO_LOG_LENGTH, &info_len);
        if (info_len > 1) {
            std::vector<char> log(static_cast<size_t>(info_len));
            glGetProgramInfoLog(program, info_len, nullptr, log.data());
            FOX_LOGE("Program link error: %s", log.data());
        }
        glDeleteProgram(program);
        return 0;
    }
    return program;
}

} // namespace fox::am
