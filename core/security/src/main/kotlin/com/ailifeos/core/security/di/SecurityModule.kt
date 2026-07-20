package com.ailifeos.core.security.di

import com.ailifeos.core.security.EncryptedSecureKeyStore
import com.ailifeos.core.security.SecureKeyStore
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class SecurityModule {

    @Binds
    @Singleton
    abstract fun bindSecureKeyStore(impl: EncryptedSecureKeyStore): SecureKeyStore
}
