package com.example.toloanlender.presentation.ui.components

import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.toloanlender.presentation.navigation.authenticatedBottomBarItems
import com.example.toloanlender.presentation.navigation.navigateTo
import com.example.toloanlender.presentation.viewmodels.AuthViewModel
import com.example.toloanlender.utils.State



@Composable
fun BottomBar(
    navController: NavController,
    modifier: Modifier = Modifier,
    authViewModel: AuthViewModel
) {
    val authState by authViewModel.isAuthenticated.collectAsState()
    val currentUser by authViewModel.currentUser.collectAsState()

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val shouldShowBottomBar = when (authState) {
        is State.Success -> {
            val isAuthenticated = (authState as State.Success<Boolean>).data
            isAuthenticated &&
                    currentUser is State.Success &&
                    (currentUser as? State.Success)?.data?.status == "approved"
        }
        else -> false
    }

    if (shouldShowBottomBar) {
        NavigationBar(modifier = modifier) {
            authenticatedBottomBarItems.forEach { route ->
                NavigationBarItem(
                    selected = currentRoute == route.route,
                    onClick = {
                        navigateTo(navController, route.route)
                    },
                    icon = {
                        route.icon?.let {
                            Icon(
                                imageVector = it,
                                contentDescription = route.routeName
                            )
                        }
                    },
                    label = { Text(text = route.routeName) }
                )
            }
        }
    }
}
