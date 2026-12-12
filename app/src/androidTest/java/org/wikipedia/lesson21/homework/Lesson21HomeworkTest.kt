package org.wikipedia.lesson21.homework

import androidx.test.ext.junit.rules.ActivityScenarioRule
import com.kaspersky.components.alluresupport.withForcedAllureSupport
import com.kaspersky.kaspresso.kaspresso.Kaspresso
import com.kaspersky.kaspresso.testcases.api.testcase.TestCase
import org.junit.Rule
import org.junit.Test
import org.wikipedia.lesson18.homework.OnboardingScreen
import org.wikipedia.lesson19.homework.BottomNavScreen
import org.wikipedia.lesson20.homework.action
import org.wikipedia.lesson20.homework.verify
import org.wikipedia.main.MainActivity

class Lesson21HomeworkTest : TestCase(
    kaspressoBuilder = Kaspresso.Builder.withForcedAllureSupport()
) {

    @get:Rule
    val activityRule = ActivityScenarioRule(MainActivity::class.java)

    @Test
    fun settingsRecyclerByIdTest() {
        run {
            action.click(OnboardingScreen.skipButton)
            action.click(BottomNavScreen.moreButton)
            action.click(BottomNavScreen.settingsItem)

            SettingsScreen.items.invokeAtIndexAndResId<SwitchSettingItem>(
                index = 1,
                resourceIdContains = androidx.preference.R.id.switchWidget,
                name = "Второй блок с чекбоксом"
            ) {
                action.click(title)
                action.click(title)
                verify.isChecked(switch)
            }

            SettingsScreen.items.invokeAtIndexAndResId<RightIconSettingItem>(
                index = 2,
                resourceIdContains = android.R.id.icon,
                name = "Третий блок с иконкой справа"
            ) {
                verify.hasText(title, "Explore feed")
            }
        }
    }
}