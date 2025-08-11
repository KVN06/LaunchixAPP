package com.ec.launchix.data

data class Product(
    val id: String,
    val name: String,
    val description: String,
    val price: Double,
    val originalPrice: Double? = null,
    val imageUrl: String,
    val category: String,
    val rating: Float = 0f,
    val reviewCount: Int = 0,
    val isOnSale: Boolean = false,
    val isFavorite: Boolean = false,
    val tags: List<String> = emptyList()
)

data class Service(
    val id: String,
    val name: String,
    val description: String,
    val price: Double,
    val originalPrice: Double? = null,
    val imageUrl: String,
    val category: String,
    val rating: Float = 0f,
    val reviewCount: Int = 0,
    val duration: String = "", // ej: "2 horas", "1 día"
    val isOnSale: Boolean = false,
    val isFavorite: Boolean = false,
    val tags: List<String> = emptyList()
)

data class Category(
    val id: String,
    val name: String,
    val icon: String,
    val color: String,
    val itemCount: Int = 0
)

// Datos de ejemplo
object SampleData {
    val sampleCategories = listOf(
        Category("1", "Electrónicos", "📱", "red", 25),
        Category("2", "Ropa", "👕", "blue", 18),
        Category("3", "Hogar", "🏠", "green", 12),
        Category("4", "Deportes", "⚽", "orange", 8),
        Category("5", "Belleza", "💄", "pink", 15),
        Category("6", "Salud", "💊", "purple", 7)
    )
    
    val sampleProducts = listOf(
        Product(
            id = "p1",
            name = "iPhone 15 Pro",
            description = "El iPhone más avanzado con chip A17 Pro y cámara de 48MP",
            price = 999.0,
            originalPrice = 1199.0,
            imageUrl = "phone_placeholder",
            category = "Electrónicos",
            rating = 4.8f,
            reviewCount = 1299,
            isOnSale = true,
            tags = listOf("Nuevo", "Premium", "Oferta")
        ),
        Product(
            id = "p2",
            name = "Camiseta Premium",
            description = "Camiseta de algodón orgánico, suave y cómoda",
            price = 29.0,
            originalPrice = 39.0,
            imageUrl = "shirt_placeholder",
            category = "Ropa",
            rating = 4.5f,
            reviewCount = 542,
            isOnSale = true,
            tags = listOf("Algodón", "Cómoda")
        ),
        Product(
            id = "p3",
            name = "Sofá Moderno",
            description = "Sofá de 3 plazas con diseño minimalista",
            price = 599.0,
            imageUrl = "sofa_placeholder",
            category = "Hogar",
            rating = 4.7f,
            reviewCount = 89,
            tags = listOf("Moderno", "Cómodo")
        )
    )
    
    val sampleServices = listOf(
        Service(
            id = "s1",
            name = "Servicio de Limpieza",
            description = "Limpieza profunda de tu hogar u oficina",
            price = 80.0,
            originalPrice = 100.0,
            imageUrl = "cleaning_placeholder",
            category = "Hogar",
            rating = 4.9f,
            reviewCount = 234,
            duration = "3-4 horas",
            isOnSale = true,
            tags = listOf("Profesional", "Confiable")
        ),
        Service(
            id = "s2",
            name = "Entrenamiento Personal",
            description = "Sesión personalizada de entrenamiento físico",
            price = 45.0,
            imageUrl = "training_placeholder",
            category = "Deportes",
            rating = 4.8f,
            reviewCount = 167,
            duration = "1 hora",
            tags = listOf("Personalizado", "Fitness")
        ),
        Service(
            id = "s3",
            name = "Consultoría de Negocios",
            description = "Asesoramiento estratégico para tu emprendimiento",
            price = 150.0,
            imageUrl = "consulting_placeholder",
            category = "Servicios",
            rating = 4.6f,
            reviewCount = 45,
            duration = "2 horas",
            tags = listOf("Estrategia", "Negocios")
        )
    )
}
