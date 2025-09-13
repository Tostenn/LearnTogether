package com.example.learntogether

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.learntogether.ui.theme.LearnTogetherTheme
import com.example.learntogether.R
import androidx.compose.material3.Text
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.sp


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            LearnTogetherTheme {
                MainScreen()
            }
        }
    }
}

@Composable
fun MainScreen() {
    Column(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(id = R.drawable.bg_compose_background),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
        )
        Text(
            text = "Jetpack Compose tutorial",
            fontSize = 30.sp,
            modifier = Modifier
                .padding(top = 16.dp, start = 16.dp)
        )
        Column(
            modifier = Modifier
                .padding(16.dp)
        ) {
            Text(
                text = stringResource(R.string.jetpack_compose_is_a_modern_toolkit_for_building_native_android_ui) +
                        "Compose simplifies and accelerates UI development on Android with less code, " +
                        stringResource(R.string.powerful_tools_and_intuitive_kotlin_apis),
                fontSize = 16.sp
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "In this tutorial, you build a simple UI component with declarative functions. " +
                        stringResource(R.string.you_call_compose_functions_to_say_what_elements_you_want_and_the_compose_compiler_does_the_rest) +
                        "Compose is built around Composable functions. These functions let you define your app's UI programmatically " +
                        "because they let you describe how it should look and provide data dependencies, rather than focus on the process " +
                        "of the UI's construction, such as initializing an element and then attaching it to a parent. " +
                        "To create a Composable function, you add the @Composable annotation to the function name.",
                fontSize = 16.sp,
                modifier = Modifier.padding(top = 8.dp)
            )
        }
    }
}







@Preview(showBackground = true)
@Composable
fun MainScreenPreview() {
    LearnTogetherTheme {
        MainScreen()
    }
}