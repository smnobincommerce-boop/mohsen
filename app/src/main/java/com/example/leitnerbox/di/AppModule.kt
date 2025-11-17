package com.example.leitnerbox.di

import android.content.ContentResolver
import android.content.Context
import androidx.room.Room
import com.example.leitnerbox.data.AppDatabase
import com.example.leitnerbox.data.CardDao
import com.example.leitnerbox.data.repository.CardRepository
import com.example.leitnerbox.data.repository.CardRepositoryImpl
import com.example.leitnerbox.data.repository.SettingsRepository
import com.example.leitnerbox.domain.usecase.ExportCsvUseCase
import com.example.leitnerbox.domain.usecase.GetAllLessonTagsUseCase
import com.example.leitnerbox.domain.usecase.GetDueCardsByLessonUseCase
import com.example.leitnerbox.domain.usecase.GetDueCardsUseCase
import com.example.leitnerbox.domain.usecase.GetStatsUseCase
import com.example.leitnerbox.domain.usecase.ImportCsvUseCase
import com.example.leitnerbox.domain.usecase.SearchCardsUseCase
import com.example.leitnerbox.domain.usecase.UpdateCardLeitnerStateUseCase
import com.example.leitnerbox.presentation.tts.TtsManager
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "leitnerbox_db"
        ).build()
    }

    @Provides
    @Singleton
    fun provideCardDao(appDatabase: AppDatabase): CardDao {
        return appDatabase.cardDao()
    }

    @Provides
    @Singleton
    fun provideCardRepository(cardDao: CardDao): CardRepository {
        return CardRepositoryImpl(cardDao)
    }

    @Provides
    @Singleton
    fun provideTtsManager(@ApplicationContext context: Context): TtsManager {
        return TtsManager(context)
    }

    @Provides
    fun provideGetDueCardsUseCase(cardRepository: CardRepository): GetDueCardsUseCase {
        return GetDueCardsUseCase(cardRepository)
    }

    @Provides
    fun provideUpdateCardLeitnerStateUseCase(): UpdateCardLeitnerStateUseCase {
        return UpdateCardLeitnerStateUseCase()
    }

    @Provides
    fun provideContentResolver(@ApplicationContext context: Context): ContentResolver {
        return context.contentResolver
    }

    @Provides
    fun provideImportCsvUseCase(
        contentResolver: ContentResolver,
        cardRepository: CardRepository
    ): ImportCsvUseCase {
        return ImportCsvUseCase(contentResolver, cardRepository)
    }

    @Provides
    fun provideExportCsvUseCase(): ExportCsvUseCase {
        return ExportCsvUseCase()
    }

    @Provides
    fun provideSearchCardsUseCase(cardRepository: CardRepository): SearchCardsUseCase {
        return SearchCardsUseCase(cardRepository)
    }

    @Provides
    fun provideGetAllLessonTagsUseCase(cardRepository: CardRepository): GetAllLessonTagsUseCase {
        return GetAllLessonTagsUseCase(cardRepository)
    }

    @Provides
    fun provideGetStatsUseCase(cardRepository: CardRepository): GetStatsUseCase {
        return GetStatsUseCase(cardRepository)
    }

    @Provides
    @Singleton
    fun provideSettingsRepository(@ApplicationContext context: Context): SettingsRepository {
        return SettingsRepository(context)
    }

    @Provides
    fun provideGetDueCardsByLessonUseCase(cardRepository: CardRepository): GetDueCardsByLessonUseCase {
        return GetDueCardsByLessonUseCase(cardRepository)
    }
}
