package com.kadico.core.coroutines

import kotlinx.coroutines.Dispatchers
import javax.inject.Inject




/**
 * Конкретная реализация контракта CoroutineDispatchers.
 *
 * Предоставляет стандартные диспетчеры корутин
 * из библиотеки kotlinx.coroutines.
 *
 * Аннотация @Inject позволяет Hilt самостоятельно
 * создавать экземпляр данного класса.
 */
class CoroutineDispatchersImpl @Inject constructor()
    : CoroutineDispatchers {

    // Для ресурсоёмких вычислительных операций
    override fun default() = Dispatchers.Default

    // Для выполнения операций в главном потоке
    override fun main() = Dispatchers.Main

    // Без привязки к определённому потоку выполнения
    override fun unconfined() = Dispatchers.Unconfined

    // Для блокирующих операций ввода-вывода
    override fun io() = Dispatchers.IO
}