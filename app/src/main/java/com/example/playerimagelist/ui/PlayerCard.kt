package com.example.playerimagelist.ui

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.playerimagelist.R
import com.example.playerimagelist.model.Player


val playerImageMap = mapOf(
    115     to "https://media.gettyimages.com/id/1713118183/photo/thiruvananthapuram-india-rohit-sharma-of-india-poses-for-a-portrait-ahead-of-the-icc-mens.jpg?s=612x612&w=0&k=20&c=6zmEBA7CeDB4BdPTgI4I6vwQaGFiPRFJrY7pW-64RNI=",  // Rohit Sharma
    119     to "https://media.gettyimages.com/id/2192087559/photo/sydney-australia-virat-kohli-of-india-warms-up-before-an-india-nets-session-at-sydney-cricket.jpg?s=612x612&w=0&k=20&c=1AuyrGdq1q7DFKMIeDiYYrWUIMnNUYWNqy4N4eAFKo8=",    // Virat Kohli
    90739   to "https://media.gettyimages.com/id/2200289964/photo/india-portraits-icc-champions-trophy-2025.jpg?s=2048x2048&w=gi&k=20&c=jsWzFZlsmjVYFq6O18Qiq1lLhXp9MHBWaXnJTBh7gDk=",  // Shubman Gill
    620     to "https://media.gettyimages.com/id/2210895587/photo/2025-ipl-royal-challengers-bengaluru-v-punjab-kings.jpg?s=1024x1024&w=gi&k=20&c=s48p7SqQip33AOhk6Lfh7gp1-nvKaXTu-021O4q6h6Y=",  // Shreyas Iyer
    661     to "https://ipltable.in/wp-content/uploads/2024/02/image-70.jpeg",  // KL Rahul
    598     to "https://media.gettyimages.com/id/2159896807/photo/bridgetown-barbados-suryakumar-yadav-of-india-poses-with-the-icc-mens-t20-cricket-world-cup.jpg?s=612x612&w=0&k=20&c=q13KC4EuKCZ9sjz20gjGZL5RmPo85N6Qu7TDXZA364s=",  // Suryakumar Yadav
    727     to "https://media.gettyimages.com/id/1713131728/photo/thiruvananthapuram-india-hardik-pandya-of-india-poses-for-a-portrait-ahead-of-the-icc-mens.jpg?s=612x612&w=0&k=20&c=QHCHjzJ47SYaJmymOkJ6-fgeiNRWHfeSy-ZrKq4BhYs=",  // Hardik Pandya
    125     to "https://media.gettyimages.com/id/2227252627/photo/manchester-england-india-batsman-ravindra-jadeja-celebrates-his-century-during-day-five-of.jpg?s=612x612&w=0&k=20&c=s8x5jfiKGrgkqJHN2fXjOFK5Hr-uKAAeqv8Gn5nyDgk=",  // Ravindra Jadeja
    607     to "https://media.gettyimages.com/id/2224801289/photo/london-england-jasprit-bumrah-of-india-during-day-three-of-the-3rd-rothesay-test-match.jpg?s=612x612&w=0&k=20&c=zsSLum_5qy0ts9d2kCqJu9gpPZuMwLJYpQSSRf46IZU=",  // Jasprit Bumrah
    131     to "https://media.gettyimages.com/id/2228518163/photo/england-v-india-5th-rothesay-test-match-day-five.jpg?s=1024x1024&w=gi&k=20&c=YjUOGvfcaceWAwJV0RTForgYWLTpmTEoaKJHJQt5a6o=",  // Mohammed Siraj
    90381   to "https://media.gettyimages.com/id/1802328272/photo/ahmedabad-india-mohammed-shami-of-india-reacts-during-the-icc-mens-cricket-world-cup-india.jpg?s=612x612&w=0&k=20&c=OVVsC_LG0eOt2FD_mEBucwpx6_BQZExBbqNJVmsWy44=",  // Mohammed Shami
    775     to "https://media.gettyimages.com/id/1713187439/photo/india-portraits-icc-mens-cricket-world-cup-india-2023.jpg?s=1024x1024&w=gi&k=20&c=tP3SBvci2s-5jAcdX-Gv7Mlfp85NkcKyOa4VVgC62SA=",  // Kuldeep Yadav
    810     to "https://media.gettyimages.com/id/1713141231/photo/india-portraits-icc-mens-cricket-world-cup-india-2023.jpg?s=1024x1024&w=gi&k=20&c=tfEPQHFVu058Bh9e-aTSa-uRnwjkDEuNghuuleKjD2Q=",  // Shardul Thakur
    129     to "https://media.gettyimages.com/id/2189946523/photo/topshot-this-picture-taken-on-december-1-2024-shows-indias-spin-bowler-ravichandran-ashwin.jpg?s=612x612&w=0&k=20&c=bFeCMK_ie19Q6ju09vnSeWVp3bZCyJm78C_QLdZStCg=" //Ravichandran Ashwin
)
@Composable
fun PlayerCard(player: Player, age: Int) {
    var expanded by remember { mutableStateOf(false) }
    val imageUrl = playerImageMap[player.pid]
    Card(
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        modifier = Modifier
            .padding(16.dp)
            .fillMaxWidth()
            .clickable { expanded = !expanded }
            .animateContentSize(
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioMediumBouncy,
                    stiffness = Spring.StiffnessLow
                )
            )
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                AsyncImage(
                    model = ImageRequest.Builder(LocalContext.current)
                        .data(imageUrl)
                        .crossfade(true)
                        .placeholder(R.drawable.ic_person_placeholder)
                        .error(R.drawable.ic_person_placeholder)
                        .build(),
                    contentDescription = "${player.title}'s photo",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(80.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.onSurface)
                )
                Spacer(modifier = Modifier.width(20.dp))
                Text(
                    text = player.title,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )
            }
            if (expanded) {
                Spacer(modifier = Modifier.height(16.dp))
                Divider()
                Spacer(modifier = Modifier.height(16.dp))
                PlayerDetailRow(label = "Age", value = "$age years")
                PlayerDetailRow(label = "Nationality", value = player.nationality)
                player.battingStyle?.let { PlayerDetailRow(label = "Batting Style", value = it) }
                player.bowlingStyle?.let { PlayerDetailRow(label = "Bowling Style", value = it) }
                player.playingRole?.let {
                    val role = it.replaceFirstChar { char -> char.uppercase() }
                    PlayerDetailRow(label = "Playing Role", value = role)
                }
            }
        }
    }
}

@Composable
fun PlayerDetailRow(label: String, value: String) {
    Row(
        modifier = Modifier.padding(vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "$label: ",
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp,
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text = value,
            fontSize = 16.sp,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}