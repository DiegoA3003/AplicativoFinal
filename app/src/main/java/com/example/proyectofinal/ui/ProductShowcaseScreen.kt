package com.example.proyectofinal.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.proyectofinal.AppScreen
import com.example.proyectofinal.R
import com.example.proyectofinal.ui.theme.AndesOrange
import com.example.proyectofinal.ui.theme.AndesPurple
import kotlinx.coroutines.delay

data class Category(val id: Int, val name: String, val icon: ImageVector)

data class Product(
    val id: Int,
    val name: String,
    val price: String,
    val oldPrice: String,
    val discount: String,
    val imageRes: Int,
    val categoryId: Int,
    val soldPercentage: Float = 0.7f,
    val rating: Float = 4.8f,
    val reviews: String = "1.2k"
)

val mockCategories = listOf(
    Category(0, "Todos", Icons.Default.Menu),
    Category(1, "Ropa", Icons.Default.Person),
    Category(2, "Accesorios", Icons.Default.ThumbUp),
    Category(3, "Hogar", Icons.Default.Home),
    Category(4, "Tech", Icons.Default.Phone),
    Category(5, "Belleza", Icons.Default.Face),
    Category(6, "Calzado", Icons.Default.Star)
)

val mockProducts = listOf(
    Product(1, "Audífonos Inalámbricos Pro", "S/ 45.90", "S/ 115.00", "-60%", R.drawable.audifonos_inalambricos, 4, 0.85f),
    Product(2, "Reloj Inteligente Sport", "S/ 89.00", "S/ 162.00", "-45%", R.drawable.rejos_inteligente, 4, 0.65f),
    Product(3, "Mochila Impermeable", "S/ 35.00", "S/ 116.00", "-70%", R.drawable.mochila_imperniable, 2, 0.92f),
    Product(4, "Cámara de Seguridad WiFi", "S/ 120.00", "S/ 171.00", "-30%", R.drawable.camara_seguridad, 4, 0.40f),
    Product(5, "Teclado Mecánico RGB", "S/ 85.00", "S/ 300.00", "-50%", R.drawable.teclado_mecanico, 4, 0.77f),
    Product(6, "Lámpara de Escritorio LED", "S/ 25.50", "S/ 127.00", "-80%", R.drawable.lampara_led, 3, 0.95f),
    Product(7, "Combo Gamer Andes", "S/ 199.00", "S/ 450.00", "-55%", R.drawable.combo_gamer, 4, 0.30f),
    Product(8, "Smartwatch Pro Max", "S/ 120.00", "S/ 250.00", "-52%", R.drawable.rejos_inteligente, 4, 0.55f),
    Product(9, "Mochila Viajera Premium", "S/ 75.00", "S/ 180.00", "-58%", R.drawable.mochila_imperniable, 2, 0.20f),
    Product(10, "Cámara Exterior HD", "S/ 145.00", "S/ 280.00", "-48%", R.drawable.camara_seguridad, 4, 0.15f),
    Product(11, "Audífonos Sport Fit", "S/ 55.00", "S/ 110.00", "-50%", R.drawable.audifonos_inalambricos, 4),
    Product(12, "Lámpara Inteligente RGB", "S/ 35.00", "S/ 90.00", "-61%", R.drawable.lampara_led, 3),
    Product(13, "Luces LED RGB para Cuarto (5m)", "S/ 29.90", "S/ 65.00", "-54%", R.drawable.luces_led, 3),
    Product(14, "Casaca Impermeable Hombre", "S/ 85.00", "S/ 180.00", "-53%", R.drawable.casaca, 1),
    Product(15, "Zapatillas Running Pro", "S/ 120.00", "S/ 240.00", "-50%", R.drawable.zapatillas_running, 6),
    Product(16, "Set de Herramientas (100 pcs)", "S/ 110.00", "S/ 220.00", "-50%", R.drawable.set_herramientas, 3),
    Product(17, "Mouse Gamer Inalámbrico", "S/ 45.00", "S/ 95.00", "-53%", R.drawable.mouse_gamer, 4),
    Product(18, "Termo Inteligente Digital", "S/ 24.50", "S/ 55.00", "-55%", R.drawable.termo_inteligente, 3),
    Product(19, "Humidificador Ultrasónico", "S/ 39.00", "S/ 85.00", "-54%", R.drawable.humificador, 3),
    Product(20, "Trípode para Celular Pro", "S/ 19.90", "S/ 45.00", "-56%", R.drawable.tripodo_celular, 4)
)

@Composable
fun ProductShowcaseScreen(
    isLoggedIn: Boolean,
    onLoginClick: () -> Unit,
    onProductClick: (Product) -> Unit,
    onNavigate: (AppScreen) -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedCategoryId by remember { mutableIntStateOf(0) }
    var isRefreshing by remember { mutableStateOf(false) }
    var isWelcomeOfferActive by remember { mutableStateOf(false) }

    val welcomeProducts = remember(isWelcomeOfferActive) {
        if (isWelcomeOfferActive) {
            mockProducts.shuffled().take(5).map { p ->
                val numericPrice = p.price.replace("S/ ", "").replace(",", "").toDoubleOrNull() ?: 50.0
                val newPrice = numericPrice * 0.1
                p.copy(
                    price = "S/ ${String.format("%.2f", newPrice)}",
                    oldPrice = p.price,
                    discount = "-90%"
                )
            }
        } else emptyList()
    }

    LaunchedEffect(isRefreshing) {
        if (isRefreshing) {
            delay(1500) // Simular carga
            isRefreshing = false
        }
    }

    BackHandler(enabled = selectedCategoryId != 0 || searchQuery.isNotEmpty() || isWelcomeOfferActive) {
        if (isWelcomeOfferActive) {
            isWelcomeOfferActive = false
        } else {
            selectedCategoryId = 0
            searchQuery = ""
        }
    }

    val filteredProducts = if (isWelcomeOfferActive) {
        welcomeProducts
    } else {
        mockProducts.filter { product ->
            val matchesCategory = selectedCategoryId == 0 || product.categoryId == selectedCategoryId
            val matchesSearch = searchQuery.isEmpty() || product.name.contains(searchQuery, ignoreCase = true)
            matchesCategory && matchesSearch
        }
    }

    Column(
        modifier = Modifier.fillMaxSize().background(Color(0xFFF4F4F9))
    ) {
        // --- ANIMACIÓN DE CARGA (TIPO REFRESH) ---
        if (isRefreshing) {
            LinearProgressIndicator(
                modifier = Modifier.fillMaxWidth().height(2.dp),
                color = AndesOrange,
                trackColor = Color.Transparent
            )
        }

        // Usamos un solo LazyVerticalGrid para que TODO se mueva al hacer scroll
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.weight(1f)
        ) {
            // 1. Cabecera (Header con Buscador)
            item(span = { GridItemSpan(2) }) {
                HeaderSection(searchQuery, onQueryChange = { searchQuery = it })
            }

            // 2. Sección de Categorías
            item(span = { GridItemSpan(2) }) {
                Column {
                    Spacer(modifier = Modifier.height(10.dp))
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(mockCategories) { category ->
                            CategoryItem(
                                category = category,
                                isSelected = selectedCategoryId == category.id,
                                onClick = { 
                                    selectedCategoryId = category.id 
                                    searchQuery = "" 
                                }
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                }
            }

            // 3. Contenido Extra (Badges, Banner, Flash Sales) - Solo en Home
            if (searchQuery.isEmpty() && selectedCategoryId == 0 && !isWelcomeOfferActive) {
                item(span = { GridItemSpan(2) }) { TrustBadges() }
                item(span = { GridItemSpan(2) }) { 
                    PromotionalBanner(
                        isLoggedIn = isLoggedIn,
                        onObtainClick = {
                            if (!isLoggedIn) {
                                onLoginClick()
                            } else {
                                isWelcomeOfferActive = true
                            }
                        }
                    ) 
                }
                item(span = { GridItemSpan(2) }) { FlashSaleSection(onProductClick) }
            }

            // 4. Título de la sección de productos
            item(span = { GridItemSpan(2) }) {
                val listTitle = if (isWelcomeOfferActive) "🔥 TUS OFERTAS DE BIENVENIDA (-90%)"
                                else if (searchQuery.isNotEmpty()) "Resultados para \"$searchQuery\"" 
                                else if (selectedCategoryId != 0) "Categoría: ${mockCategories.find { it.id == selectedCategoryId }?.name}"
                                else "Recomendado para ti"
                
                Row(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp).fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = listTitle,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = if (isWelcomeOfferActive) AndesOrange else Color.Black
                    )
                    if (isWelcomeOfferActive) {
                        Text(
                            "Ver todo >", 
                            fontSize = 12.sp, 
                            color = Color.Gray, 
                            modifier = Modifier.clickable { isWelcomeOfferActive = false }
                        )
                    }
                }
            }

            // 5. Grid de Productos (2 columnas)
            if (filteredProducts.isEmpty()) {
                item(span = { GridItemSpan(2) }) {
                    Box(modifier = Modifier.fillMaxWidth().height(300.dp), contentAlignment = Alignment.Center) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(Icons.Default.Search, contentDescription = null, tint = Color.Gray, modifier = Modifier.size(48.dp))
                            Text("No hay resultados", color = Color.Gray)
                        }
                    }
                }
            } else {
                items(filteredProducts) { product ->
                    Box(modifier = Modifier.padding(horizontal = 4.dp).clickable { onProductClick(product) }) {
                        ProductCard(product)
                    }
                }
            }
            
            // Espacio final y sensor de refresh
            item(span = { GridItemSpan(2) }) {
                LaunchedEffect(Unit) {
                    // Trigger refresh simulation when reaching bottom
                    isRefreshing = true
                }
                Spacer(modifier = Modifier.height(80.dp))
            }
        }

        // --- NAVEGACIÓN INFERIOR DINÁMICA ---
        if (!isLoggedIn) {
            RegistrationFixedButton(onClick = onLoginClick)
        } else {
            BottomNavigationBar(onNavigate = onNavigate)
        }
    }
}

@Composable
fun BottomNavigationBar(onNavigate: (AppScreen) -> Unit, currentScreen: AppScreen = AppScreen.Showcase) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shadowElevation = 15.dp,
        color = Color.White
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            BottomNavItem(Icons.Default.Home, "Inicio", currentScreen == AppScreen.Showcase) { onNavigate(AppScreen.Showcase) }
            BottomNavItem(Icons.Default.Menu, "Categorías", currentScreen == AppScreen.Categories) { onNavigate(AppScreen.Categories) }
            BottomNavItem(Icons.Default.Person, "Tú", currentScreen == AppScreen.Profile) { onNavigate(AppScreen.Profile) }
            BottomNavItem(Icons.Default.ShoppingCart, "Carrito", currentScreen == AppScreen.Cart) { onNavigate(AppScreen.Cart) }
        }
    }
}

@Composable
fun BottomNavItem(icon: ImageVector, label: String, isSelected: Boolean, onClick: () -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.clickable { onClick() }.padding(4.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = if (isSelected) AndesOrange else Color.Gray,
            modifier = Modifier.size(24.dp)
        )
        Text(
            text = label,
            fontSize = 10.sp,
            color = if (isSelected) AndesOrange else Color.Gray,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
        )
    }
}

@Composable
fun HeaderSection(query: String, onQueryChange: (String) -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(Brush.horizontalGradient(colors = listOf(AndesOrange, AndesPurple)))
            .padding(bottom = 12.dp)
    ) {
        Column {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth().padding(top = 16.dp, start = 16.dp, end = 16.dp, bottom = 8.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.ShoppingCart, contentDescription = null, tint = Color.White, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("OFERTAS ANDES", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Black)
                }
                IconButton(onClick = { }) {
                    Icon(Icons.Default.Notifications, contentDescription = null, tint = Color.White)
                }
            }
            SearchBar(query = query, onQueryChange = onQueryChange)
        }
    }
}

@Composable
fun TrustBadges() {
    Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        BadgeItem(Icons.Default.CheckCircle, "Envío Gratis")
        BadgeItem(Icons.Default.Refresh, "90 días devol.")
        BadgeItem(Icons.Default.Lock, "Pago Seguro")
    }
}

@Composable
fun BadgeItem(icon: ImageVector, text: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, contentDescription = null, modifier = Modifier.size(12.dp), tint = Color(0xFF2E7D32))
        Spacer(modifier = Modifier.width(4.dp))
        Text(text, fontSize = 9.sp, color = Color(0xFF2E7D32), fontWeight = FontWeight.Bold)
    }
}

@Composable
fun PromotionalBanner(isLoggedIn: Boolean, onObtainClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp).height(100.dp),
        shape = RoundedCornerShape(12.dp),
    ) {
        Box(modifier = Modifier.fillMaxSize().background(Brush.linearGradient(listOf(Color(0xFFFF9800), Color(0xFFFF5722))))) {
            Row(modifier = Modifier.fillMaxSize().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        if (isLoggedIn) "¡LISTO PARA TUS REGALOS!" else "¡OFERTA DE BIENVENIDA!", 
                        color = Color.White, 
                        fontWeight = FontWeight.Black, 
                        fontSize = 16.sp
                    )
                    Text(
                        if (isLoggedIn) "Usa tu cupón del 90% ahora" else "Hasta 90% de descuento", 
                        color = Color.White, 
                        fontSize = 12.sp
                    )
                }
                Button(
                    onClick = onObtainClick,
                    colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                    modifier = Modifier.height(32.dp)
                ) {
                    Text(
                        if (isLoggedIn) "VER REGALOS" else "OBTENER", 
                        color = Color.Black, 
                        fontSize = 10.sp, 
                        fontWeight = FontWeight.Black
                    )
                }
            }
        }
    }
}

@Composable
fun RegistrationFixedButton(onClick: () -> Unit) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shadowElevation = 15.dp,
        color = Color.White
    ) {
        Button(
            onClick = onClick,
            modifier = Modifier.fillMaxWidth().padding(16.dp).height(48.dp),
            shape = RoundedCornerShape(24.dp),
            colors = ButtonDefaults.buttonColors(containerColor = AndesPurple)
        ) {
            Text("¡REGÍSTRATE Y GANA PREMIOS!", fontSize = 13.sp, fontWeight = FontWeight.Black, color = Color.White)
        }
    }
}

@Composable
fun FlashSaleSection(onProductClick: (Product) -> Unit) {
    Column(
        modifier = Modifier.fillMaxWidth().padding(top = 8.dp).background(Color.White).padding(vertical = 12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("OFERTAS RELÁMPAGO", fontSize = 14.sp, fontWeight = FontWeight.Black, color = Color.Black)
                Spacer(modifier = Modifier.width(8.dp))
                CountdownTimer()
            }
            Text("Ver todo >", fontSize = 11.sp, color = Color.Gray)
        }
        Spacer(modifier = Modifier.height(12.dp))
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(mockProducts.take(6)) { product ->
                FlashSaleItem(product, onProductClick)
            }
        }
    }
}

@Composable
fun CountdownTimer() {
    var timeLeft by remember { mutableIntStateOf(3600 * 2 + 45 * 60 + 12) }
    LaunchedEffect(Unit) {
        while (timeLeft > 0) {
            delay(1000L)
            timeLeft--
        }
    }
    val hours = timeLeft / 3600
    val minutes = (timeLeft % 3600) / 60
    val seconds = timeLeft % 60
    Row(verticalAlignment = Alignment.CenterVertically) {
        TimerBox(String.format(java.util.Locale.US, "%02d", hours))
        Text(":", fontWeight = FontWeight.Bold, fontSize = 12.sp)
        TimerBox(String.format(java.util.Locale.US, "%02d", minutes))
        Text(":", fontWeight = FontWeight.Bold, fontSize = 12.sp)
        TimerBox(String.format(java.util.Locale.US, "%02d", seconds))
    }
}

@Composable
fun TimerBox(text: String) {
    Surface(color = Color.Black, shape = RoundedCornerShape(4.dp), modifier = Modifier.padding(horizontal = 2.dp)) {
        Text(text = text, color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 3.dp, vertical = 1.dp))
    }
}

@Composable
fun FlashSaleItem(product: Product, onClick: (Product) -> Unit) {
    Column(
        modifier = Modifier
            .width(90.dp)
            .clickable { onClick(product) }
            .padding(bottom = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box {
            Surface(modifier = Modifier.size(90.dp), shape = RoundedCornerShape(8.dp), color = Color(0xFFF8F8F8)) {
                Image(painter = painterResource(id = product.imageRes), contentDescription = null, modifier = Modifier.padding(8.dp), contentScale = ContentScale.Fit)
            }
            Surface(color = AndesOrange, shape = RoundedCornerShape(bottomEnd = 8.dp), modifier = Modifier.align(Alignment.TopStart)) {
                Text(text = product.discount, color = Color.White, fontSize = 9.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp))
            }
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(text = product.price, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = AndesOrange)
        LinearProgressIndicator(
            progress = { product.soldPercentage },
            modifier = Modifier.width(70.dp).height(4.dp),
            color = AndesOrange,
            trackColor = Color(0xFFEEEEEE),
            strokeCap = androidx.compose.ui.graphics.StrokeCap.Round
        )
    }
}

@Composable
fun CategoryItem(category: Category, isSelected: Boolean, onClick: () -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.width(60.dp).clickable { onClick() }
    ) {
        Surface(
            modifier = Modifier.size(44.dp),
            shape = CircleShape,
            color = if (isSelected) AndesOrange.copy(alpha = 0.2f) else Color.White,
            border = if (isSelected) androidx.compose.foundation.BorderStroke(2.dp, AndesOrange) else null,
            shadowElevation = 1.dp
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(imageVector = category.icon, contentDescription = null, tint = if (isSelected) AndesOrange else AndesPurple, modifier = Modifier.size(22.dp))
            }
        }
        Text(text = category.name, fontSize = 10.sp, fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium, color = if (isSelected) AndesOrange else Color.DarkGray, maxLines = 1)
    }
}

@Composable
fun SearchBar(query: String, onQueryChange: (String) -> Unit) {
    Surface(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp).height(38.dp),
        shape = RoundedCornerShape(19.dp),
        color = Color.White
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(horizontal = 12.dp)) {
            Icon(Icons.Default.Search, contentDescription = null, tint = Color.Gray, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Box(modifier = Modifier.weight(1f)) {
                if (query.isEmpty()) Text("Busca productos, categorías...", color = Color.LightGray, fontSize = 13.sp)
                BasicTextField(value = query, onValueChange = onQueryChange, singleLine = true, textStyle = androidx.compose.ui.text.TextStyle(fontSize = 13.sp))
            }
            if (query.isNotEmpty()) Icon(Icons.Default.Close, null, tint = Color.Gray, modifier = Modifier.size(16.dp).clickable { onQueryChange("") })
        }
    }
}

@Composable
fun ProductCard(product: Product) {
    Card(
        modifier = Modifier.padding(4.dp).fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column {
            Box(modifier = Modifier.fillMaxWidth().height(140.dp).background(Color.White), contentAlignment = Alignment.Center) {
                Image(painter = painterResource(id = product.imageRes), contentDescription = null, modifier = Modifier.fillMaxSize().padding(10.dp), contentScale = ContentScale.Fit)
                Surface(color = AndesOrange, shape = RoundedCornerShape(bottomEnd = 8.dp), modifier = Modifier.align(Alignment.TopStart)) {
                    Text(text = product.discount, color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp))
                }
            }
            Column(modifier = Modifier.padding(8.dp)) {
                Text(text = product.name, fontSize = 12.sp, maxLines = 2, overflow = TextOverflow.Ellipsis, color = Color.DarkGray, lineHeight = 14.sp)
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(vertical = 4.dp)) {
                    Icon(Icons.Default.Star, null, tint = Color(0xFFFFC107), modifier = Modifier.size(10.dp))
                    Text(text = " ${product.rating} | Sold ${product.reviews}", fontSize = 9.sp, color = Color.Gray)
                }
                Row(verticalAlignment = Alignment.Bottom) {
                    Text(text = product.price, fontSize = 16.sp, fontWeight = FontWeight.Black, color = Color.Black)
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(text = product.oldPrice, fontSize = 10.sp, color = Color.Gray, style = androidx.compose.ui.text.TextStyle(textDecoration = TextDecoration.LineThrough))
                }
                Spacer(modifier = Modifier.height(6.dp))
                Surface(color = Color(0xFFE8F5E9), shape = RoundedCornerShape(4.dp)) {
                    Text(text = "Envío gratis", color = Color(0xFF2E7D32), fontSize = 9.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp))
                }
            }
        }
    }
}
