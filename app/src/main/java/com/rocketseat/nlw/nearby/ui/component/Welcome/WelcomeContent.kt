package com.rocketseat.nlw.nearby.ui.component.Welcome

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.rocketseat.nlw.nearby.R
import com.rocketseat.nlw.nearby.ui.theme.Typography

@Composable
fun WelcomeContent(modifier: Modifier = Modifier) {
    Column {
        Text(text = "Veja como funciona:", style = Typography.bodyLarge)
        WelcomeHowItWorksTip(
            modifier = Modifier.fillMaxHeight(),
            title = "Encontre estabelecimentos",
            subtitle = "Veja locais perto de você que são parceitos Nearby",
            iconRes = R.drawable.ic_map_pin

        )
        WelcomeHowItWorksTip(
            modifier = Modifier.fillMaxHeight(),
            title = "Ative o cupom com QR Code",
            subtitle = "Escaneie o código no estabelecimentopara usar o benefício",
            iconRes = R.drawable.ic_qrcode

        )
        WelcomeHowItWorksTip(
            modifier = Modifier.fillMaxHeight(),
            title = "Garanta vantagens perto de você",
            subtitle = "Ative cupons onde estiver, em diferentes tipos de estabelecimentos",
            iconRes = R.drawable.ic_ticket

        )
    }
}