package com.kadico.vk_project.app

import android.app.Application
import com.kadico.vk_project.app.di.ApplicationComponent
import com.kadico.vk_project.app.di.DaggerApplicationComponent










class App : Application() {

    val applicationComponent: ApplicationComponent = DaggerApplicationComponent.create()                // appComponent находится в классе Application, чтобы использовать его жизненный цикл

}