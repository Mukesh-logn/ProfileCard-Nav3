package com.example.profilecard

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import kotlinx.serialization.Serializable


@Serializable
sealed interface Screen : NavKey {
    @Serializable
    object ProfilePage : Screen

    @Serializable
    data class UserProfileDetailsScreen(val userProfile: UserProfile) : Screen
}


@Composable
fun UsersApplication() {
    val backStack = rememberNavBackStack<Screen>(Screen.ProfilePage)
    NavDisplay(
        backStack = backStack,
        onBack = { backStack.remove(backStack.last()) }, // handle back press
        entryProvider = { key ->
            when (key) {
                is Screen.ProfilePage -> NavEntry(key) {
                    MainScreen(onGoToDetails = { userProfile ->
                        backStack.add(Screen.UserProfileDetailsScreen(userProfile))
                    })
                }

                is Screen.UserProfileDetailsScreen -> NavEntry(key) {
                    UserProfileDetailsScreen(
                        userProfile = key.userProfile,
                    ) {
                        if (backStack.size > 1) {
                            backStack.remove(backStack.last())
                        }
                    }
                }

                else -> NavEntry(key) {
                    MainScreen()
                }
            }
        }
    )
}