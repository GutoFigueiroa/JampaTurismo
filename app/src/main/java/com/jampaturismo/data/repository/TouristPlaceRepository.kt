package com.jampaturismo.data.repository

import com.jampaturismo.data.model.PlaceCategory
import com.jampaturismo.data.model.TouristPlace
import com.jampaturismo.data.model.WaterQualityStatus

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class TouristPlaceRepository {

    private val placesList = listOf(
        TouristPlace(
            id = "areia_vermelha",
            name = "Ilha de Areia Vermelha",
            subtitle = "Cabedelo • Parque Estadual Marinho",
            category = PlaceCategory.NATURAL_POOLS,
            description = "Banco de areia avermelhada que só emerge na maré baixa. Cercado de corais e piscinas mornas de água cristalina.",
            tideDependency = true,
            idealTideMaxHeight = 0.5,
            latitude = -7.0270,
            longitude = -34.8239,
            travelTip = "Acesse apenas com maré ≤ 0.5m. Embarque pela praia do Poço ou Camboinha.",
            imageUrl = "https://portaljampa.com.br/wp-content/uploads/2026/01/8ea83e06-93d7-4cf0-8442-391b80f9ac73-600x400.png",
            whatsappContact = "5583999990001",
            operatorName = "Associação dos Barqueiros de Camboinha / Poço",
            waterQuality = WaterQualityStatus.EXCELLENT
        ),
        TouristPlace(
            id = "piscina_seixas",
            name = "Piscinas Naturais do Seixas",
            subtitle = "Ponto mais oriental das Américas",
            category = PlaceCategory.NATURAL_POOLS,
            description = "Aquário natural com rica vida marinha localizado no extremo oriental do continente.",
            tideDependency = true,
            idealTideMaxHeight = 0.4,
            latitude = -7.1511,
            longitude = -34.7932,
            travelTip = "Catamarãs saem da praia da Penha e Seixas 1h30 antes do pico da maré baixa.",
            imageUrl = "https://dynamic-media-cdn.tripadvisor.com/media/photo-o/0b/46/39/b4/maravilhosa-vista-das.jpg",
            whatsappContact = "5583999990002",
            operatorName = "Catamarãs Náuticos do Seixas",
            waterQuality = WaterQualityStatus.EXCELLENT
        ),
        TouristPlace(
            id = "picaozinho",
            name = "Picãozinho",
            subtitle = "Tambaú • Formações de Corais",
            category = PlaceCategory.NATURAL_POOLS,
            description = "Passeio clássico em frente à praia de Tambaú, com corais preservados ideais para mergulho livre com snorkel.",
            tideDependency = true,
            idealTideMaxHeight = 0.5,
            latitude = -7.1130,
            longitude = -34.8080,
            travelTip = "Leve snorkel e sapatilha aquática para proteger os pés nos corais.",
            imageUrl = "https://cdn.execut.com.br/experience/7fdb5a8e16c914eb8d080b390e4b0b5c/c/piscinas-naturais-do-picaozinho-photo.jpg",
            whatsappContact = "5583999990003",
            operatorName = "Catamarãs de Tambaú",
            waterQuality = WaterQualityStatus.SAFE
        ),
        TouristPlace(
            id = "jacare",
            name = "Pôr do Sol do Jacaré",
            subtitle = "Cabedelo • Rio Paraíba",
            category = PlaceCategory.SUNSET,
            description = "O famoso espetáculo do saxofonista Jurandy do Sax tocando o Bolero de Ravel ao entardecer.",
            tideDependency = false,
            idealTideMaxHeight = null,
            latitude = -7.0392,
            longitude = -34.8569,
            travelTip = "Chegue antes das 16h30 para pegar um bom lugar no píer ou nos catamarãs.",
            imageUrl = "https://imgmd.net/images/v1/guia/2662987/por-do-sol-na-praia-do-jacare.jpg",
            whatsappContact = "5583999990004",
            operatorName = "Catamarã Oficial do Jacaré",
            waterQuality = WaterQualityStatus.SAFE
        ),
        TouristPlace(
            id = "coqueirinho",
            name = "Praia de Coqueirinho",
            subtitle = "Conde • Litoral Sul",
            category = PlaceCategory.BEACH,
            description = "Praia cercada por coqueirais, cânions avermelhados e mar calmo com enseada.",
            tideDependency = false,
            idealTideMaxHeight = null,
            latitude = -7.3195,
            longitude = -34.7972,
            travelTip = "Passeios de buggy levam aos mirantes do Dedo de Deus e das Tartarugas.",
            imageUrl = "https://imgmd.net/images/v1/guia/2663360/praia-de-coqueirinho.jpg",
            whatsappContact = "5583999990005",
            operatorName = "Associação dos Bugueiros da Costa do Conde",
            waterQuality = WaterQualityStatus.EXCELLENT
        ),
        TouristPlace(
            id = "centro_historico",
            name = "Centro Histórico & São Francisco",
            subtitle = "Varadouro • Conjunto Barroco",
            category = PlaceCategory.CULTURE,
            description = "Uma das cidades mais antigas do Brasil. Igreja de São Francisco com rica talha dourada e azulejaria portuguesa.",
            tideDependency = false,
            idealTideMaxHeight = null,
            latitude = -7.1158,
            longitude = -34.8856,
            travelTip = "Ideal para o período da manhã ou dias nublados. Visite também a Casa da Pólvora.",
            imageUrl = "https://cdn.jornaldaparaiba.com.br/wp-content/uploads/2023/10/centro-cultural-sao-francisco.jpg",
            whatsappContact = null,
            operatorName = null,
            waterQuality = WaterQualityStatus.SAFE
        )
    )


    private val _places = MutableStateFlow(placesList)
    val places: Flow<List<TouristPlace>> = _places.asStateFlow()

    fun getPlaceById(id: String): TouristPlace? {
        return _places.value.find { it.id == id }
    }

    fun getPlacesByCategory(category: PlaceCategory): List<TouristPlace> {
        return _places.value.filter { it.category == category }
    }

    fun getTideDependentPlaces(): List<TouristPlace> {
        return _places.value.filter { it.tideDependency }
    }
}

