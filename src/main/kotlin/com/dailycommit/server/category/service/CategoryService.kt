package com.dailycommit.server.category.service

import com.dailycommit.server.category.domain.Category
import com.dailycommit.server.category.repository.CategoryRepository
import org.springframework.stereotype.Service

@Service
class CategoryService(
    private val repository: CategoryRepository
) {
    fun create(name: String, userId: Long): Category {
        val category = Category(name = name, userId = userId)
        return repository.save(category)
    }

    fun getAll(userId: Long): List<Category> {
        return repository.findByUserId(userId)
    }

    fun update(id: Long, name: String): Category {
        val category = repository.findById(id)
            .orElseThrow { IllegalArgumentException("Category does not exist") }

        category.name = name
        return repository.save(category)
    }

    fun delete(id: Long) {
        repository.deleteById(id)
    }
}