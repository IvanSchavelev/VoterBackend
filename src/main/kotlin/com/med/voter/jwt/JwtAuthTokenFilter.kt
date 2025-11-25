package com.med.voter.jwt

import java.io.IOException

import jakarta.servlet.FilterChain
import jakarta.servlet.ServletException
import jakarta.servlet.http.HttpServletRequest
import jakarta.servlet.http.HttpServletResponse

import org.slf4j.LoggerFactory
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource
import org.springframework.web.filter.OncePerRequestFilter

import com.med.voter.service.UserDetailsServiceImpl

class JwtAuthTokenFilter : OncePerRequestFilter() {

    @Autowired
    private val tokenProvider: JwtProvider? = null

    @Autowired
    private val userDetailsService: UserDetailsServiceImpl? = null

    @Throws(ServletException::class, IOException::class)
    override fun doFilterInternal(request: HttpServletRequest, response: HttpServletResponse, filterChain: FilterChain) {
        try {

            val jwt = getJwt(request)
            if (jwt != null && tokenProvider!!.validateJwtToken(jwt)) {

                JwtAuthTokenFilter.logger.info("validateJwtToken OK")

                val username = tokenProvider.getUserNameFromJwtToken(jwt)

                val userDetails = userDetailsService!!.loadUserByUsername(username)

                JwtAuthTokenFilter.logger.info("loadUserByUsername OK")

                val authentication = UsernamePasswordAuthenticationToken(
                    userDetails, null, userDetails.getAuthorities())

                JwtAuthTokenFilter.logger.info("getAuthorities OK")

                userDetails.getAuthorities().forEach {
                    JwtAuthTokenFilter.logger.info("Authority " + it.toString())
                }

                authentication.setDetails(WebAuthenticationDetailsSource().buildDetails(request))

                JwtAuthTokenFilter.logger.info("buildDetails OK")

                SecurityContextHolder.getContext().setAuthentication(authentication)

                JwtAuthTokenFilter.logger.info("setAuthentication OK")
            }
        } catch (e: Exception) {
            JwtAuthTokenFilter.logger.error("Can NOT set user authentication -> Message: {}", e)
        }

        //JwtAuthTokenFilter.logger.info("Статус до filterChain.doFilter = " + response.status.toString())

        filterChain.doFilter(request, response)

        //JwtAuthTokenFilter.logger.info("Статус после filterChain.doFilter = " + response.status.toString())
    }

    private fun getJwt(request: HttpServletRequest): String? {
        val authHeader = request.getHeader("Authorization")

        return if (authHeader != null && authHeader.startsWith("Bearer ")) {
            authHeader.replace("Bearer ", "")
        } else null
    }

    companion object {
        private val logger = LoggerFactory.getLogger(JwtAuthTokenFilter::class.java)
    }
}