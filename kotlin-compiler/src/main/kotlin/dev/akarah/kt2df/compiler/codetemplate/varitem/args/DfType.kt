package dev.akarah.kt2df.compiler.codetemplate.varitem.args

enum class DfType(val id: String) {
    VARIABLE("var"),
    ANY("any"),
    STRING("txt"),
    NUMBER("num"),
    TEXT("comp")
}