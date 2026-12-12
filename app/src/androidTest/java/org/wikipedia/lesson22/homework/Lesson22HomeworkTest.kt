package org.wikipedia.lesson22.homework

import androidx.test.ext.junit.rules.ActivityScenarioRule
import com.kaspersky.components.alluresupport.withForcedAllureSupport
import com.kaspersky.kaspresso.kaspresso.Kaspresso
import com.kaspersky.kaspresso.testcases.api.testcase.TestCase
import com.kaspersky.kaspresso.testcases.core.testcontext.TestContext
import org.junit.Rule
import org.junit.Test
import org.wikipedia.R
import org.wikipedia.lesson08.homework.ExploreScreen
import org.wikipedia.lesson08.homework.FeaturedArticleItem
import org.wikipedia.lesson18.homework.OnboardingScreen
import org.wikipedia.lesson20.homework.action
import org.wikipedia.lesson20.homework.verify
import org.wikipedia.lesson21.homework.invokeAtIndexAndResId
import org.wikipedia.main.MainActivity

class Lesson22HomeworkTest : TestCase(
    kaspressoBuilder = Kaspresso.Builder.withForcedAllureSupport()
) {

    @get:Rule
    val activityRule = ActivityScenarioRule(MainActivity::class.java)

    private fun TestContext<*>.openThemeBottomSheet() {
        action.click(OnboardingScreen.skipButton)
        ExploreScreen.items.invokeAtIndexAndResId<FeaturedArticleItem>(
            index = 0,
            resourceIdContains = R.id.articleTitle,
            name = "Карточка статьи дня"
        ) {
            action.click(title)
        }
        action.click(ArticleBottomBarScreen.closeGameDialogButton)
        action.click(ArticleBottomBarScreen.themeButton)
    }

    @Test
    fun changeFontSizeInThemeSettingsTest() {
        run {
            openThemeBottomSheet()

            ThemeBottomSheetScreen.fontSettingsWidget {
                action.click(increaseFontSizeButton)
                verify {
                    hasText(fontSizeText, "110%")
                }

                action.click(decreaseFontSizeButton)
                action.click(decreaseFontSizeButton)
                verify {
                    hasText(fontSizeText, "90%")
                }
            }
        }
    }

    @Test
    fun toggleMatchSystemThemeTest() {
        run {
            openThemeBottomSheet()

            ThemeBottomSheetScreen.themeSettingsWidget {
                action.click(matchSystemThemeSwitch)
                verify {
                    isEnabled(darkThemeButton)
                    isEnabled(blackThemeButton)
                }

                action.click(matchSystemThemeSwitch)
                verify {
                    isDisabled(darkThemeButton)
                    isDisabled(blackThemeButton)
                }
            }
        }
    }
}