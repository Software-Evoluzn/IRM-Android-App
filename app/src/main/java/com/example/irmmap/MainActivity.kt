package com.example.irmmap

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
//import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.irmmap.ui.theme.IRMMapTheme

class MainActivity : ComponentActivity() {

    private val locationPermissionRequest =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
            if (!granted) {
                Toast.makeText(this, "Location permission required", Toast.LENGTH_SHORT).show()
            }
        }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // ask for location when activity starts
        locationPermissionRequest.launch(android.Manifest.permission.ACCESS_FINE_LOCATION)
//        enableEdgeToEdge()
        setContent {
            IRMMapTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                  WebViewScreenFirst()
                }
            }
        }
    }
}

