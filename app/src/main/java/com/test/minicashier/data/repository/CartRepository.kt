package com.test.minicashier.data.repository

import com.test.minicashier.data.local.CartDao
import com.test.minicashier.data.local.CartEntity
import com.test.minicashier.model.Product
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CartRepository @Inject constructor(private val cartDao: CartDao) {

    fun getAllItems(): Flow<List<CartEntity>> = cartDao.getAllItems()

    fun getCartCount(): Flow<Int> = cartDao.getCartCount()

    suspend fun addOrUpdate(product: Product) {
        val existing = cartDao.getItemById(product.id)
        if (existing != null) {
            cartDao.update(existing.copy(quantity = existing.quantity + 1))
        } else {
            cartDao.insert(
                CartEntity(
                    productId = product.id,
                    title = product.title,
                    price = product.price,
                    image = product.image,
                    quantity = 1
                )
            )
        }
    }

    suspend fun updateQuantity(item: CartEntity, newQty: Int) {
        if (newQty <= 0) {
            cartDao.delete(item)
        } else {
            cartDao.update(item.copy(quantity = newQty))
        }
    }

    suspend fun delete(item: CartEntity) = cartDao.delete(item)

    suspend fun getSnapshot(): List<CartEntity> = cartDao.getSnapshot()

    suspend fun clearAll() = cartDao.clearAll()
}
