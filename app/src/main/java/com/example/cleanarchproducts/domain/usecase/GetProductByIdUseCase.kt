package com.example.cleanarchproducts.domain.usecase

import com.example.cleanarchproducts.domain.repository.ProductRepository
import javax.inject.Inject

class GetProductByIdUseCase @Inject constructor(
    private val repository: ProductRepository
) {
    suspend operator fun invoke(id: Int) = repository.getProductById(id)
}
