package com.example.toloanlender.di

import com.cloudinary.Cloudinary

import com.cloudinary.utils.ObjectUtils
import com.example.toloanlender.BuildConfig
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)

object CloudinaryModule {

    @Singleton
    @Provides
    fun provideCloudinary(): Cloudinary {
        return Cloudinary(
            ObjectUtils.asMap(
                "cloud_name", BuildConfig.CLOUDINARY_CLOUD_NAME,
                "api_key", BuildConfig.CLOUDINARY_API_KEY,
                "api_secret", BuildConfig.CLOUDINARY_API_SECRET
            )
        )

    }

}