#pragma once

#include <GLES2/gl2.h>
#include <cstdint>
#include <string>

namespace fox::am {

// Strips comments from NNGLES20SHADER/*.vsh/*.psh sources (matching myRemoveShaderComment)
// safely without crashing on empty/null inputs.
std::string stripShaderComments(const char* src, size_t len);

// Compiles a single GLES 2.0 vertex or fragment shader and logs errors on failure.
GLuint compileShader(GLenum type, const std::string& source);

// Links a vertex and fragment shader into a GLES 2.0 program.
GLuint linkProgram(GLuint vertex_shader, GLuint fragment_shader);

} // namespace fox::am
