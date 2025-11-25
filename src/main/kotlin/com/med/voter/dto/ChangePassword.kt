package com.med.voter.dto

import com.fasterxml.jackson.annotation.JsonProperty
import java.io.Serializable

class ChangePassword : Serializable {

    @JsonProperty("username")
    var username: String? = null

    @JsonProperty("newpassword")
    var newpassword: String? = null

    constructor() {}

    constructor(username: String, newpassword: String, recaptchaToken: String = "") {
        this.username = username
        this.newpassword = newpassword
    }

    companion object {
        private const val serialVersionUID = -1764970284520387975L
    }
}