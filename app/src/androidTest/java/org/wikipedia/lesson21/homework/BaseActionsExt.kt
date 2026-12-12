package org.wikipedia.lesson21.homework

import android.view.View
import android.view.ViewGroup
import androidx.core.view.children
import androidx.test.espresso.UiController
import androidx.test.espresso.ViewAction
import androidx.test.espresso.matcher.ViewMatchers
import io.github.kakaocup.kakao.common.actions.BaseActions
import org.hamcrest.Matcher

class ViewIdMatcherAction(private val targetId: Int) : ViewAction {
    var isMatched: Boolean = false
        private set

    override fun getDescription() = "Check view or child has id: $targetId"

    override fun getConstraints(): Matcher<View> = ViewMatchers.isAssignableFrom(View::class.java)

    override fun perform(uiController: UiController?, view: View?) {
        val root = view ?: throw IllegalStateException("View not submitted")
        isMatched = root.id == targetId || root.findViewById<View>(targetId) != null
    }
}

class ViewClassMatcherAction(private val expectedClass: Class<out View>) : ViewAction {
    var isMatched: Boolean = false
        private set

    override fun getDescription() = "Check view or child is instance of ${expectedClass.simpleName}"

    override fun getConstraints(): Matcher<View> = ViewMatchers.isAssignableFrom(View::class.java)

    override fun perform(uiController: UiController?, view: View?) {
        val root = view ?: throw IllegalStateException("View not submitted")
        isMatched = hasMatchingChild(root)
    }

    private fun hasMatchingChild(current: View): Boolean {
        if (expectedClass.isInstance(current)) return true
        return (current as? ViewGroup)?.children?.any { hasMatchingChild(it) } ?: false
    }
}

fun BaseActions.hasIdOrChildWithId(resourceId: Int): Boolean =
    ViewIdMatcherAction(resourceId).also { view.perform(it) }.isMatched

fun BaseActions.hasClassOrChildWithClass(clazz: Class<out View>): Boolean =
    ViewClassMatcherAction(clazz).also { view.perform(it) }.isMatched