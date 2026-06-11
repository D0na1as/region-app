package com.example.a30days.data.local

import com.example.a30days.R
import com.example.a30days.data.Entry

object LocalMuseumsDataProvider {

    private val allCityMuseums = listOf(
        Entry(
            id = 1L,
            title = R.string.museum_1_title,
            city = R.string.museum_1_city,
            description = R.string.museum_1_description,
            imagePath = R.drawable._1_het_noordbrabants_museum
        ),
        Entry(
            id = 2L,
            title = R.string.museum_2_title,
            city = R.string.museum_2_city,
            description = R.string.museum_2_description,
            imagePath = R.drawable._2_van_abbemuseum
        ),
        Entry(
            id = 3L,
            title = R.string.museum_3_title,
            city = R.string.museum_3_city,
            description = R.string.museum_3_description,
            imagePath = R.drawable._3_stedelijk_museum_breda
        ),
        Entry(
            id = 4L,
            title = R.string.museum_4_title,
            city = R.string.museum_4_city,
            description = R.string.museum_4_description,
            imagePath = R.drawable._4_de_pont_museum
        ),
        Entry(
            id = 5L,
            title = R.string.museum_5_title,
            city = R.string.museum_5_city,
            description = R.string.museum_5_description,
            imagePath = R.drawable._5_philips_museum
        ),
        Entry(
            id = 6L,
            title = R.string.museum_6_title,
            city = R.string.museum_6_city,
            description = R.string.museum_6_description,
            imagePath = R.drawable._6_textielmuseum
        ),
        Entry(
            id = 7L,
            title = R.string.museum_7_title,
            city = R.string.museum_7_city,
            description = R.string.museum_7_description,
            imagePath = R.drawable._7_designhuis
        ),
        Entry(
            id = 8L,
            title = R.string.museum_8_title,
            city = R.string.museum_8_city,
            description = R.string.museum_8_description,
            imagePath = R.drawable._8_vincent_van_goghhuis
        ),
        Entry(
            id = 9L,
            title = R.string.museum_9_title,
            city = R.string.museum_9_city,
            description = R.string.museum_9_description,
            imagePath = R.drawable._9_het_markiezenhof
        ),
        Entry(
            id = 10L,
            title = R.string.museum_10_title,
            city = R.string.museum_10_city,
            description = R.string.museum_10_description,
            imagePath = R.drawable._0_natuurmuseum_brabant
        ),
    )

    fun getMuseumData(): List<Entry> = allCityMuseums
}
