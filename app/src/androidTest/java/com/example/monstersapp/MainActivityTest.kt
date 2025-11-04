package com.example.monstersapp

import androidx.test.core.app.ActivityScenario
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.*
import androidx.test.ext.junit.runners.AndroidJUnit4
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import org.hamcrest.Matchers.not
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TestName
import org.junit.runner.RunWith
import java.io.IOException
import kotlin.jvm.Throws

@HiltAndroidTest
@RunWith(AndroidJUnit4::class)
class MainActivityTest {

    @get:Rule(order = 0)
    var hiltRule = HiltAndroidRule(this)

    @get:Rule(order = 1)
    val nameRule = TestName()

    @Before
    fun setUp() {
        hiltRule.inject()
    }

    @Test
    fun playerAndComputerShouldBeSelectedTest() {
        ActivityScenario.launch(MainActivity::class.java)

        onView(withId(R.id.recyclerview_monsters))
            .perform(
                androidx.test.espresso.contrib.RecyclerViewActions
                    .actionOnItemAtPosition<androidx.recyclerview.widget.RecyclerView.ViewHolder>(0, click())
            )

        onView(withId(R.id.my_monster)).check(matches(isDisplayed()))
        onView(withId(R.id.enemy_monster)).check(matches(isDisplayed()))
    }

    @Test
    fun unselectedElementStartDisplayShouldNotBeNullTest() {
        ActivityScenario.launch(MainActivity::class.java)
        onView(withId(R.id.button_start_battle))
            .check(matches(not(isEnabled())))
    }

    @Test
    @Throws(IOException::class)
    fun startBattleTest() {
        ActivityScenario.launch(MainActivity::class.java)

        onView(withId(R.id.recyclerview_monsters))
            .perform(
                androidx.test.espresso.contrib.RecyclerViewActions
                    .actionOnItemAtPosition<androidx.recyclerview.widget.RecyclerView.ViewHolder>(0, click())
            )

        Thread.sleep(1000)

        onView(withId(R.id.button_start_battle))
            .check(matches(isEnabled()))
            .perform(click())

        onView(withId(R.id.button_start_battle))
            .check(matches(isDisplayed()))
    }
}