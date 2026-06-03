package com.softserveacademy.projectlab01

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.softserveacademy.projectlab01.ui.theme.ProjectLab01Theme

@Composable
fun UserCard(
    user: User,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(modifier = modifier
        .clickable(onClick = onClick)
    ) {
        UserAvatar(user)
        UserDescription(user)
    }
}

@Composable
fun UserDescription(user: User) {
    Column() {
        Text(text = user.name)
        Text(text = " ${ user.lastSeen } minutes ago..")
    }
}

@Composable
fun UserAvatar(
    user: User,
) {
    Box(
    ) {
        Image(
            painter = user.image,
            contentDescription = user.name,
            modifier = Modifier
                .clip(shape = CircleShape)
                .size(80.dp)
        )

        // Icon
        Icon(Icons.Default.CheckCircle, contentDescription = "Check Mark")
    }

}

@Preview(showBackground = true)
@Composable
fun UserCardPreview() {
    val user = User("Maceo Parker", painterResource(R.drawable.maceo), 10)
    val user2 = User("James Brown", painterResource(R.drawable.maceo), 10)

    ProjectLab01Theme {
        Column {
            UserCard(
                user,
                onClick = {
                    println("User clicked: ${user.name}")
                }
            )
        }
    }
}