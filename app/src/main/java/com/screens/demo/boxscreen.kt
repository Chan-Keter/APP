package com.screens.demo

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.Box
import androidx.compose.ui.res.painterResource
import com.darrius.chan.R
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

@Composable
fun BoxScreen(){
    Box(modifier=Modifier
        .fillMaxSize()
        .background(Color.Black)
        ){
Image(
    painter= painterResource(id=R.drawable.b),
    contentDescription="background",
    modifier = Modifier.fillMaxSize(),
    contentScale = ContentScale.Crop
)
        Text(
            text = "SASHA",
            color = Color.White,
            fontSize =32.sp,
            fontWeight = FontWeight.ExtraBold,
            fontFamily = FontFamily.Serif,
            modifier = Modifier.align(Alignment.TopCenter)
            )
    }
}
@Preview(showBackground = true)
@Composable
fun boxscreenpreview(){
    BoxScreen()
}