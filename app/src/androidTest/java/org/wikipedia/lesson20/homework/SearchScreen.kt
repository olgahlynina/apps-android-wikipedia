package org.wikipedia.lesson20.homework

import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.edit.KEditText
import org.wikipedia.R
import org.wikipedia.lesson18.homework.NamedScreen
import org.wikipedia.lesson18.homework.name

object SearchScreen : NamedScreen<SearchScreen>() {
    override val screenName = "Экран поиска"
    override val layoutId: Int? = null
    override val viewClass: Class<*>? = null

    val searchTabButton = KView {
        withId(R.id.nav_tab_search)
    }.name(withParent("Вкладка поиска в нижнем меню"))

    val searchContainer = KView {
        withId(R.id.search_container)
    }.name(withParent("Контейнер поиска"))

    val searchInput = KEditText {
        withId(androidx.appcompat.R.id.search_src_text)
    }.name(withParent("Поле ввода поиска"))
}
