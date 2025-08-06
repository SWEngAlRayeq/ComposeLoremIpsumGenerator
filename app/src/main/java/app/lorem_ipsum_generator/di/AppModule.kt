package app.lorem_ipsum_generator.di

import app.lorem_ipsum_generator.data.remote.IpsumApi
import app.lorem_ipsum_generator.data.repo_impl.IpsumRepositoryImpl
import app.lorem_ipsum_generator.domain.repo.IpsumRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideLoggingInterceptor(): HttpLoggingInterceptor =
        HttpLoggingInterceptor().apply { level = HttpLoggingInterceptor.Level.BODY }

    @Provides
    @Singleton
    fun provideOkHttpClient(interceptor: HttpLoggingInterceptor): OkHttpClient =
        OkHttpClient.Builder().addInterceptor(interceptor).build()

    @Provides
    @Singleton
    fun provideIpsumApi(client: OkHttpClient): IpsumApi =
        Retrofit.Builder()
            .baseUrl("https://baconipsum.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .client(client)
            .build()
            .create(IpsumApi::class.java)

    @Provides
    @Singleton
    fun provideIpsumRepository(api: IpsumApi): IpsumRepository =
        IpsumRepositoryImpl(api)

}