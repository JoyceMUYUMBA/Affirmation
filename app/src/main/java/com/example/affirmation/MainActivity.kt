package com.example.affirmation

import android.R.attr.layoutDirection
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.affirmation.data.Datasource
import com.example.affirmation.model.Country
import com.example.affirmation.ui.theme.AffirmationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AffirmationTheme {
                // On passe le contexte pour récupérer les strings
                val countries = Datasource(this).loadCountries()
                CountryApp(countries)
            }
        }
    }
}

// Composable principal
@Composable
fun CountryApp(countries: List<Country>) {
    Surface(
        modifier = Modifier
            .fillMaxSize()
    ) {
        CountryList(countries)
    }
}

@Composable
fun CountryList(countries: List<Country>) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(vertical = 8.dp)
    ) {
        items(countries) { country ->
            CountryItem(country)
        }
    }
}

@Composable
fun CountryItem(country: Country, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(id = country.imageRes),
            contentDescription = "Drapeau de ${country.name}",
            modifier = Modifier
                .size(200.dp)
                .padding(end = 20.dp)
        )
        Column {
            Text(text = "Pays: ${country.name}", style = MaterialTheme.typography.bodyLarge)
            Text(text = "Capitale: ${country.capital}", style = MaterialTheme.typography.bodyMedium)
            Text(text = "Code: ${country.code}", style = MaterialTheme.typography.bodyMedium)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewCountryList() {
    val mockCountries = listOf(
        Country("Canada", "Ottawa", "CA", R.drawable.image1),
        Country("Brésil", "Brasília", "BR", R.drawable.image2),
        Country("Chine", "Pékin", "CN", R.drawable.image3)
    )
    AffirmationTheme {
        CountryApp(countries = mockCountries)
    }
}