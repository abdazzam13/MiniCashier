package com.test.minicashier.model

data class User(
    val id: Int,
    val email: String,
    val username: String,
    val name: Name,
    val phone: String
)

data class Name(
    val firstname: String,
    val lastname: String
) {
    val fullName: String get() = "${firstname.replaceFirstChar { it.uppercase() }} ${lastname.replaceFirstChar { it.uppercase() }}"
}
