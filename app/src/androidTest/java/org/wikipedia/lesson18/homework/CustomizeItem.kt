package org.wikipedia.lesson18.homework

import android.view.View
import io.github.kakaocup.kakao.image.KImageView
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.Matcher
import org.wikipedia.R

class CustomizeItem(matcher: Matcher<View>) : KRecyclerItem<CustomizeItem>(matcher) {

    val image by lazy {
        KImageView(parent = matcher) {
            withId(R.id.view_announcement_header_image)
        }.name(withParent("Картинка"))
    }

    val announcementText by lazy {
        KTextView(parent = matcher) {
            withId(R.id.view_announcement_text)
        }.name(withParent("Текст объявления"))
    }

    val customizeButton by lazy {
        KButton(parent = matcher) {
            withId(R.id.view_announcement_action_positive)
        }.name(withParent("Кнопка Customize"))
    }

    val gotItButton by lazy {
        KButton(parent = matcher) {
            withId(R.id.view_announcement_action_negative)
        }.name(withParent("Кнопка Got it"))
    }
}