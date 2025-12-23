package com.example.notesapp;

import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.closeSoftKeyboard;
import static androidx.test.espresso.action.ViewActions.typeText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

@RunWith(AndroidJUnit4.class)
public class NotesUiTest {

    @Rule
    public ActivityScenarioRule<MainActivity> rule =
            new ActivityScenarioRule<>(MainActivity.class);

    @Test
    public void addNote_thenNoteNameAppearsInList() {
        String testName = "UI Test Note";
        String testContent = "Hello from Espresso";

        // Open AddNoteActivity
        onView(withId(R.id.btnAdd)).perform(click());

        // Type note name + content
        onView(withId(R.id.txtNoteName))
                .perform(typeText(testName), closeSoftKeyboard());

        onView(withId(R.id.txtNoteContent))
                .perform(typeText(testContent), closeSoftKeyboard());

        // Save note (AddNoteActivity finishes, returns to MainActivity)
        onView(withId(R.id.btnSave)).perform(click());

        // Verify the new note name is displayed in the list on MainActivity
        onView(withText(testName)).check(matches(isDisplayed()));
    }
}
