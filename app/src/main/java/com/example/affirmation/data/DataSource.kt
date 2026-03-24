package com.example.affirmation.data

import android.content.Context
import com.example.affirmation.R
import com.example.affirmation.model.Country

class Datasource(private val context: Context) {

    fun loadCountries(): List<Country> {
        return listOf(
            // Canada
            Country(
                name = context.getString(R.string.country_canada_name),
                capital = context.getString(R.string.country_canada_capital),
                code = context.getString(R.string.country_canada_code),
                imageRes = R.drawable.image1
            ),
            // Brésil
            Country(
                name = context.getString(R.string.country_bresil_name),
                capital = context.getString(R.string.country_bresil_capital),
                code = context.getString(R.string.country_bresil_code),
                imageRes = R.drawable.image2
            ),
            // Chine
            Country(
                name = context.getString(R.string.country_chine_name),
                capital = context.getString(R.string.country_chine_capital),
                code = context.getString(R.string.country_chine_code),
                imageRes = R.drawable.image3
            ),
            // Égypte
            Country(
                name = context.getString(R.string.country_egypte_name),
                capital = context.getString(R.string.country_egypte_capital),
                code = context.getString(R.string.country_egypte_code),
                imageRes = R.drawable.image4
            ),
            // Grèce
            Country(
                name = context.getString(R.string.country_grece_name),
                capital = context.getString(R.string.country_grece_capital),
                code = context.getString(R.string.country_grece_code),
                imageRes = R.drawable.image5
            ),
            // Italie
            Country(
                name = context.getString(R.string.country_italie_name),
                capital = context.getString(R.string.country_italie_capital),
                code = context.getString(R.string.country_italie_code),
                imageRes = R.drawable.image6
            ),
            // Japon
            Country(
                name = context.getString(R.string.country_japon_name),
                capital = context.getString(R.string.country_japon_capital),
                code = context.getString(R.string.country_japon_code),
                imageRes = R.drawable.image7
            ),
            // Ukraine
            Country(
                name = context.getString(R.string.country_ukraine_name),
                capital = context.getString(R.string.country_ukraine_capital),
                code = context.getString(R.string.country_ukraine_code),
                imageRes = R.drawable.image8
            ),
            // Madagascar
            Country(
                name = context.getString(R.string.country_madagascar_name),
                capital = context.getString(R.string.country_madagascar_capital),
                code = context.getString(R.string.country_madagascar_code),
                imageRes = R.drawable.image9
            ),
            // Argentine
            Country(
                name = context.getString(R.string.country_argentine_name),
                capital = context.getString(R.string.country_argentine_capital),
                code = context.getString(R.string.country_argentine_code),
                imageRes = R.drawable.image10
            )
        )
    }
}