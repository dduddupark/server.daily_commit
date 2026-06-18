package com.dailycommit.server.category.repository


import com.dailycommit.server.category.domain.Category
import org.springframework.data.jpa.repository.JpaRepository

interface CategoryRepository
    : JpaRepository<Category, Long> { //Category 테이블을 다루고, PK 타입은 Long

    fun findByUserId(userId: Long): List<Category> //WHERE user_id = ? SQL을 자동으로 만들어줌
}