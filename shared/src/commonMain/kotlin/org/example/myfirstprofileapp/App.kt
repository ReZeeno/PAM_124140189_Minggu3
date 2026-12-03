package org.example.myfirstprofileapp

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import myfirstprofileapp.shared.generated.resources.Res
import myfirstprofileapp.shared.generated.resources.foto_profil
import myfirstprofileapp.shared.generated.resources.ic_location
import myfirstprofileapp.shared.generated.resources.ic_phone
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource

val GreenColor = Color(0xFF25D366)

@Composable
fun App() {
    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .safeDrawingPadding()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                ProfileCard(
                    name = "Radhityaa",
                    phone = "08xxxxxxxxxx",
                    location = "Bandar Lampung, Indonesia"
                )
            }
        }
    }
}

@Composable
fun ProfileCard(
    name: String,
    phone: String,
    location: String
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            ProfileHeader(name = name)

            Spacer(modifier = Modifier.height(24.dp))

            InfoItem(
                icon = Res.drawable.ic_phone,
                value = phone,
                description = "Nomor telepon"
            )
            Spacer(modifier = Modifier.height(12.dp))
            InfoItem(
                icon = Res.drawable.ic_location,
                value = location,
                description = "Lokasi"
            )
        }
    }
}

@Composable
fun ProfileHeader(name: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(Res.drawable.foto_profil),
            contentDescription = "Foto profil",
            modifier = Modifier
                .size(100.dp)
                .clip(CircleShape),
            contentScale = ContentScale.Crop
        )

        Spacer(modifier = Modifier.width(16.dp))

        Column {
            Text(
                text = name,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Bandar Lampung, Indonesia",
                fontSize = 14.sp,
                color = Color(0xFF49454F)
            )
        }
    }
}

@Composable
fun InfoItem(
    icon: DrawableResource,
    value: String,
    description: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painter = painterResource(icon),
            contentDescription = description,
            tint = GreenColor
        )
        Spacer(modifier = Modifier.width(16.dp))
        Text(text = value, fontSize = 16.sp)
    }
}
