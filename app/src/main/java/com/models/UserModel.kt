package com.models

import androidx.compose.ui.semantics.Role

data class User(
    var fullname: String="",
    var email:  String="",
    var password: String="",
    var userId: String="",
    var role: String="user"

)