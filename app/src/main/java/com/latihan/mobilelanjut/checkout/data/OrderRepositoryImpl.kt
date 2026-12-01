package com.latihan.mobilelanjut.checkout.data

import com.latihan.mobilelanjut.checkout.domain.CheckoutSummary
import com.latihan.mobilelanjut.checkout.domain.OrderItem
import com.latihan.mobilelanjut.checkout.domain.OrderRepository

data class CheckoutRawData(
    val subTotalIdr: Long,
    val promoCutIdr: Long,
    val grandTotalIdr: Long,
    val promoApplied: Boolean,
    val statusNote: String
)

fun CheckoutRawData.toSummary(): CheckoutSummary = CheckoutSummary(
    subtotal = subTotalIdr,
    discount = promoCutIdr,
    totalPayable = grandTotalIdr,
    isPromoValid = promoApplied,
    promoMessage = statusNote
)

class OrderRepositoryImpl : OrderRepository {
    override fun submitOrder(items: List<OrderItem>, promoCode: String?): CheckoutSummary {
        val subtotal = items.sumOf { it.price * it.qty }
        val cleanCode = promoCode?.trim()?.uppercase()

        return when {
            cleanCode.isNullOrEmpty() -> CheckoutRawData(
                subTotalIdr = subtotal,
                promoCutIdr = 0L,
                grandTotalIdr = subtotal,
                promoApplied = false,
                statusNote = "Belum memasukkan kode promo. Gunakan KOPI20 untuk diskon 20%."
            ).toSummary()

            cleanCode == "KOPI20" -> {
                val cut = (subtotal * 20) / 100
                CheckoutRawData(
                    subTotalIdr = subtotal,
                    promoCutIdr = cut,
                    grandTotalIdr = subtotal - cut,
                    promoApplied = true,
                    statusNote = "Kode promo KOPI20 valid! Diskon 20% aktif."
                ).toSummary()
            }

            else -> CheckoutRawData(
                subTotalIdr = subtotal,
                promoCutIdr = 0L,
                grandTotalIdr = subtotal,
                promoApplied = false,
                statusNote = "Kode promo \"$cleanCode\" tidak berlaku. Coba gunakan KOPI20."
            ).toSummary()
        }
    }
}