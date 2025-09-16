package com.example.profilecard

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.profilecard.ui.theme.MyTheme
import com.example.profilecard.ui.theme.lightGreen
import com.example.profilecard.ui.theme.shapes


@Composable
fun MainScreen(
    modifier: Modifier = Modifier,
    userProfiles: ArrayList<UserProfile> = userProfileList,
    onGoToDetails: (UserProfile) -> Unit = {}
) {
    Scaffold(
        topBar = {
            AppBar(modifier, "Message Contact", Icons.Default.Home, null)
        },
        modifier = modifier
    ) { innerPadding ->
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            LazyColumn {
                items(userProfiles) { userProfile ->
                    ProfileCard(userProfile = userProfile, onClick = { onGoToDetails(userProfile) })
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppBar(
    modifier: Modifier = Modifier,
    title: String,
    icon: ImageVector,
    onIConClick: (() -> Unit)?
) {
    TopAppBar(
        modifier = modifier
            .wrapContentSize()
            .clickable {
                onIConClick?.let { it() }
            },
        navigationIcon = {
            Icon(
                icon,
                contentDescription = "home",
                modifier = modifier.padding(horizontal = 12.dp),
            )
        },
        title = { Text(title) },
        colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.primary),
    )
}


@Composable
fun ProfileCard(modifier: Modifier = Modifier, userProfile: UserProfile, onClick: () -> Unit) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(top = 8.dp, bottom = 8.dp, start = 16.dp, end = 16.dp)
            .wrapContentHeight(align = Alignment.Top),
        elevation = CardDefaults.elevatedCardElevation(8.dp),
        colors = CardDefaults.elevatedCardColors(),
        shape = shapes.medium,
        onClick = onClick
    ) {
        Row(
            modifier = modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Start
        ) {
            ProfilePicture(modifier, userProfile)
            ProfileContent(modifier, userProfile)
        }
    }
}


@Composable
fun ProfileContent(
    modifier: Modifier = Modifier,
    userProfile: UserProfile,
    alignment: Alignment.Horizontal = Alignment.Start
) {
    Column(
        modifier = modifier.padding(8.dp),
        horizontalAlignment = alignment,
    ) {
        Text(
            userProfile.name,
            style = MaterialTheme.typography.headlineSmall,
            color = if (userProfile.status) Color.Black.copy(alpha = 1f) else Color.Black.copy(alpha = .5f)
        )
        val localTextAlpha = compositionLocalOf { 1f }
        CompositionLocalProvider(localTextAlpha provides 0.5f) {
            Text(
                if (userProfile.status) "Active Now" else "Offline",
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.alpha(localTextAlpha.current)
            )
        }
    }
}

@Composable
fun ProfilePicture(modifier: Modifier = Modifier, userProfile: UserProfile) {
    Card(
        shape = CircleShape,
        border = BorderStroke(
            width = 2.dp, color = if (userProfile.status) lightGreen else Color.Red
        ),
        elevation = CardDefaults.elevatedCardElevation(8.dp),
        modifier = modifier.padding(16.dp),
    ) {
        AsyncImage(
            model = userProfile.icon, // can be a URL or local resource id
            contentDescription = "Profile Image",
            contentScale = ContentScale.Crop,
            modifier = modifier.size(70.dp)
        )
    }

}

@Composable
fun UserProfileDetailsScreen(
    modifier: Modifier = Modifier, userProfile: UserProfile, onNavigateBack: () -> Unit = {}
) {
    Scaffold(topBar = {
        AppBar(
            modifier, "Message Contact Details", Icons.AutoMirrored.Filled.ArrowBack
        ) {
            onNavigateBack()
        }
    }, modifier = modifier) { innerPadding ->
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            Column(
                modifier = modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Top
            ) {
                ProfilePicture(modifier.size(250.dp), userProfile)
                ProfileContent(modifier, userProfile, Alignment.CenterHorizontally)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun UserListPreview() {
    MyTheme {
        MainScreen()
    }
}

@Preview(showBackground = true)
@Composable
fun UserProfileDetailsPreview() {
    MyTheme {
        UserProfileDetailsScreen(userProfile = userProfileList[0])
    }
}