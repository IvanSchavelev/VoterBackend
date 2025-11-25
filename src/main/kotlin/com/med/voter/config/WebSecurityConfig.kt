package com.med.voter.config

//import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter

import com.med.voter.jwt.JwtAuthEntryPoint
import com.med.voter.jwt.JwtAuthTokenFilter
import com.med.voter.service.UserDetailsServiceImpl
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.security.authentication.AuthenticationManager
import org.springframework.security.authentication.dao.DaoAuthenticationProvider
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity
import org.springframework.security.config.annotation.web.builders.HttpSecurity
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity
import org.springframework.security.config.http.SessionCreationPolicy
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder
import org.springframework.security.web.SecurityFilterChain

@Configuration
@EnableWebSecurity
@EnableGlobalMethodSecurity(prePostEnabled = true)
class WebSecurityConfig {

    @Autowired
    internal var userDetailsService: UserDetailsServiceImpl? = null

    @Autowired
    private val unauthorizedHandler: JwtAuthEntryPoint? = null

    @Bean
    fun bCryptPasswordEncoder(): BCryptPasswordEncoder {
        return BCryptPasswordEncoder()
    }

    @Bean
    fun authenticationJwtTokenFilter(): JwtAuthTokenFilter {
        return JwtAuthTokenFilter()
    }

    //@Throws(Exception::class)
    //override fun configure(authenticationManagerBuilder: AuthenticationManagerBuilder) {
    //    authenticationManagerBuilder
    //        .userDetailsService(userDetailsService)
    //        .passwordEncoder(bCryptPasswordEncoder())
    //}

    @Bean
    fun authenticationProvider(): DaoAuthenticationProvider {
        val authProvider = DaoAuthenticationProvider()

        authProvider.setUserDetailsService(userDetailsService)
        authProvider.setPasswordEncoder(bCryptPasswordEncoder())

        return authProvider
    }

    /*@Bean
    @Throws(Exception::class)
    fun filterChain(http: HttpSecurity): SecurityFilterChain? {
        // http....;

        http.authenticationProvider(authenticationProvider())

        // http....;
        return http.build()
    }*/

    //@Bean
    //@Throws(Exception::class)
    //override fun authenticationManagerBean(): AuthenticationManager {
    //    return super.authenticationManagerBean()
    //}

    @Bean
    @Throws(java.lang.Exception::class)
    fun authenticationManager(authConfiguration: AuthenticationConfiguration): AuthenticationManager? {
        return authConfiguration.getAuthenticationManager()
    }

    //@Throws(Exception::class)
    //override protected fun configure(http: HttpSecurity) {
    //    http.csrf().disable().authorizeRequests()
    //        .antMatchers("/**").permitAll()
    //        .anyRequest().authenticated()
    //        .and()
    //        .exceptionHandling().authenticationEntryPoint(unauthorizedHandler).and()
    //        .sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS)
    //
    //    http.addFilterBefore(authenticationJwtTokenFilter(), UsernamePasswordAuthenticationFilter::class.java)
    //}

    @Bean
    @Throws(Exception::class)
    fun filterChain(http: HttpSecurity): SecurityFilterChain? {

        http.csrf({ csrf -> csrf.disable() })
            .exceptionHandling({ exception -> exception.authenticationEntryPoint(unauthorizedHandler) })
            .sessionManagement({ session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS) })
            .authorizeHttpRequests({ auth ->
                auth.requestMatchers("/**").permitAll()
                    .requestMatchers("/api-docs/**").permitAll()
                    .requestMatchers("/swagger-ui/**").permitAll()
                    .requestMatchers("/auth/**").permitAll()
                    .requestMatchers("/admin/**").hasRole("ADMIN")
                    .requestMatchers("/main/**").hasAnyRole("USER","ADMIN")
                    //.requestMatchers("/article/**").permitAll()
                    //.requestMatchers("/voter/**").permitAll()
                    .anyRequest().authenticated()
            })

        //http.authenticationProvider(authenticationProvider())

        //http.addFilterBefore(authenticationJwtTokenFilter(), UsernamePasswordAuthenticationFilter::class.java)

        return http.build()
    }
}