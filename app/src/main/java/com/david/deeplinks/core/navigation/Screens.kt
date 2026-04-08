package com.david.deeplinks.core.navigation

import kotlinx.serialization.Serializable

@Serializable
object Home

@Serializable
object WebLinks

@Serializable
data class AppLinks(val id: String)