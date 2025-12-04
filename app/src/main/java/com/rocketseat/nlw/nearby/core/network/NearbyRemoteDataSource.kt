package com.rocketseat.nlw.nearby.core.network

import com.rocketseat.nlw.nearby.data.model.Category
import com.rocketseat.nlw.nearby.data.model.Coupon
import com.rocketseat.nlw.nearby.data.model.Market
import com.rocketseat.nlw.nearby.data.model.MarketDetails
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.patch


object NearbyRemoteDataSource {

    private const val LOCAL_HOST_EMULATOR_BASE_URL = "http://10.0.2.2:3333"
    // private const val LOCAL_HOST_PHYSICAL_BASE_URL = "SEU IP FISICO AQUI"
    // PARA TESTE NO SMARTPHONE FISICO TBM NECECESSARIO MUDAR LINHA ABAIXO
    // MUDAR LOCAL_HOST_EMULATOR_BASE_URL PARA LOCAL_HOST_PHYSICAL_BASE_URL


    private const val BASE_URL = LOCAL_HOST_EMULATOR_BASE_URL

    //    END POINTS
    // - 1 rota de busca de categorias
    // - 2 rota de busca de locais (com base em uma ctegoria)
    // - 3 busca de detalhes de um local (com base em um local especifico)
    // - 4 gerar cupom a partir da leitura do grcode

    suspend fun getCategories(): Result<List<Category>> = try {
        val categories =
            KtorHttpClient.httpClientAndroid.get("$BASE_URL/categories").body<List<Category>>()

        Result.success(categories)
    } catch (e: Exception) {
        Result.failure(e)
    }

    suspend fun getMarketsByCategory(categoryId: String): Result<List<Market>> = try {
        val markets = KtorHttpClient.httpClientAndroid.get("$BASE_URL/markets/category/$categoryId").body<List<Market>>()

        Result.success(markets)

    } catch (e: Exception) {
        Result.failure(e)
    }

    suspend fun getMarketsDetais(marketId: String):Result<MarketDetails> = try {
        val markets = KtorHttpClient.httpClientAndroid.get("$BASE_URL/markets/$marketId")
            .body<MarketDetails>()

        Result.success(markets)
    } catch (e: Exception) {
        Result.failure(e)
    }

    suspend fun patchCoupon(marketId: String): Result<Coupon> = try {
        val coupon = KtorHttpClient.httpClientAndroid.patch("$BASE_URL/coupons/$marketId").body<Coupon>()

        Result.success(coupon)
    } catch (e: Exception) {
        Result.failure(e)
    }


}