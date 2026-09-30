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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import myfirstprofileapp.shared.generated.resources.Res
import myfirstprofileapp.shared.generated.resources.foto_profil
import myfirstprofileapp.shared.generated.resources.ic_email
import myfirstprofileapp.shared.generated.resources.ic_location
import myfirstprofileapp.shared.generated.resources.ic_phone
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource

// warna Hijau yang dipake buat icon sama tombol
val GreenColor = Color(0xFF25d366)

// ini fungsi utama, dipanggil pas app dijalanin
// isinya manggil ProfileCard sekali, terus tombol Hubungi Saya di bawahnya
@Composable
@Preview
fun App() {
    MaterialTheme {
        // Surface dipake buat ngasih warna background satu layar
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
                    name = "Radheets",
                    bio = "Mahasiswa Teknik Informatika ITERA yang cita citanya slow living di Swiss",
                    email = "radheets@gmail.com",
                    phone = "082181107840",
                    location = "Bandar Lampung, Indonesia"
                )
            }
        }
    }
}

// ProfileCard = bungkusan Card yang isinya seluruh halaman profile
@Composable
fun ProfileCard(
    name: String,
    bio: String,
    email: String,
    phone: String,
    location: String
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(6.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 28.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            ProfileHeader(
                name = name,
                bio = bio
            )

            Spacer(modifier = Modifier.height(24.dp))

            InfoItem(icon = Res.drawable.ic_email, value = email)
            Spacer(modifier = Modifier.height(12.dp))
            InfoItem(icon = Res.drawable.ic_phone, value = phone)
            Spacer(modifier = Modifier.height(12.dp))
            InfoItem(icon = Res.drawable.ic_location, value = location)

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = { /* TODO: nanti bisa diisi aksi kayak buka email atau WA */ },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = GreenColor)
            ) {
                Text(text = "Ayo Hubungi Saya!", fontWeight = FontWeight.Bold)
            }
        }
    }
}

// ProfileHeader = foto profil di kiri + nama dan bio di kanan
@Composable
fun ProfileHeader(
    name: String,
    bio: String
) {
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

        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = name,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = bio,
                fontSize = 14.sp,
                color = Color(0xFF49454F)
            )
        }
    }
}

// InfoItem = satu baris info (icon + value)
// dipakai berulang buat nampilin Email, Phone, sama Location
@Composable
fun InfoItem(icon: DrawableResource, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painter = painterResource(icon),
            contentDescription = null,
            tint = GreenColor
        )
        Spacer(modifier = Modifier.width(16.dp))
        Text(text = value, fontSize = 16.sp)
    }
}