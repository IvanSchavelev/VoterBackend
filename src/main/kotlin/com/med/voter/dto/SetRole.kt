package com.med.voter.dto

import com.fasterxml.jackson.annotation.JsonProperty
import java.io.Serializable

class SetRole : Serializable {

    @JsonProperty("username")
    var username: String = ""

    @JsonProperty("role")
    var role: String = ""

    @JsonProperty("enable")
    var enable: Boolean = false

    constructor() {}

    constructor(username: String, role: String, enable: Boolean = true) {
        this.username = username
        this.role = role
        this.enable = enable
    }

    companion object {
        private const val serialVersionUID = -1764970284520387975L
    }
}
