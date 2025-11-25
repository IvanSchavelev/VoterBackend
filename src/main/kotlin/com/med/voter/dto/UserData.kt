package com.med.voter.dto

import com.fasterxml.jackson.annotation.JsonProperty
import java.io.Serializable
import java.time.LocalDate

class UserData : Serializable {

    @JsonProperty("sex")
    var sex: String? = null
        get() = field
        set(value) =
            if ((value == "M") or (value == "F")) field = value
            else field = null

    @JsonProperty("birthdate")
    var birthdate: LocalDate? = null

    constructor() {}

    constructor(sex: String, birthdate: LocalDate) {
        this.sex = sex
        this.birthdate = birthdate
    }

    companion object {
        private const val serialVersionUID = -1764970284520387975L
    }
}