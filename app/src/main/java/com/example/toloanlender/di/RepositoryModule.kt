package com.example.toloanlender.di

import com.example.toloanlender.data.impl.AuthRepositoryImpl
import com.example.toloanlender.data.impl.CloudinaryRepositoryImpl
import com.example.toloanlender.domain.repository.AuthRepository
import com.example.toloanlender.domain.repository.CloudinaryRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)

abstract class RepositoryModule {

    @Singleton
    @Binds
    abstract fun bindAuthRepository(authRepositoryImpl: AuthRepositoryImpl): AuthRepository

    @Singleton
    @Binds
    abstract fun bindCloudinaryRepository(cloudinaryRepositoryImpl: CloudinaryRepositoryImpl): CloudinaryRepository
}