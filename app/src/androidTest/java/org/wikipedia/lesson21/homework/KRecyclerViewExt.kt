package org.wikipedia.lesson21.homework

import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.recycler.KRecyclerView
import org.wikipedia.lesson18.homework.getName
import org.wikipedia.lesson18.homework.name

inline fun <reified T : KRecyclerItem<*>> KRecyclerView.invokeAtIndexAndResId(
    index: Int,
    resourceIdContains: Int,
    limit: Int = 10,
    skipItems: Int = 0,
    name: String = "$index",
    crossinline function: T.() -> Unit
) {
    val recycler = this
    val maxPosition = (limit + skipItems).coerceAtMost(getSize())
    var matchedCount = 0

    val targetPos = (skipItems until maxPosition).firstOrNull { position ->
        var found = false
        childAt<T>(position) {
            if (hasIdOrChildWithId(resourceIdContains) && index == matchedCount++) {
                found = true
            }
        }
        found
    } ?: throw IllegalStateException(
        "Элемент с индексом $index в пределах $maxPosition элементов не найден"
    )

    childAt<T>(targetPos) {
        name(recycler.getName().withParent(name))
        function()
    }
}