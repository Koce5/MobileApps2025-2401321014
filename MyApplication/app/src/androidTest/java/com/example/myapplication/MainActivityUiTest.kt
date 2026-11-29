package com.example.myapplication

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class MainActivityUiTest {

    @get:Rule
    val activityRule = ActivityScenarioRule(MainActivity::class.java)

    @Test
    fun mainScreen_displaysTitleAndOpensEditorOnFabClick() {
        onView(withId(R.id.tvHeader))
            .check(matches(isDisplayed()))
            .check(matches(withText("Course Notes")))

        onView(withId(R.id.fabAddNote))
            .check(matches(isDisplayed()))
            .perform(click())

        onView(withId(R.id.etTitle))
            .check(matches(isDisplayed()))
        onView(withId(R.id.btnSaveNote))
            .check(matches(isDisplayed()))
    }
}