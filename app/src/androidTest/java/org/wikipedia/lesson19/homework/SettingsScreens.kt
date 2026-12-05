package org.wikipedia.lesson19.homework

import android.view.View
import android.widget.CompoundButton
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.recycler.KRecyclerView
import io.github.kakaocup.kakao.switch.KSwitch
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.Matcher
import org.wikipedia.R
import org.wikipedia.lesson18.homework.NamedScreen
import org.wikipedia.lesson18.homework.name
import org.wikipedia.lesson18.homework.withParent

object BottomNavScreen : NamedScreen<BottomNavScreen>() {
    override val screenName = "Нижнее меню навигации"
    override val layoutId: Int? = null
    override val viewClass: Class<*>? = null

    val moreButton = KView {
        withId(R.id.nav_tab_more)
    }.name(withParent("Кнопка More"))

    val settingsItem = KView {
        withId(R.id.main_drawer_settings_container)
    }.name(withParent("Пункт Settings"))
}

object SettingsScreen : NamedScreen<SettingsScreen>() {
    override val screenName = "Экран настроек"
    override val layoutId: Int? = null
    override val viewClass: Class<*>? = null

    val items = KRecyclerView(
        builder = { withId(androidx.preference.R.id.recycler_view) },
        itemTypeBuilder = {
            itemType(::SwitchSettingItem)
        }
    ).name(withParent("Список настроек"))
}

class SwitchSettingItem(matcher: Matcher<View>) : KRecyclerItem<SwitchSettingItem>(matcher) {
    val title = KTextView(matcher) {
        withId(android.R.id.title)
    }.name(withParent("Заголовок настройки"))

    val switch = KSwitch(matcher) {
        isInstanceOf(CompoundButton::class.java)
    }.name(withParent("Тогл Show link previews"))

object TopReadScreen : NamedScreen<TopReadScreen>() {
    override val screenName = "Экран Top read"
    override val layoutId: Int? = null
    override val viewClass: Class<*>? = null

    val items = KRecyclerView(
        builder = { withId(R.id.view_list_card_list) },
        itemTypeBuilder = {
            itemType { org.wikipedia.lesson18.homework.TopReadItem(it) }
        }
    ).name(withParent("Список Top read"))
}
}