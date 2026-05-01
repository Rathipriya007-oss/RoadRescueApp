package com.roadrescue.app.data

import io.github.jan.supabase.postgrest.postgrest

class ShopRepository {

    private val client = SupabaseClient.client

    // Fetch all mechanic shops
    suspend fun getMechanicShops(): Result<List<MechanicShopData>> {
        return try {
            val shops = client.postgrest["mechanic_shops"]
                .select()
                .decodeList<MechanicShopData>()
            Result.success(shops)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    // Fetch only open shops
    suspend fun getOpenShops(): Result<List<MechanicShopData>> {
        return try {
            val shops = client.postgrest["mechanic_shops"]
                .select {
                    filter {
                        eq("is_open", true)
                    }
                }
                .decodeList<MechanicShopData>()
            Result.success(shops)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    // Create a booking
    suspend fun createBooking(
        userId: String,
        shopId: String,
        issue: String
    ): Result<Unit> {
        return try {
            client.postgrest["bookings"].insert(
                Booking(
                    userId = userId,
                    shopId = shopId,
                    issue = issue,
                    status = "pending"
                )
            )
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
