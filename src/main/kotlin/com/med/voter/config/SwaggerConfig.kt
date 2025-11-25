package com.med.voter.config

/*import springfox.documentation.builders.PathSelectors
import springfox.documentation.builders.RequestHandlerSelectors
import springfox.documentation.spi.DocumentationType
import springfox.documentation.spring.web.plugins.Docket
import springfox.documentation.swagger2.annotations.EnableSwagger2*/
import io.swagger.v3.oas.annotations.security.SecurityScheme
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType
import org.springdoc.core.models.GroupedOpenApi
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

//@EnableSwagger2
@Configuration
@SecurityScheme( name = "JWT", type = SecuritySchemeType.HTTP, bearerFormat = "JWT", scheme = "bearer")
class SwaggerConfig {
    @Bean
    fun authApi(): GroupedOpenApi {
        return GroupedOpenApi.builder()
            .group("api-auth")
            .pathsToMatch("/auth/**")
            .build()
    }
    @Bean
    fun adminApi(): GroupedOpenApi {
        return GroupedOpenApi.builder()
            .group("api-admin")
            .pathsToMatch("/admin/**")
            .build()
    }
    @Bean
    fun mainApi(): GroupedOpenApi {
        return GroupedOpenApi.builder()
            .group("api-main")
            .pathsToMatch("/main/**")
            .build()
    }
//    @Bean
//    fun voterApi(): GroupedOpenApi {
//        return GroupedOpenApi.builder()
//            .group("api-voter")
//            .pathsToMatch("/voter/**")
//            .build()
//    }
//    @Bean
//    fun articleApi(): GroupedOpenApi {
//        return GroupedOpenApi.builder()
//            .group("api-article")
//            .pathsToMatch("/article/**")
//            .build()
//    }
}
/*class SwaggerConfig {
    @Bean
    fun springShopOpenAPI(): OpenAPI? {
        return OpenAPI()
            .info(
                Info().title("SpringShop API")
                    .description("Spring shop sample application")
                    .version("v0.0.1")
                    .license(License().name("Apache 2.0").url("http://springdoc.org"))
            )
            .externalDocs(
                ExternalDocumentation()
                    .description("SpringShop Wiki Documentation")
                    .url("https://springshop.wiki.github.org/docs")
            )
    }
}*/
    /*@Bean
    fun helloApi(): GroupedOpenApi {
        return GroupedOpenApi.builder().group("hello").pathsToMatch("/hello/**").build()
    }*/