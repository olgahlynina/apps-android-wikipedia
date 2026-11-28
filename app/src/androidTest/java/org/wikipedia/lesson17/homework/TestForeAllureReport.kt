package org.wikipedia.lesson17.homework

import androidx.test.ext.junit.rules.ActivityScenarioRule
import com.kaspersky.components.alluresupport.withForcedAllureSupport
import com.kaspersky.kaspresso.kaspresso.Kaspresso
import com.kaspersky.kaspresso.testcases.api.testcase.TestCase
import org.junit.Rule
import org.junit.Test
import org.wikipedia.R
import org.wikipedia.lesson08.homework.ConfigureListItem
import org.wikipedia.lesson08.homework.CustomizeItem
import org.wikipedia.lesson08.homework.ExploreScreen
import org.wikipedia.lesson08.homework.FeaturedArticleItem
import org.wikipedia.lesson08.homework.FeedConfigureScreen
import org.wikipedia.lesson08.homework.OnboardingScreen
import org.wikipedia.main.MainActivity

class TestForeAllureReport : TestCase(kaspressoBuilder = Kaspresso.Builder.withForcedAllureSupport(true)) {

    @get:Rule
    val testRule = ActivityScenarioRule(MainActivity::class.java)

    @Test
    fun checkFeaturedArticleWorkflowSuccess() {
        run("Успешный сценарий: настройка ленты Explore и скрытие Featured Article") {
            step("Пропускает экран онбординга по кнопке Skip") {
                OnboardingScreen {
                    skipButton {
                        isVisible()
                        click()
                    }
                }
            }

            step("Проверяет наличие карточки Featured Article на экране Explore") {
                ExploreScreen {
                    items {
                        childWith<FeaturedArticleItem> {
                            withDescendant { withId(R.id.articleTitle) }
                        } perform {
                            title.isVisible()
                            textOfArticle.isVisible()
                            image.isVisible()
                        }
                    }
                }
            }

            step("Открывает настройки ленты через кнопку Customize") {
                ExploreScreen {
                    items {
                        childWith<CustomizeItem> {
                            withDescendant { withId(org.wikipedia.R.id.view_announcement_text) }
                        } perform {
                            announcementText.isVisible()
                            customizeButton {
                                isVisible()
                                click()
                            }
                        }
                    }
                }
            }

            step("Снимает чекбокс Featured Article в настройках") {
                FeedConfigureScreen {
                    configureList {
                        childWith<ConfigureListItem> {
                            withDescendant { withText(R.string.view_featured_article_card_title) }
                        } perform {
                            checkbox {
                                isVisible()
                                click()
                            }
                        }
                    }
                }
            }

            step("Возвращается назад на экран Explore") {
                FeedConfigureScreen {
                    backButton {
                        isVisible()
                        click()
                    }
                }
            }

            step("Проверяет, что блок Featured Article больше не отображается") {
                ExploreScreen {
                    featuredArticleHeader.doesNotExist()
                }
            }
        }
    }

    @Test
    fun checkOnboardingFailScenario() {
        run("Провальный сценарий: ошибка при проверке текста онбординга") {
            step("Проверяет отображение кнопки Skip") {
                OnboardingScreen.skipButton.isDisplayed()
            }

            step("Проверяет отображение основного заголовка") {
                OnboardingScreen.primaryText.isDisplayed()
            }

            step("Заведомо провальный шаг: проверяет несуществующий текст") {
                OnboardingScreen.primaryText.hasText("Несуществующий текст для падения теста")
            }
        }
    }
}