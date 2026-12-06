package org.wikipedia.lesson20.homework

import com.kaspersky.kaspresso.testcases.core.testcontext.TestContext
import io.github.kakaocup.kakao.check.CheckableAssertions
import io.github.kakaocup.kakao.common.actions.BaseActions
import io.github.kakaocup.kakao.common.assertions.BaseAssertions
import io.github.kakaocup.kakao.common.views.KBaseView
import io.github.kakaocup.kakao.text.TextViewAssertions
import org.wikipedia.lesson18.homework.getName

abstract class StepsDsl<T : StepsDsl<T>> {
    abstract val self: T

    operator fun invoke(fnc: T.() -> Unit) {
        self.fnc()
    }
}

class StepDefinitions(private val testContext: TestContext<*>) {

    fun click(step: String, element: BaseActions) {
        execute(step) {
            element.click()
        }
    }

    fun isDisplayed(step: String, element: BaseAssertions) {
        execute(step) {
            element.isDisplayed()
        }
    }

    fun hasText(step: String, element: TextViewAssertions, text: String, isSubstring: Boolean) {
        execute(step) {
            if (isSubstring) {
                element.containsText(text)
            } else {
                element.hasText(text)
            }
        }
    }

    fun doesNotExist(step: String, element: BaseAssertions) {
        execute(step) {
            element.doesNotExist()
        }
    }

    fun isNotChecked(step: String, element: CheckableAssertions) {
        execute(step) {
            element.isNotChecked()
        }
    }

    fun isChecked(step: String, element: CheckableAssertions) {
        execute(step) {
            element.isChecked()
        }
    }

    fun multiAction(step: String, element: KBaseView<*>, text: String) {
        execute(step) {
            element.multiAction(text)
        }
    }

    fun equalsWithTrim(step: String, element: TextViewAssertions, text: String) {
        execute(step) {
            element.equalsWithTrim(text)
        }
    }

    fun pressBack(step: String) {
        execute(step) {
            testContext.device.uiDevice.pressBack()
        }
    }

    private fun execute(step: String, fnc: () -> Unit) {
        testContext.step(step) {
            fnc()
        }
    }
}

// Шаги действий
class Actions(private val steps: StepDefinitions) : StepsDsl<Actions>() {
    override val self = this

    fun click(element: BaseActions) {
        steps.click("Нажимает на '${element.getName()}'", element)
    }

    fun multiAction(element: KBaseView<*>, text: String = "On") {
        steps.multiAction("Выполняет multiAction ('$text') для '${element.getName()}'", element, text)
    }

    fun pressBack() {
        steps.pressBack("Нажимает системную кнопку Back")
    }
}

// Шаги проверок
class Verify(private val steps: StepDefinitions) : StepsDsl<Verify>() {
    override val self = this

    fun isDisplayed(element: BaseAssertions) {
        steps.isDisplayed(
            "Проверяет, что отображается '${(element as BaseActions).getName()}'",
            element
        )
    }

    fun hasText(element: TextViewAssertions, text: String) {
        steps.hasText(
            "Проверяет что текст в элементе '${(element as BaseActions).getName()}' эквивалентен '$text'",
            element,
            text,
            false
        )
    }

    fun containsText(element: TextViewAssertions, text: String) {
        steps.hasText(
            "Проверяет что текст в элементе '${(element as BaseActions).getName()}' содержит подстроку '$text'",
            element,
            text,
            true
        )
    }

    fun doesNotExist(element: BaseAssertions) {
        steps.doesNotExist(
            "Проверяет, что элемент '${(element as BaseActions).getName()}' отсутствует",
            element
        )
    }

    fun isNotChecked(element: CheckableAssertions) {
        steps.isNotChecked(
            "Проверяет, что переключатель '${(element as BaseActions).getName()}' выключен",
            element
        )
    }

    fun isChecked(element: CheckableAssertions) {
        steps.isChecked(
            "Проверяет, что переключатель '${(element as BaseActions).getName()}' включен",
            element
        )
    }

    fun equalsWithTrim(element: TextViewAssertions, text: String) {
        steps.equalsWithTrim(
            "Проверяет что текст в '${(element as BaseActions).getName()}' после trim равен '$text'",
            element,
            text
        )
    }
}

// Расширения для TestContext с кэшем
private val steps = mutableMapOf<String, StepsDsl<*>>()

val TestContext<*>.action: Actions
    get() {
        return steps.getOrPut(getId(this, "action")) {
            Actions(StepDefinitions(this))
        } as Actions
    }

val TestContext<*>.verify: Verify
    get() {
        return steps.getOrPut(getId(this, "verify")) {
            Verify(StepDefinitions(this))
        } as Verify
    }

private fun getId(testContext: TestContext<*>, stepType: String): String {
    return "${testContext.hashCode()}-$stepType"
}