package com.example.a30days

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a30days.ui.theme._30daysTheme

data class Tip(
    val day: Int,
    val title: String,
    val description: String,
    val imageRes: Int
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            _30daysTheme  {
                TipsScreen()
            }
        }
    }
}

@Composable
fun TipsScreen() {
    val tips = listOf(
        Tip(1, "Start Your Journey", "Set your goals and commit to this 30-day challenge!", R.drawable.day1),
        Tip(2, "Stay Hydrated", "Drink at least 2 liters of water today.", R.drawable.day2),
        Tip(3, "Morning Stretch", "Begin your day with a 5-minute stretch.", R.drawable.day3),
        Tip(4, "Eat Healthy", "Add fruits and vegetables to your meals.", R.drawable.day4),
        Tip(5, "Take a Walk", "Go for a 15-minute walk outside.", R.drawable.day5),
        Tip(6, "Sleep Well", "Try to sleep at least 7 hours tonight.", R.drawable.day6),
        Tip(7, "Digital Detox", "Avoid social media for 2 hours today.", R.drawable.day7),
        Tip(8, "Read a Book", "Spend 20 minutes reading something inspiring.", R.drawable.day8),
        Tip(9, "Practice Gratitude", "Write down 3 things you're thankful for.", R.drawable.day9),
        Tip(10, "Stretch Break", "Take a break to stretch during your work/study.", R.drawable.day10),
        Tip(11, "Plan Tomorrow", "Write your to-do list before sleeping.", R.drawable.day11),
        Tip(12, "Eat Slowly", "Take your time and enjoy your meals.", R.drawable.day12),
        Tip(13, "Try Meditation", "Spend 10 minutes meditating quietly.", R.drawable.day13),
        Tip(14, "Declutter", "Clean your workspace or room.", R.drawable.day14),
        Tip(15, "Help Someone", "Do one kind act today.", R.drawable.day15),
        Tip(16, "No Sugar Day", "Try avoiding sweets for the whole day.", R.drawable.day16),
        Tip(17, "Breathe Deeply", "Take 5 deep breaths whenever you feel stressed.", R.drawable.day17),
        Tip(18, "Write Your Thoughts", "Journal your day and emotions.", R.drawable.day18),
        Tip(19, "Listen to Music", "Play songs that make you feel good.", R.drawable.day19),
        Tip(20, "Go to Nature", "Spend time outdoors or in a park.", R.drawable.day20),
        Tip(21, "Smile More", "Smile at least 5 times today.", R.drawable.day21),
        Tip(22, "Limit Screen Time", "Put your phone away 1 hour before bed.", R.drawable.day22),
        Tip(23, "Exercise", "Do 15 minutes of exercise or yoga.", R.drawable.day23),
        Tip(24, "Cook Something New", "Try a new healthy recipe.", R.drawable.day24),
        Tip(25, "Reflect", "Think about how far you’ve come this month.", R.drawable.day25),
        Tip(26, "Forgive", "Let go of a small grudge or resentment.", R.drawable.day26),
        Tip(27, "Be Positive", "Replace one negative thought with a positive one.", R.drawable.day27),
        Tip(28, "Compliment Someone", "Say something nice to someone today.", R.drawable.day28),
        Tip(29, "Self-Care", "Take time for yourself: a bath, mask, or movie.", R.drawable.day29),
        Tip(30, "Celebrate!", "You did it! Reflect and be proud of your growth.", R.drawable.day30)
    )

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        items(tips) { tip ->
            TipCard(tip)
        }
    }
}

@Composable
fun TipCard(tip: Tip) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(5.dp)
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Image(
                painter = painterResource(id = tip.imageRes),
                contentDescription = "Day ${tip.day} Image",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
            )
            Text(
                text = "Day ${tip.day}: ${tip.title}",
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                modifier = Modifier.padding(top = 10.dp)
            )
            Text(
                text = tip.description,
                fontSize = 15.sp,
                modifier = Modifier.padding(10.dp)
            )
        }
    }
}
