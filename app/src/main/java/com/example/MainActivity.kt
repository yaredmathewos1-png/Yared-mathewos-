package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.theme.GoldPrimary
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      MyApplicationTheme {
        ShadowRebellionApp()
      }
    }
  }
}

@Composable
fun ShadowRebellionApp() {
  val navController = rememberNavController()
  val snackbarHostState = remember { SnackbarHostState() }
  val coroutineScope = rememberCoroutineScope()

  Scaffold(
    modifier = Modifier.fillMaxSize(),
    snackbarHost = { SnackbarHost(snackbarHostState) }
  ) { innerPadding ->
    NavHost(
      navController = navController,
      startDestination = "main_menu",
      modifier = Modifier.padding(innerPadding)
    ) {
      composable("main_menu") {
        GameMainMenu(
          onNavigateToMissions = { navController.navigate("missions") },
          onNavigateToArmory = { navController.navigate("armory") },
          onNavigateToSettings = { navController.navigate("settings") }
        )
      }
      composable("missions") {
        MissionsScreen(
          onBack = { navController.popBackStack() },
          onStartMission = {
            coroutineScope.launch {
              snackbarHostState.showSnackbar("Mission started: Entering 3D Engine...")
            }
          }
        )
      }
      composable("armory") {
        ArmoryScreen(
          onBack = { navController.popBackStack() },
          onPurchase = { item ->
            coroutineScope.launch {
              snackbarHostState.showSnackbar("Purchased $item!")
            }
          }
        )
      }
      composable("settings") {
        SettingsScreen(
          onBack = { navController.popBackStack() },
          onSave = {
            coroutineScope.launch {
              snackbarHostState.showSnackbar("Settings saved.")
            }
          }
        )
      }
    }
  }
}

@Composable
fun GameMainMenu(
  onNavigateToMissions: () -> Unit,
  onNavigateToArmory: () -> Unit,
  onNavigateToSettings: () -> Unit
) {
  Box(modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
    Image(
      painter = painterResource(id = R.drawable.img_shadow_rebellion_banner_1784999767101),
      contentDescription = "Background",
      contentScale = ContentScale.Crop,
      modifier = Modifier
        .fillMaxWidth()
        .fillMaxHeight(0.6f)
        .align(Alignment.TopCenter)
    )

    Box(
      modifier = Modifier
        .fillMaxSize()
        .background(
          Brush.verticalGradient(
            colors = listOf(
              Color.Transparent,
              MaterialTheme.colorScheme.background.copy(alpha = 0.6f),
              MaterialTheme.colorScheme.background
            ),
            startY = 0f,
            endY = 1000f
          )
        )
    )

    Column(
      modifier = Modifier
        .fillMaxSize()
        .padding(24.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.SpaceBetween
    ) {
      PlayerTopBar()

      Spacer(modifier = Modifier.weight(1f))

      Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
          text = "SHADOW",
          color = MaterialTheme.colorScheme.onBackground,
          fontSize = 48.sp,
          fontWeight = FontWeight.Black,
          letterSpacing = 8.sp
        )
        Text(
          text = "REBELLION",
          color = GoldPrimary,
          fontSize = 48.sp,
          fontWeight = FontWeight.Black,
          letterSpacing = 12.sp
        )
      }

      Spacer(modifier = Modifier.height(48.dp))

      Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
      ) {
        MenuButton(text = "START MISSIONS", icon = Icons.Default.PlayArrow, isPrimary = true, onClick = onNavigateToMissions)
        MenuButton(text = "ARMORY & SHOP", icon = Icons.Default.ShoppingCart, onClick = onNavigateToArmory)
        MenuButton(text = "SETTINGS", icon = Icons.Default.Settings, onClick = onNavigateToSettings)
      }
      
      Spacer(modifier = Modifier.height(32.dp))
    }
  }
}

@Composable
fun PlayerTopBar() {
  Row(
    modifier = Modifier.fillMaxWidth(),
    horizontalArrangement = Arrangement.SpaceBetween,
    verticalAlignment = Alignment.CenterVertically
  ) {
    Row(verticalAlignment = Alignment.CenterVertically) {
      Image(
        painter = painterResource(id = R.drawable.img_yared_mathewos_new_1785000034317),
        contentDescription = "Yared Mathewos Profile",
        contentScale = ContentScale.Crop,
        modifier = Modifier
          .size(56.dp)
          .clip(CircleShape)
          .border(2.dp, GoldPrimary, CircleShape)
      )
      Spacer(modifier = Modifier.width(12.dp))
      Column {
        Text(
          text = "Yared Mathewos",
          color = MaterialTheme.colorScheme.onBackground,
          fontWeight = FontWeight.Bold,
          fontSize = 18.sp
        )
        Text(
          text = "Level 42 | Shadow Rank",
          color = GoldPrimary,
          fontSize = 12.sp,
          fontWeight = FontWeight.Medium
        )
      }
    }
    
    Surface(
      color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.8f),
      shape = RoundedCornerShape(16.dp),
      border = border(1.dp, GoldPrimary.copy(alpha = 0.3f), RoundedCornerShape(16.dp))
    ) {
      Text(
        text = "12,450 \u20BD",
        color = GoldPrimary,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
      )
    }
  }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MissionsScreen(onBack: () -> Unit, onStartMission: () -> Unit) {
  Scaffold(
    topBar = {
      TopAppBar(
        title = { Text("Missions", color = GoldPrimary) },
        navigationIcon = {
          IconButton(onClick = onBack) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = GoldPrimary)
          }
        },
        colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.surface)
      )
    }
  ) { padding ->
    LazyColumn(
      modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp),
      verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
      items(5) { index ->
        MissionCard(missionId = index + 1, onStart = onStartMission)
      }
    }
  }
}

@Composable
fun MissionCard(missionId: Int, onStart: () -> Unit) {
  Card(
    modifier = Modifier.fillMaxWidth().clickable(onClick = onStart),
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
    border = border(1.dp, GoldPrimary.copy(alpha = 0.2f), RoundedCornerShape(12.dp))
  ) {
    Row(
      modifier = Modifier.padding(16.dp).fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically
    ) {
      Column {
        Text("Mission 0$missionId", color = GoldPrimary, fontWeight = FontWeight.Bold)
        Text("Infiltrate the sector", color = MaterialTheme.colorScheme.onSurfaceVariant)
      }
      Icon(Icons.Default.PlayArrow, contentDescription = "Start", tint = GoldPrimary)
    }
  }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ArmoryScreen(onBack: () -> Unit, onPurchase: (String) -> Unit) {
  Scaffold(
    topBar = {
      TopAppBar(
        title = { Text("Armory", color = GoldPrimary) },
        navigationIcon = {
          IconButton(onClick = onBack) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = GoldPrimary)
          }
        },
        colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.surface)
      )
    }
  ) { padding ->
    LazyColumn(
      modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp),
      verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
      item { ArmoryItem("Assault Rifle X-9", 1500, onPurchase) }
      item { ArmoryItem("Tactical Armor", 2200, onPurchase) }
      item { ArmoryItem("Smoke Grenades (x5)", 300, onPurchase) }
    }
  }
}

@Composable
fun ArmoryItem(name: String, price: Int, onPurchase: (String) -> Unit) {
  Card(
    modifier = Modifier.fillMaxWidth(),
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
    border = border(1.dp, GoldPrimary.copy(alpha = 0.2f), RoundedCornerShape(12.dp))
  ) {
    Row(
      modifier = Modifier.padding(16.dp).fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically
    ) {
      Column {
        Text(name, color = MaterialTheme.colorScheme.onSurface, fontWeight = FontWeight.Bold)
        Text("$price \u20BD", color = GoldPrimary)
      }
      Button(
        onClick = { onPurchase(name) },
        colors = ButtonDefaults.buttonColors(containerColor = GoldPrimary)
      ) {
        Text("BUY", color = MaterialTheme.colorScheme.background, fontWeight = FontWeight.Bold)
      }
    }
  }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(onBack: () -> Unit, onSave: () -> Unit) {
  var graphicsHigh by remember { mutableStateOf(true) }
  var soundEnabled by remember { mutableStateOf(true) }

  Scaffold(
    topBar = {
      TopAppBar(
        title = { Text("Settings", color = GoldPrimary) },
        navigationIcon = {
          IconButton(onClick = onBack) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = GoldPrimary)
          }
        },
        colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.surface)
      )
    }
  ) { padding ->
    Column(
      modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp),
      verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
      Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
        Text("High Quality Graphics", color = MaterialTheme.colorScheme.onSurface, fontSize = 18.sp)
        Switch(
          checked = graphicsHigh,
          onCheckedChange = { graphicsHigh = it },
          colors = SwitchDefaults.colors(checkedThumbColor = GoldPrimary, checkedTrackColor = GoldPrimary.copy(alpha = 0.5f))
        )
      }
      Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
        Text("Sound Effects", color = MaterialTheme.colorScheme.onSurface, fontSize = 18.sp)
        Switch(
          checked = soundEnabled,
          onCheckedChange = { soundEnabled = it },
          colors = SwitchDefaults.colors(checkedThumbColor = GoldPrimary, checkedTrackColor = GoldPrimary.copy(alpha = 0.5f))
        )
      }
      Spacer(modifier = Modifier.weight(1f))
      Button(
        onClick = onSave,
        modifier = Modifier.fillMaxWidth().height(56.dp),
        colors = ButtonDefaults.buttonColors(containerColor = GoldPrimary),
        shape = RoundedCornerShape(8.dp)
      ) {
        Text("SAVE SETTINGS", color = MaterialTheme.colorScheme.background, fontSize = 16.sp, fontWeight = FontWeight.Bold)
      }
    }
  }
}

@Composable
fun MenuButton(text: String, icon: ImageVector, isPrimary: Boolean = false, onClick: () -> Unit) {
  Button(
    onClick = onClick,
    modifier = Modifier
      .fillMaxWidth()
      .height(56.dp),
    colors = ButtonDefaults.buttonColors(
      containerColor = if (isPrimary) GoldPrimary else MaterialTheme.colorScheme.surfaceVariant,
      contentColor = if (isPrimary) MaterialTheme.colorScheme.background else MaterialTheme.colorScheme.onSurface
    ),
    shape = RoundedCornerShape(8.dp),
    border = if (!isPrimary) border(1.dp, GoldPrimary.copy(alpha = 0.5f), RoundedCornerShape(8.dp)) else null
  ) {
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.Start,
      verticalAlignment = Alignment.CenterVertically
    ) {
      Icon(imageVector = icon, contentDescription = null, modifier = Modifier.padding(start = 16.dp))
      Spacer(modifier = Modifier.width(16.dp))
      Text(
        text = text,
        fontSize = 16.sp,
        fontWeight = FontWeight.Bold,
        letterSpacing = 2.sp
      )
    }
  }
}

fun border(width: androidx.compose.ui.unit.Dp, color: Color, shape: androidx.compose.ui.graphics.Shape): androidx.compose.foundation.BorderStroke {
    return androidx.compose.foundation.BorderStroke(width, color)
}

@Preview(showBackground = true)
@Composable
fun ShadowRebellionAppPreview() {
  MyApplicationTheme { ShadowRebellionApp() }
}

