package com.med.voter.dto

import com.fasterxml.jackson.annotation.JsonProperty
import java.io.Serializable

class RegisterUser : Serializable {

    @JsonProperty("fullname")
    var fullname: String? = null

    @JsonProperty("username")
    var username: String? = null

    @JsonProperty("password")
    var password: String? = null

    constructor() {}

    constructor(fullname: String, username: String, password: String, recaptchaToken: String) {
        this.fullname = fullname
        this.username = username
        this.password = password
    }

    companion object {
        private const val serialVersionUID = -1764970284520387975L
    }
}