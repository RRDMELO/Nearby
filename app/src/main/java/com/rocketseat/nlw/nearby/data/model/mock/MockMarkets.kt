package com.rocketseat.nlw.nearby.data.model.mock


import com.rocketseat.nlw.nearby.data.model.Market
import com.rocketseat.nlw.nearby.data.model.Rule

val mockMarkets = listOf(
    Market(
        id = "6a0e8ae5-5c76-4c1b-567f2c0001de",
        categoryId = "6a0e8ae5-1d71-4c1b-567f2c0001de",
        name = "Sabor Grill",
        description = "Churrascaria com cortes nobres e buffet variado. Experiência completa para os amantes de carne.",
        coupons = 10,
//        rules = listOf(
//            Rule(id = "1", description = "Válido ate dia 25/10", marketId = "6a0e8ae5-5c76-4c1b-567f2c0001de"),
//            Rule(id = "2", description = "Dísponivel apenas para consumo local", marketId = "6a0e8ae5-5c76-4c1b-567f2c0001de")
//        ),
        latitude = -23.5541172,
        longitude = -46.6934647,
        address = "Av. Paulista, Bela Vista",
        phone = "11 98758-1212",
        cover = "https://images.unsplash.com/photo-1555992336-03a23c5c63c8?ixlib=rb-4.0.3&ixid=MnwxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8&auto=format&fit=crop&w=1170&q=80"
    ),

    Market(
        id = "7b1f9cde-2a34-4f8b-8a12-567f2c0002ab",
        categoryId = "6a0e8ae5-1d71-4c1b-567f2c0001de",
        name = "Smash & Sizzle",
        description = "Lanchonete retrô com hambúrgueres artesanais, batatas crocantes e milkshakes cremosos.",
        coupons = 5,
//        rules = emptyList(),
        latitude = -23.5612345,
        longitude = -46.6543210,
        address = "Rua Augusta, 1234 - Consolação",
        phone = "11 99876-5432",
        cover = "https://images.unsplash.com/photo-1606755962773-0c3f3f3f3f3f?auto=format&fit=crop&w=1170&q=80"
    ),
    Market(
        id = "8c2e7bfa-3d45-4c9a-9b23-567f2c0003cd",
        categoryId = "6a0e8ae5-1d71-4c1b-567f2c0001de",
        name = "Espeto de Ouro",
        description = "Rodízio completo com picanha, costela e música ao vivo. O verdadeiro sabor do Brasil.",
        coupons = 8,
//        rules = emptyList(),
        latitude = -23.5678901,
        longitude = -46.6789012,
        address = "Av. Ibirapuera, 456 - Moema",
        phone = "11 91234-5678",
        cover = "https://images.unsplash.com/photo-1600891964599-f61ba0e24092?auto=format&fit=crop&w=1170&q=80"
    )




)
