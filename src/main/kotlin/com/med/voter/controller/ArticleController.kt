package com.med.voter.controller

import com.med.voter.domain.Article
import com.med.voter.service.ArticleService
//import io.ktor.utils.io.tryCopyException
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.Parameter
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/article")
class ArticleController(@Autowired val articleService: ArticleService) {

    @GetMapping("/articles")
    @Operation(summary = "Получить информацию обо всех статьях")
    fun getAllArticles(): ResponseEntity<Iterable<Article>> {
        return ResponseEntity.ok(articleService.findAll())
    }

    @GetMapping("/article/{id}")
    @Operation(summary = "Получить информацию о статье по её идентификатору")
    fun getArticleById(
        @PathVariable(value = "id")
        @Parameter(description = "Article id", required = true)
        id: Long): ResponseEntity<Article> {
        val article = articleService.findById(id)
        if (article != null)
            return ResponseEntity.ok(article)
        else
            return ResponseEntity.notFound().build()
    }

    @GetMapping("/articlesByStr")
    @Operation(summary = "Получить статьи по подстроке заголовка или текста")
    fun getArticlesByHeader(
        @RequestParam("str")
        @Parameter(description = "Подстрока поиска")
        str: String): ResponseEntity<List<Article>> {
        val list = articleService.findByStr(str)
        if (list.count() > 0)
            return ResponseEntity.ok(list)
        else
            return ResponseEntity.notFound().build()
    }

    @PostMapping("/article")
    @Operation(summary = "Сохранить статью")
    fun createArticle(@RequestBody article: Article): ResponseEntity<Article> {
        try {
            articleService.createArticle(article)
            return ResponseEntity.ok(article)
        }
        catch (e: Exception) {
            return ResponseEntity.badRequest().build()
        }
    }

}
