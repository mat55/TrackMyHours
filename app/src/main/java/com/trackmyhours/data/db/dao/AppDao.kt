package com.trackmyhours.data.db.dao

abstract class AppDao<TypeT> : BaseDao<TypeT> {

    open suspend fun insertOrUpdate(item: TypeT) {
        if (insertOrIgnore(item) == -1L) {
            update(item)
        }
    }

    open suspend fun insertOrUpdate(items: List<TypeT>) {
        val ignoredEntities = mutableListOf<Long>()
        items.forEach {
            ignoredEntities.add(insertOrIgnore(it))
        }

        ignoredEntities.forEachIndexed { index, value ->
            if (value == -1L) {
                update(items[index])
            }
        }
    }
}