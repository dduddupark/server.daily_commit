package com.dailycommit.server.category.controller

import com.dailycommit.server.category.domain.Category
import com.dailycommit.server.category.service.CategoryService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController //JSON을 주고받는 컨트롤러
@RequestMapping("/categories") //모든 URL 앞에 /categories 붙음
class CategoryController(
    private val categoryService: CategoryService
) {
    @PostMapping
    fun create(@RequestBody request: Map<String, Any>): ResponseEntity<Category> {
        val name = request["name"] as String
        val userId = (request["userId"] as Int).toLong()
        return ResponseEntity.ok(categoryService.create(name, userId))
    }

    @GetMapping
    fun getAll(@RequestParam userId: Long): ResponseEntity<List<Category>> {
        return ResponseEntity.ok(categoryService.getAll(userId))
    }

    @PatchMapping("/{id}")
    fun update(
        @PathVariable id: Long,
        @RequestBody request: Map<String, String>
    ): ResponseEntity<Category> {
        val name = request["name"] ?: throw IllegalArgumentException("name is required")
        return ResponseEntity.ok(categoryService.update(id, name))
    }

    @DeleteMapping("/{id}")
    fun delete(
        @PathVariable id: Long
    ): ResponseEntity<Unit> {
        categoryService.delete(id)
        return ResponseEntity.noContent().build()
    }
}