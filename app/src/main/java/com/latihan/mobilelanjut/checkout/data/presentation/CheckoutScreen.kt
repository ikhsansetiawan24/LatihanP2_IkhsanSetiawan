package com.latihan.mobilelanjut.checkout.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.latihan.mobilelanjut.checkout.data.OrderRepositoryImpl
import com.latihan.mobilelanjut.checkout.domain.OrderItem
import com.latihan.mobilelanjut.checkout.domain.ProcessCheckoutUseCase

@Composable
fun CheckoutScreen() {
    val emeraldPrimary = Color(0xFF047857)
    val emeraldSoft = Color(0xFFECFDF5)
    val backgroundSlate = Color(0xFFF8FAFC)

    val useCase = remember { ProcessCheckoutUseCase(OrderRepositoryImpl()) }

    val items = remember {
        listOf(
            OrderItem("1", "Kopi Susu Gula Aren", 22_000L, 2),
            OrderItem("2", "Croissant Butter Panggang", 25_000L, 1),
            OrderItem("3", "Matcha Latte Dingin", 24_000L, 1)
        )
    }

    var promoInput by remember { mutableStateOf("") }
    var summary by remember { mutableStateOf(useCase(items, null)) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundSlate)
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = emeraldPrimary),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = "Chafidz Shafrijal • NIM 42240235",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp
                )
                Text(
                    text = "Kelas RPL 5A 2024 • Simulasi Checkout Terstruktur",
                    color = Color.White.copy(alpha = 0.9f),
                    fontSize = 12.sp
                )
            }
        }

        items.forEach { item ->
            ElevatedCard(
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "${item.name} (x${item.qty})",
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.weight(1f)
                    )
                    Text(
                        text = "Rp ${item.price * item.qty}",
                        color = emeraldPrimary,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        OutlinedTextField(
            value = promoInput,
            onValueChange = { promoInput = it },
            label = { Text("Kode Promo (coba: KOPI20)") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp)
        )

        Button(
            onClick = { summary = useCase(items, promoInput) },
            colors = ButtonDefaults.buttonColors(containerColor = emeraldPrimary),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
        ) {
            Text("Hitung Total Pembayaran", fontWeight = FontWeight.SemiBold)
        }

        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = emeraldSoft),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text("Subtotal: Rp ${summary.subtotal}")
                Text(
                    text = "Diskon : -Rp ${summary.discount}",
                    color = emeraldPrimary,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = "Total : Rp ${summary.totalPayable}",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
                HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))
                Text(
                    text = summary.promoMessage,
                    fontSize = 12.sp,
                    color = if (summary.isPromoValid) emeraldPrimary else Color(0xFFB91C1C),
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}