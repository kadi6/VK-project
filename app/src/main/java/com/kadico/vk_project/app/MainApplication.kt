package com.kadico.vk_project.app

import android.app.Application
import dagger.hilt.android.HiltAndroidApp








/**
 * Класс Application, представляющий приложение
 * на уровне процесса Android.
 *
 * Аннотация @HiltAndroidApp запускает генерацию кода Hilt,
 * необходимого для организации внедрения зависимостей,
 * включая корневой DI-компонент SingletonComponent.
 *
 * SingletonComponent является родительским компонентом
 * для остальных компонентов в иерархии Hilt.
 */
@HiltAndroidApp
class MainApplication : Application() {



}