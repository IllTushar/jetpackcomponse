package com.example.jetpackcompose.Room

import android.app.Application

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
class RoomDBAppLevel {
    @Provides
    @Singleton
    fun provideDataBase(app: Application): RoomDB {
        return RoomDB.provideDataBase(app)
    }

    @Provides
    @Singleton
    fun provideProductQueries(db: RoomDB): Queries {
        return db.quires()
    }
}