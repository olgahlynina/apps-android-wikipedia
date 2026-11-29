package org.wikipedia.lesson18.homework

import android.view.View
import androidx.appcompat.widget.AppCompatImageView
import io.github.kakaocup.kakao.image.KImageView
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.Matcher
import org.wikipedia.R

class InTheNewsItem(matcher: Matcher<View>) : KRecyclerItem<InTheNewsItem>(matcher) {

    val image by lazy {
        KImageView(parent = matcher) {
            withId(R.id.horizontal_scroll_list_item_image)
            isInstanceOf(AppCompatImageView::class.java)
            isDisplayed()
        }.name(withParent("Картинка новости"))
    }

    val text by lazy {
        KTextView(parent = matcher) {
            withId(R.id.horizontal_scroll_list_item_text)
        }.name(withParent("Текст новости"))
    }
}