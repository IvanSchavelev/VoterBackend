package com.med.voter.jwt

import org.springframework.security.core.GrantedAuthority

class JwtResponse(var userId: Long?, var username: String?, var fullname: String?, var accessToken: String?, val authorities:
Collection<GrantedAuthority>) {
    var type = "Bearer"
}
