package com.example.practice6to9

import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class WaterTrackerTest {
    @get:Rule
    val composeRule = createComposeRule()

    @Before
    fun openWaterTracker() {
        composeRule.setContent {
            MaterialTheme {
                WaterTracker()
            }
        }
    }

    @Test
    fun addWaterButtonAdds250EachTime() {
        val addWater = composeRule.onNodeWithText("+250 мл")
        addWater.assertIsDisplayed()
        composeRule.onNodeWithText("0 мл").assertIsDisplayed()

        addWater.performClick()
        composeRule.onNodeWithText("250 мл").assertIsDisplayed()

        addWater.performClick()
        composeRule.onNodeWithText("500 мл").assertIsDisplayed()
    }

    @Test
    fun finishDayButtonResetsWater() {
        val finishDay = composeRule.onNodeWithText("Завершить день")
        finishDay.assertIsDisplayed()
        composeRule.onNodeWithText("+250 мл").performClick()
        composeRule.onNodeWithText("250 мл").assertIsDisplayed()

        finishDay.performClick()
        composeRule.onNodeWithText("0 мл").assertIsDisplayed()
    }

    @Test
    fun streakGrowsWhenGoalIsMetAndResetsWhenItIsMissed() {
        val addWater = composeRule.onNodeWithText("+250 мл")
        val finishDay = composeRule.onNodeWithText("Завершить день")
        composeRule.onNodeWithText("Дней подряд: 0").assertIsDisplayed()

        repeat(6) { addWater.performClick() }
        finishDay.performClick()
        composeRule.onNodeWithText("Дней подряд: 1").assertIsDisplayed()

        repeat(7) { addWater.performClick() }
        finishDay.performClick()
        composeRule.onNodeWithText("Дней подряд: 2").assertIsDisplayed()

        repeat(5) { addWater.performClick() }
        finishDay.performClick()
        composeRule.onNodeWithText("Дней подряд: 0").assertIsDisplayed()
    }
}
