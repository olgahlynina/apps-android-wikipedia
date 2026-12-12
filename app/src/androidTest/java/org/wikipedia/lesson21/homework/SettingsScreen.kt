package org.wikipedia.lesson21.homework

import android.view.View
import android.widget.CompoundButton
import io.github.kakaocup.kakao.image.KImageView
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.recycler.KRecyclerView
import io.github.kakaocup.kakao.switch.KSwitch
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.Matcher
import org.wikipedia.lesson18.homework.NamedScreen
import org.wikipedia.lesson18.homework.name
import org.wikipedia.lesson18.homework.withParent


object SettingsScreen : NamedScreen<SettingsScreen>() {
    override val screenName = "Экран настроек"
    override val layoutId: Int? = null
    override val viewClass: Class<*>? = null

    val items = KRecyclerView(
        builder = { withId(androidx.preference.R.id.recycler_view) },
        itemTypeBuilder = {
            itemType(::SwitchSettingItem)
            itemType(::RightIconSettingItem)
        }
    ).name(withParent("Список настроек"))
}

class SwitchSettingItem(private val parentMatcher: Matcher<View>) : KRecyclerItem<SwitchSettingItem>(parentMatcher) {
    val title
        get() = KTextView(parentMatcher) {
            withId(android.R.id.title)
        }.name(withParent("Заголовок настройки"))

    val switch
        get() = KSwitch(parentMatcher) {
            isInstanceOf(CompoundButton::class.java)
        }.name(withParent("Чекбокс"))
}

class RightIconSettingItem(private val parentMatcher: Matcher<View>) : KRecyclerItem<RightIconSettingItem>(parentMatcher) {
    val title
        get() = KTextView(parentMatcher) {
            withId(android.R.id.title)
        }.name(withParent("Заголовок пункта с иконкой"))

    val rightIcon
        get() = KImageView(parentMatcher) {
            withId(android.R.id.icon)
        }.name(withParent("Иконка справа"))
}