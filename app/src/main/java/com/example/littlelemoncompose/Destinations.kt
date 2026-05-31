package com.example.littlelemoncompose

interface Destinations {
    val route: String
}

object Dashboard : Destinations {
    override val route: String = "Home"
}
object Details : Destinations{
    override val route: String = "Dashboard"
}