package com.example.modularstore.data

import com.example.modularstore.model.Product

/**
 * Repositorio de datos estáticos de prueba (Mock Data) para la app de Modular Store.
 */
object FakeProducts {
    val items = listOf(
        Product(
            id = 1,
            name = "Laptop Gamer Falcon X",
            description = "RTX 4070 + Ryzen 9, 32GB RAM DDR5",
            longDescription = "Domina todos los juegos de última generación con la poderosa Laptop Gamer Falcon X. Equipada con una tarjeta gráfica NVIDIA GeForce RTX 4070, procesador de gama alta AMD Ryzen 9 de 16 núcleos, 32GB de memoria RAM DDR5 y un almacenamiento SSD ultrarrápido NVMe de 1TB. Cuenta con una pantalla IPS QHD de 165Hz con colores ultrarrealistas y un sistema de enfriamiento líquido inteligente de triple ventilación.",
            price = 2499.99,
            category = "Computadoras",
            imageUrl = "https://images.unsplash.com/photo-1603302576837-37561b2e2302?auto=format&fit=crop&q=80&w=600",
            rating = 4.9,
            isFavorite = false
        ),
        Product(
            id = 2,
            name = "Teclado Mecánico Apex Pro",
            description = "RGB Mechanical Keyboard - Blue Switch",
            longDescription = "El teclado de óptimo estándar diseñado para gamers exigentes y programadores apasionados. Integra switches mecánicos ultra-clic (Blue Switch) con respuesta táctil y de sonido impecable, iluminación RGB dinámica tecla por tecla personalizable, chasis de aluminio aeronáutico anodizado y reposamuñecas ergonómico magnético desmontable de tacto suave.",
            price = 129.99,
            category = "Accesorios",
            imageUrl = "https://images.unsplash.com/photo-1587829741301-dc798b83add3?auto=format&fit=crop&q=80&w=600",
            rating = 4.7,
            isFavorite = true
        ),
        Product(
            id = 3,
            name = "Mouse Gaming Pulsar Wireless",
            description = "Sensor Óptico 26000 DPI, Ultra Liviano",
            longDescription = "Logra una precisión quirúrgica con el mouse Pulsar Wireless. Ofrece una conectividad inalámbrica de grado competitivo con cero latencia (1ms), sensor óptico PixArt de nueva generación con hasta 26,000 DPI, un peso pluma increíble de solo 55 gramos y hasta 80 horas continuas de autonomía con una sola carga de batería mediante conector USB-C.",
            price = 79.99,
            category = "Accesorios",
            imageUrl = "https://images.unsplash.com/photo-1615663245857-ac93bb7c39e7?auto=format&fit=crop&q=80&w=600",
            rating = 4.5,
            isFavorite = false
        ),
        Product(
            id = 4,
            name = "Auriculares Studio ANC Pro",
            description = "Cancelación Activa de Ruido Híbrida",
            longDescription = "Sumérgete en un sonido de alta fidelidad con aislamiento completo del exterior. Estos auriculares premium de diadema equipan drivers dinámicos de grafeno de 40mm, cancelación de ruido activa híbrida inteligente con sensor de transparencia, códecs de audio Hi-Res LDAC, y una inmensa batería con hasta 50 horas de reproducción de audio continua.",
            price = 199.99,
            category = "Audio",
            imageUrl = "https://images.unsplash.com/photo-1505740420928-5e560c06d30e?auto=format&fit=crop&q=80&w=600",
            rating = 4.8,
            isFavorite = false
        ),
        Product(
            id = 5,
            name = "Altavoz Inteligente Aura Sound",
            description = "Sonido Envolvente de 360 Grados con Asistente",
            longDescription = "Un altavoz que llena cualquier habitación de sonido hiper nítido gracias a su tecnología de reflexión omnidireccional. Cuenta con subwoofer integrado, conectividad Bluetooth 5.2, Wi-Fi de alta velocidad, integración por voz nativa con asistentes inteligentes y un elegante halo de luz LED interactivo sensible al ritmo de la música.",
            price = 89.99,
            category = "Audio",
            imageUrl = "https://images.unsplash.com/photo-1545454675-3531b543be5d?auto=format&fit=crop&q=80&w=600",
            rating = 4.6,
            isFavorite = false
        ),
        Product(
            id = 6,
            name = "Monitor Curvo Infinity View 34\"",
            description = "UltraWide QHD 144Hz, HDR400 IPS",
            longDescription = "Expande tus horizontes visuales con este panel panorámico curvo 1500R de 34 pulgadas. Entrega una resolución espectacular UltraWide Quad HD de 3440 x 1440 píxeles, tasa de refresco ultra fluida de 144Hz, cobertura del 99% sRGB para ediciones fotográficas de alta precisión y soporte HDR400 para contrastes increíbles en tus series y videojuegos.",
            price = 449.99,
            category = "Computadoras",
            imageUrl = "https://images.unsplash.com/photo-1527443224154-c4a3942d3acf?auto=format&fit=crop&q=80&w=600",
            rating = 4.8,
            isFavorite = true
        )
    )

    val categories = listOf(
        CategoryInfo("Computadoras", "ic_computer", 2),
        CategoryInfo("Accesorios", "ic_mouse", 2),
        CategoryInfo("Audio", "ic_headset", 2)
    )
}
