package com.med.voter.dto

import com.fasterxml.jackson.annotation.JsonProperty
import java.io.Serializable

class ChangeMyPassword : Serializable {

    @JsonProperty("oldpassword")
    var oldpassword: String? = null

    @JsonProperty("newpassword")
    var newpassword: String? = null

    constructor() {}

    constructor(oldpassword: String, newpassword: String, recaptchaToken: String = "") {
        this.oldpassword = oldpassword
        this.newpassword = newpassword
    }

    companion object {
        private const val serialVersionUID = -1764970284520387975L
    }
}