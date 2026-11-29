package org.wikipedia.lesson18.homework

import android.view.View
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.image.KImageView
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.Matcher
import org.wikipedia.R

class TopReadItem(matcher: Matcher<View>) : KRecyclerItem<TopReadItem>(matcher) {

    val number by lazy {
        KTextView(parent = matcher) {
            withId(R.id.numberView)
        }.name(withParent("Порядковый номер"))
    }

    val title by lazy {
        KTextView(parent = matcher) {
            withId(R.id.view_list_card_item_title)
        }.name(withParent("Заголовок"))
    }

    val subtitle by lazy {
        KTextView(parent = matcher) {
            withId(R.id.view_list_card_item_subtitle)
        }.name(withParent("Подзаголовок"))
    }

    val graph by lazy {
        KView(parent = matcher) {
            withId(R.id.view_list_card_item_graph)
        }.name(withParent("График просмотров"))
    }

    val pageViews by lazy {
        KTextView(parent = matcher) {
            withId(R.id.view_list_card_item_pageviews)
        }.name(withParent("Количество просмотров"))
    }

    val cardImage by lazy {
        KImageView(parent = matcher) {
            withId(R.id.view_list_card_item_image)
        }.name(withParent("Картинка"))
    }
}