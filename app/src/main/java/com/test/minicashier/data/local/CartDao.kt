package com.test.minicashier.data.local

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface CartDao {

    @Query("SELECT * FROM cart")
    fun getAllItems(): Flow<List<CartEntity>>

    @Query("SELECT * FROM cart")
    suspend fun getSnapshot(): List<CartEntity>

    @Query("SELECT COALESCE(SUM(quantity), 0) FROM cart")
    fun getCartCount(): Flow<Int>

    @Query("SELECT * FROM cart WHERE productId = :id LIMIT 1")
    suspend fun getItemById(id: Int): CartEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(item: CartEntity)

    @Update
    suspend fun update(item: CartEntity)

    @Delete
    suspend fun delete(item: CartEntity)

    @Query("DELETE FROM cart")
    suspend fun clearAll()
}
