package com.example.a30days.data.local

import com.example.a30days.R
import com.example.a30days.data.Entry

object LocalParksDataProvider {

    private val allCityParks = listOf(
        Entry(
            id = 1L,
            title = R.string.park_1_title,
            city = R.string.park_1_city,
            description = R.string.park_1_description,
            imagePath = R.drawable._1_nationaal_park_de_biesbosch
        ),
        Entry(
            id = 2L,
            title = R.string.park_2_title,
            city = R.string.park_2_city,
            description = R.string.park_2_description,
            imagePath = R.drawable._2_nationaal_park_de_loonse_en_drunense_duinen
        ),
        Entry(
            id = 3L,
            title = R.string.park_3_title,
            city = R.string.park_3_city,
            description = R.string.park_3_description,
            imagePath = R.drawable._3_nationaal_park_de_groote_peel
        ),
        Entry(
            id = 4L,
            title = R.string.park_4_title,
            city = R.string.park_4_city,
            description = R.string.park_4_description,
            imagePath = R.drawable._4_landschapspark_de_maashorst
        ),
        Entry(
            id = 5L,
            title = R.string.park_5_title,
            city = R.string.park_5_city,
            description = R.string.park_5_description,
            imagePath = R.drawable._5_landgoed_huis_ten_bosch
        ),
        Entry(
            id = 6L,
            title = R.string.park_6_title,
            city = R.string.park_6_city,
            description = R.string.park_6_description,
            imagePath = R.drawable._6_stadspark_valkenberg
        ),
        Entry(
            id = 7L,
            title = R.string.park_7_title,
            city = R.string.park_7_city,
            description = R.string.park_7_description,
            imagePath = R.drawable._7_genneper_parken
        ),
        Entry(
            id = 8L,
            title = R.string.park_8_title,
            city = R.string.park_8_city,
            description = R.string.park_8_description,
            imagePath = R.drawable._8_het_groene_woud
        ),
        Entry(
            id = 9L,
            title = R.string.park_9_title,
            city = R.string.park_9_city,
            description = R.string.park_9_description,
            imagePath = R.drawable._9_wilhelminapark
        ),
        Entry(
            id = 10L,
            title = R.string.park_10_title,
            city = R.string.park_10_city,
            description = R.string.park_10_description,
            imagePath = R.drawable._0_park_meerland
        ),
    )

    fun getParksData(): List<Entry> = allCityParks
}