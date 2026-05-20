package com.example.friendsapp

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

class DetailActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Read the index sent from MainActivity
        val friendIndex = intent.getIntExtra("FRIEND_INDEX", 0)
        val friend = FriendsData.list[friendIndex]

        setContent {
            MaterialTheme {
                Scaffold { innerPadding ->
                    Column(
                        modifier = Modifier.fillMaxSize().padding(innerPadding).padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Image(
                            painter = painterResource(id = friend.photoRes),
                            contentDescription = null,
                            modifier = Modifier.size(200.dp).padding(bottom = 16.dp),
                            contentScale = ContentScale.Crop
                        )

                        Text(text = friend.name, style = MaterialTheme.typography.headlineMedium)
                        Text(text = friend.bio, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.padding(vertical = 16.dp))

                        // EXTERNAL INTERACTION: Implicit Intent to open link in Web Browser
                        Button(
                            onClick = {
                                val browserIntent = Intent(Intent.ACTION_VIEW, Uri.parse(friend.hobbyUrl))
                                startActivity(browserIntent)
                            },
                            modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)
                        ) {
                            Text("Visit Favorite Hobby Website")
                        }

                        // GO BACK BUTTON: Closes this screen to return to MainActivity grid
                        OutlinedButton(
                            onClick = { finish() },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Back to Gallery")
                        }
                    }
                }
            }
        }
    }
}