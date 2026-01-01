package com.trackmyhours.utils

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map

fun <K : Any, R : Any> Flow<List<K>>.mapAll(mapper: (K) -> R): Flow<List<R>> =
    map { it.map(mapper) }

fun <K : Any, R : Any> StateFlow<List<K>>.mapAll(mapper: (K) -> R): StateFlow<List<R>> =
    map { it.map(mapper) } as StateFlow<List<R>>