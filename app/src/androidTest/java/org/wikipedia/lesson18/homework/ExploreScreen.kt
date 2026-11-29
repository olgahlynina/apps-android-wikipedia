package org.wikipedia.lesson18.homework

import io.github.kakaocup.kakao.image.KImageView
import io.github.kakaocup.kakao.recycler.KRecyclerView
import io.github.kakaocup.kakao.text.KTextView
import org.wikipedia.R
import org.wikipedia.feed.view.FeedView
import org.wikipedia.lesson08.homework.CustomizeItem
import org.wikipedia.lesson08.homework.DateItem
import org.wikipedia.lesson08.homework.FeaturedArticleItem
import org.wikipedia.lesson08.homework.InTheNewsItem
import org.wikipedia.lesson08.homework.SearchItem
import org.wikipedia.lesson08.homework.TopReadItem

object ExploreScreen : NamedScreen<ExploreScreen>() {

    override val screenName = "Экран Explore"
    override val layoutId = R.layout.fragment_feed
    override val viewClass = FeedView::class.java

    val logo = KImageView {
        withId(R.id.main_toolbar_wordmark)
    }.name(withParent("Логотип Wikipedia"))

    val primaryText = KTextView {
        withId(R.id.primaryTextView)
    }.name(withParent("Основной заголовок"))

    val inTheNewsHeader = KTextView {
        withId(R.id.view_card_header_title)
        withText("In the news")
    }.name(withParent("Заголовок In the news"))

    val topReadHeader = KTextView {
        withId(R.id.view_card_header_title)
        withText("Top read")
    }.name(withParent("Заголовок Top read"))

    val featuredArticleHeader = KTextView {
        withId(R.id.view_card_header_title)
        withText("Featured article")
    }.name(withParent("Заголовок Featured article"))

    val items = KRecyclerView(
        builder = {
            withId(R.id.feed_view)
        },
        itemTypeBuilder = {
            itemType(::SearchItem)
            itemType(::CustomizeItem)
            itemType(::DateItem)
            itemType(::FeaturedArticleItem)
        }
    ).name(withParent("Список виджетов"))

    val topReadList = KRecyclerView(
        builder = {
            withId(R.id.view_list_card_list)
        },
        itemTypeBuilder = {
            itemType(::TopReadItem)
        }
    ).name(withParent("Список Top read"))

    val inTheNewsList = KRecyclerView(
        builder = {
            withId(R.id.news_cardview_recycler_view)
        },
        itemTypeBuilder = {
            itemType(::InTheNewsItem)
        }
    ).name(withParent("Список новостей"))
}