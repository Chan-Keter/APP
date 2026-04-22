package com.screens.products

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import coil.compose.AsyncImage
import com.data.ProductViewModel
import com.google.android.gms.analytics.ecommerce.Product


private val Product.imageUrl: Any?
    get() {
        TODO()
    }

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductListScreen(navController: NavHostController) {

    val context = LocalContext.current
    val viewModel = ProductViewModel(navController, context)
    val products = remember { mutableStateListOf<Product>() }
    val mylist = listOf("oranges", "banana", "bags", "phones")

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Product List") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.DarkGray,
                    titleContentColor = Color.White
                )
            )
        }
    ) { paddingValues ->

        LazyColumn(
            modifier = Modifier.padding(paddingValues)
        ) {

            // Demo list (unchanged)
            items(mylist) { item ->
                Card(
                    modifier = Modifier
                        .padding(10.dp)
                        .fillMaxWidth()
                ) {
                    Text(
                        text = item,
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }

            items(products) { item ->

                Card(
                    modifier = Modifier
                        .padding(10.dp)
                        .fillMaxWidth()
                ) {

                    Column(modifier = Modifier.padding(10.dp)) {

                        AsyncImage(model = item.imageUrl, contentDescription = "product", contentScale = ContentScale.Crop, modifier = Modifier
                                .fillMaxWidth()
                                .height(150.dp))

                        Spacer(modifier = Modifier.height(10.dp))


                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ProductListPreview() {
    ProductListScreen(navController = rememberNavController())
}