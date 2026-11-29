package org.wikipedia.lesson18.homework

import android.view.View
import androidx.appcompat.widget.AppCompatImageView
import com.google.android.material.textview.MaterialTextView
import io.github.kakaocup.kakao.image.KImageView
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.Matcher
import org.wikipedia.R

class SearchItem(matcher: Matcher<View>) : KRecyclerItem<SearchItem>(matcher) {

    val icon by lazy {
        KImageView(parent = matcher) {
            isInstanceOf(AppCompatImageView::class.java)
            isDisplayed()
        }.name(withParent("Иконка поиска"))
    }

    val input by lazy {
        KTextView(parent = matcher) {
            isInstanceOf(MaterialTextView::class.java)
        }.name(withParent("Поле поиска"))
    }

    val voiceButton by lazy {
        KButton(parent = matcher) {
            withId(R.id.voice_search_button)
        }.name(withParent("Кнопка голосового поиска"))
    }
}