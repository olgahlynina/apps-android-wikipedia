package org.wikipedia.lesson22.homework

import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.text.KTextView
import org.wikipedia.lesson18.homework.NamedScreen
import org.wikipedia.lesson18.homework.name

object ArticleBottomBarScreen : NamedScreen<ArticleBottomBarScreen>() {
    override val screenName = "Нижняя панель статьи"
    override val layoutId: Int? = null
    override val viewClass: Class<*>? = null

    val closeGameDialogButton by lazy {
        KView {
            withContentDescription("Close")
        }.name(withParent("Крестик закрытия окна игры"))
    }

    val themeButton by lazy {
        KTextView {
            withText("Theme")
        }.name(withParent("Кнопка Theme"))
    }
}

object ThemeBottomSheetScreen : NamedScreen<ThemeBottomSheetScreen>() {
    override val screenName = "Боттомшит настройки темы"
    override val layoutId: Int? = null
    override val viewClass: Class<*>? = null

    val fontSettingsWidget by lazy {
        FontSettingsWidget {
            withId(com.google.android.material.R.id.design_bottom_sheet)
        }.name(withParent("Виджет настройки шрифта"))
    }

    val readingFocusModeWidget by lazy {
        ReadingFocusModeWidget {
            withId(com.google.android.material.R.id.design_bottom_sheet)
        }.name(withParent("Виджет Reading focus mode"))
    }

    val themeSettingsWidget by lazy {
        ThemeSettingsWidget {
            withId(com.google.android.material.R.id.design_bottom_sheet)
        }.name(withParent("Виджет тем оформления"))
    }
}