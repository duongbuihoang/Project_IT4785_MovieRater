package com.movieRater.app.di

import android.content.Context
import androidx.room.Room
import com.movieRater.app.BuildConfig
import com.movieRater.app.data.local.MovieRaterDatabase
import com.movieRater.app.data.local.dao.FavoriteMovieDao
import com.movieRater.app.data.local.dao.ReviewDao
import com.movieRater.app.data.remote.api.ApiInterceptor
import com.movieRater.app.data.remote.api.TmdbApiService
import com.movieRater.app.data.repository.MovieRepositoryImpl
import com.movieRater.app.domain.repository.MovieRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideOkHttpClient(): OkHttpClient {
        val logging = HttpLoggingInterceptor().apply {
            level = if (BuildConfig.DEBUG) HttpLoggingInterceptor.Level.BODY
            else HttpLoggingInterceptor.Level.NONE
        }
        return OkHttpClient.Builder()
            .addInterceptor(ApiInterceptor())
            .addInterceptor(logging)
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .build()
    }

    @Provides
    @Singleton
    fun provideRetrofit(client: OkHttpClient): Retrofit =
        Retrofit.Builder()
            .baseUrl(BuildConfig.TMDB_BASE_URL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

    @Provides
    @Singleton
    fun provideTmdbApiService(retrofit: Retrofit): TmdbApiService =
        retrofit.create(TmdbApiService::class.java)

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): MovieRaterDatabase =
        Room.databaseBuilder(context, MovieRaterDatabase::class.java, "movie_rater_db")
            .fallbackToDestructiveMigration()
            .build()

    @Provides
    fun provideFavoriteMovieDao(db: MovieRaterDatabase): FavoriteMovieDao = db.favoriteMovieDao()

    @Provides
    fun provideReviewDao(db: MovieRaterDatabase): ReviewDao = db.reviewDao()

    @Provides
    @Singleton
    fun provideMovieRepository(impl: MovieRepositoryImpl): MovieRepository = impl
}
