import org.jetbrains.kotlin.gradle.dsl.JvmTarget


plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.kotlin.serialization)
    // alias(libs.plugins.hilt.android)
    alias(libs.plugins.google.devtools.ksp)                                                             // Интегрирует обработку Kotlin-кода процессорами KSP в сборку проекта
}

android {
    namespace = "com.kadico.vk_project"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.kadico.vk_project"
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17                                                   // Определяет версию языка Java, возможности которой разрешено использовать в исходном Java-коде
        targetCompatibility = JavaVersion.VERSION_17                                                   // Определяет целевую версию байткода, генерируемого Java-компилятором
    }


    buildFeatures {
        compose = true
    }

}

kotlin {
    compilerOptions {
        jvmTarget.set(JvmTarget.JVM_17)
    }
}

//hilt {
//    enableAggregatingTask = true
//}
ksp {
    arg("room.schemaLocation", "$projectDir/schemas")
}


dependencies {


    // Подключаем модули
    implementation(project(":core"))
    //implementation(project(":feature appdetails"))


    // --- Базовые библиотеки Android и Kotlin ---
    implementation(libs.androidx.core.ktx)                                                              // Расширения Kotlin для Android Core
    implementation(libs.androidx.lifecycle.runtime.ktx)                                                 // Работа с жизненным циклом (Lifecycle)
    implementation(libs.kotlinx.serialization.json)                                                     // Сериализация JSON


    // --- Jetpack Compose (Интерфейс) ---
    implementation(platform(libs.androidx.compose.bom))                                                 // Управление версиями Compose через BOM
    implementation(libs.androidx.activity.compose)                                                      // Интеграция Activity с Compose
    implementation(libs.androidx.ui)                                                                    // Основные компоненты UI Compose
    implementation(libs.androidx.ui.graphics)                                                           // Инструменты отрисовки и графики
    implementation(libs.androidx.ui.tooling.preview)                                                    // Поддержка Preview в Android Studio
    implementation(libs.androidx.material3)                                                             // Компоненты Material Design 3
    implementation(libs.androidx.lifecycle.viewmodel.compose)                                           // Интеграция ViewModel с Compose


    // --- Загрузка изображений (Coil) ---
    implementation(libs.coil.compose)                                                                   // Поддержка Coil для Compose
    implementation(libs.coil.network.okhttp)                                                            // Сетевой движок OkHttp для Coil


    // --- Сеть (Retrofit & OkHttp) ---
    implementation(libs.okhttp)                                                                         // HTTP-клиент
    implementation(libs.retrofit)                                                                       // Библиотека для работы с REST API
    implementation(libs.retrofit.converter.kotlinx.serialization)                                       // Конвертер JSON для Retrofit


    // --- Внедрение зависимостей Dagger 2 ---                                                          // Библиотеки Hilt уже содержат Dagger и его компилятор в качестве транзитивных зависимостей
    implementation(libs.dagger)                                                                         // Предоставляет API библиотеки: @Component, @Module, @Provides и другие аннотации
    ksp(libs.dagger.compiler)                                                                           // Обрабатывает аннотации и генерирует реализации компонентов, фабрики и другой код DI


    // --- Внедрение зависимостей (Hilt) ---
    // implementation(libs.hilt.android)                                                                // Основная библиотека Hilt
    // implementation(libs.hilt.navigation.compose)                                                     // Интеграция Hilt с навигацией Compose
    // ksp(libs.hilt.compiler)                                                                          // Кодогенератор Hilt (требует плагин kapt / ksp)


    // --- Локальная база данных (Room) ---
    implementation(libs.room.runtime)                                                                   // Основной рантайм Room
    implementation(libs.room.ktx)                                                                       // Поддержка Coroutines для Room
    ksp(libs.room.compiler)                                                                             // Кодогенератор Room (требует плагин kapt / ksp)


    // --- Навигация ---
    implementation(libs.androidx.navigation.compose)


    // --- UI Support ---
    implementation(libs.material)


    // --- Тестирование (Unit & UI) ---
    testImplementation(libs.junit)                                                                       // Юнит-тесты
    androidTestImplementation(libs.androidx.junit)                                                       // Android-тесты
    androidTestImplementation(libs.androidx.espresso.core)                                               // Тестирование взаимодействий (Espresso)
    androidTestImplementation(platform(libs.androidx.compose.bom))                                       // BOM для тестов
    androidTestImplementation(libs.androidx.ui.test.junit4)                                              // Тестирование Compose


    // --- Отладка (Debug) ---
    debugImplementation(libs.androidx.ui.tooling)                                                        // Инструменты инспекции UI
    debugImplementation(libs.androidx.ui.test.manifest)                                                  // Манифест для тестов Compose


}