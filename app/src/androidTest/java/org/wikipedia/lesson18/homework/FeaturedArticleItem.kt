package org.wikipedia.lesson18.homework

import android.view.View
import io.github.kakaocup.kakao.image.KImageView
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.Matcher
import org.wikipedia.R

class FeaturedArticleItem(matcher: Matcher<View>) : KRecyclerItem<FeaturedArticleItem>(matcher) {

    val image by lazy {
        KImageView(parent = matcher) {
            withId(R.id.articleImage)
        }.name(withParent("Картинка статьи"))
    }

    val title by lazy {
        KTextView(parent = matcher) {
            withId(R.id.articleTitle)
        }.name(withParent("Заголовок статьи"))
    }

    val textOfArticle by lazy {
        KTextView(parent = matcher) {
            withId(R.id.articleExtract)
        }.name(withParent("Текст статьи"))
    }
}