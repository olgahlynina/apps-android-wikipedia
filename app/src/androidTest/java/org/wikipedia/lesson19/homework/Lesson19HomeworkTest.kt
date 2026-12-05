package org.wikipedia.lesson19.homework


import androidx.test.ext.junit.rules.ActivityScenarioRule
import com.kaspersky.components.alluresupport.withForcedAllureSupport
import com.kaspersky.kaspresso.kaspresso.Kaspresso
import com.kaspersky.kaspresso.testcases.api.testcase.TestCase
import org.junit.Rule
import org.junit.Test
import org.wikipedia.lesson18.homework.ExploreScreen
import org.wikipedia.lesson18.homework.OnboardingScreen
import org.wikipedia.lesson18.homework.TopReadItem
import org.wikipedia.lesson18.homework.invokeAtIndex
import org.wikipedia.lesson18.homework.invokeWithText
import org.wikipedia.main.MainActivity

class Lesson19HomeworkTest : TestCase(
    kaspressoBuilder = Kaspresso.Builder.withForcedAllureSupport()
) {

    @get:Rule
    val activityRule = ActivityScenarioRule(MainActivity::class.java)

    @Test
    fun checkTopReadThirdBlockImageTest() {
        run {
            action.click(OnboardingScreen.skipButton)

            ExploreScreen.items.scrollTo {
                withDescendant { withText("Top read") }
            }
            action.click(ExploreScreen.topReadHeader)

            SwitchSettingItem.TopReadScreen.items.invokeAtIndex<TopReadItem>(2) {
                verify.isDisplayed(cardImage)
            }
        }
    }

    @Test
    fun disableShowLinkPreviewsTest() {
        run {
            action.click(OnboardingScreen.skipButton)
            action.click(BottomNavScreen.moreButton)
            action.click(BottomNavScreen.settingsItem)

            SettingsScreen.items.invokeWithText<SwitchSettingItem>("Show link previews") {
                action.click(switch)
                verify.isNotChecked(switch)
            }
        }
    }
}