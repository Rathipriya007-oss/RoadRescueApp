package com.roadrescue.app.data

import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.postgrest.Postgrest

object SupabaseClient {
    val client = createSupabaseClient(
        supabaseUrl = "https://sxovyfzbncohoixbqrnw.supabase.co",
        supabaseKey = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6InN4b3Z5ZnpibmNvaG9peGJxcm53Iiwicm9sZSI6ImFub24iLCJpYXQiOjE3NzcxMjE5MjMsImV4cCI6MjA5MjY5NzkyM30.n3nB-QwObpsZfOVXc_SykM6cuEo0E_Eldo2j7liN2gA"
    ) {
        install(Auth)
        install(Postgrest)
    }
}