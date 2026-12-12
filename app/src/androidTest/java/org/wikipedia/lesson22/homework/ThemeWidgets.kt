package org.wikipedia.lesson22.homework

import io.github.kakaocup.kakao.common.builders.ViewBuilder
import io.github.kakaocup.kakao.switch.KSwitch
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView
import org.wikipedia.R
import org.wikipedia.lesson18.homework.name
import org.wikipedia.lesson18.homework.withParent

class FontSettingsWidget(builder: ViewBuilder.() -> Unit) : KWidget<FontSettingsWidget>(builder) {

    val fontSizeText by lazy {
        KTextView(matcher) {
            withId(R.id.text_size_percent)
        }.name(withParent("Текущий размер шрифта"))
    }

    val decreaseFontSizeButton by lazy {
        KTextView(matcher) {
            withId(R.id.buttonDecreaseTextSize)
        }.name(withParent("Кнопка уменьшения шрифта"))
    }

    val increaseFontSizeButton by lazy {
        KTextView(matcher) {
            withId(R.id.buttonIncreaseTextSize)
        }.name(withParent("Кнопка увеличения шрифта"))
    }

    val sansSerifButton by lazy {
        KButton(matcher) {
            withId(R.id.button_font_family_sans_serif)
        }.name(withParent("Шрифт sans-serif"))
    }

    val serifButton by lazy {
        KButton(matcher) {
            withId(R.id.button_font_family_serif)
        }.name(withParent("Шрифт serif"))
    }
}

class ReadingFocusModeWidget(builder: ViewBuilder.() -> Unit) : KWidget<ReadingFocusModeWidget>(builder) {

    val readingFocusSwitch by lazy {
        KSwitch(matcher) {
            withId(R.id.theme_chooser_reading_focus_mode_switch)
        }.name(withParent("Переключатель Reading focus mode"))
    }
}

class ThemeSettingsWidget(builder: ViewBuilder.() -> Unit) : KWidget<ThemeSettingsWidget>(builder) {

    val lightThemeButton by lazy {
        KButton(matcher) {
            withId(R.id.button_theme_light)
        }.name(withParent("Светлая тема"))
    }

    val sepiaThemeButton by lazy {
        KButton(matcher) {
            withId(R.id.button_theme_sepia)
        }.name(withParent("Тема Sepia"))
    }

    val darkThemeButton by lazy {
        KButton(matcher) {
            withId(R.id.button_theme_dark)
        }.name(withParent("Тёмная тема Dark"))
    }

    val blackThemeButton by lazy {
        KButton(matcher) {
            withId(R.id.button_theme_black)
        }.name(withParent("Чёрная тема Black"))
    }

    val matchSystemThemeSwitch by lazy {
        KSwitch(matcher) {
            withId(R.id.theme_chooser_match_system_theme_switch)
        }.name(withParent("Переключатель Match system theme"))
    }

    val dimImagesSwitch by lazy {
        KSwitch(matcher) {
            withId(R.id.theme_chooser_dark_mode_dim_images_switch)
        }.name(withParent("Переключатель Image dimming"))
    }
}
