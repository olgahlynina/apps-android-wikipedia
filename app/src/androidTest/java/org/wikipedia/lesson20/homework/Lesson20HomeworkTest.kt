package org.wikipedia.lesson20.homework

import androidx.test.espresso.Espresso.closeSoftKeyboard
import androidx.test.ext.junit.rules.ActivityScenarioRule
import com.kaspersky.components.alluresupport.withForcedAllureSupport
import com.kaspersky.kaspresso.kaspresso.Kaspresso
import com.kaspersky.kaspresso.testcases.api.testcase.TestCase
import org.junit.Rule
import org.junit.Test
import org.wikipedia.lesson08.homework.SearchItem
import org.wikipedia.lesson18.homework.ExploreScreen
import org.wikipedia.lesson18.homework.OnboardingScreen
import org.wikipedia.lesson18.homework.invokeAtIndex
import org.wikipedia.lesson18.homework.invokeWithText
import org.wikipedia.lesson19.homework.BottomNavScreen
import org.wikipedia.lesson19.homework.SettingsScreen
import org.wikipedia.lesson19.homework.SwitchSettingItem
import org.wikipedia.main.MainActivity

class Lesson20HomeworkTest : TestCase(
    kaspressoBuilder = Kaspresso.Builder.withForcedAllureSupport()
) {

    @get:Rule
    val activityRule = ActivityScenarioRule(MainActivity::class.java)

    @Test
    fun customActionAndAssertionTest() {
        run {
            action.multiAction(OnboardingScreen.skipButton)

            ExploreScreen.items.invokeAtIndex<SearchItem>(0) {
                action.click(input)
            }
            action.click(SearchScreen.searchInput)

            action.multiAction(SearchScreen.searchInput)
            verify.equalsWithTrim(SearchScreen.searchInput, "On")

            closeSoftKeyboard()
            action.pressBack()
            action.pressBack()

            action.click(BottomNavScreen.moreButton)
            action.click(BottomNavScreen.settingsItem)

            SettingsScreen.items.invokeWithText<SwitchSettingItem>("Download only over Wi-Fi") {
                action.multiAction(switch)
                verify.isChecked(switch)
            }
        }
    }
}