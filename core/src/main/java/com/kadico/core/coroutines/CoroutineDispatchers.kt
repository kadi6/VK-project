package com.kadico.core.coroutines

import kotlinx.coroutines.CoroutineDispatcher



/**
 * Контракт, определяющий набор доступных диспетчеров корутин.
 *
 * Позволяет классам получать необходимые диспетчеры,
 * не обращаясь напрямую к Dispatchers и не завися
 * от конкретного способа их предоставления.
 */
interface CoroutineDispatchers {

    fun default(): CoroutineDispatcher

    fun main(): CoroutineDispatcher

    fun unconfined(): CoroutineDispatcher

    fun io(): CoroutineDispatcher
}