package com.gapsi.prueba.di

import com.gapsi.prueba.data.repository.ProductRepositoryImpl
import com.gapsi.prueba.data.repository.SearchHistoryRepositoryImpl
import com.gapsi.prueba.domain.repository.ProductRepository
import com.gapsi.prueba.domain.repository.SearchHistoryRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindProductRepository(impl: ProductRepositoryImpl): ProductRepository

    @Binds
    @Singleton
    abstract fun bindSearchHistoryRepository(impl: SearchHistoryRepositoryImpl): SearchHistoryRepository
}
