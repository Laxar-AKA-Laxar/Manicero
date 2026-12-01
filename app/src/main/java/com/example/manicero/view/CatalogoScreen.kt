package com.example.manicero.view

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.manicero.model.Producto
import com.example.manicero.viewmodel.ProductoViewModel

private val categorias = listOf("Combos", "Frutos secos", "Semillas", "Deshidratados")

// Paleta inspirada en tus referencias (Kraft, Oliva y Crema cálido)
private val FondoCrema = Color(0xFFFAF6F0)
private val KraftOscuro = Color(0xFF6F4E37)
private val KraftMedio = Color(0xFF8C6244)
private val VerdeOlivaPromo = Color(0xFF7B8B3D)
private val EtiquetaCafe = Color(0xFF3B2B23)

@Composable
fun CatalogoScreen(
    cantidadCarrito: Int,
    alAbrirProducto: (Int) -> Unit,
    alAbrirCarrito: () -> Unit,
    viewModel: ProductoViewModel = viewModel()
) {
    val productos by viewModel.productos.collectAsState()
    val busqueda by viewModel.busqueda.collectAsState()
    val categoriaElegida by viewModel.categoria.collectAsState()

    val combos = productos.filter { it.categoria.equals("Combos", ignoreCase = true) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(FondoCrema)
            .padding(horizontal = 16.dp, vertical = 10.dp)
    ) {
        // Encabezado estilo boutique
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "MANICERO",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Black,
                    color = KraftOscuro,
                    letterSpacing = 1.sp
                )
                Text(
                    text = "Frescura en cada puñado • 100% Natural",
                    style = MaterialTheme.typography.labelMedium,
                    color = VerdeOlivaPromo,
                    fontWeight = FontWeight.SemiBold
                )
            }
            Surface(
                shape = CircleShape,
                color = Color.White,
                shadowElevation = 2.dp
            ) {
                IconButton(onClick = alAbrirCarrito) {
                    BadgedBox(
                        badge = {
                            if (cantidadCarrito > 0) {
                                Badge(containerColor = VerdeOlivaPromo) {
                                    Text(cantidadCarrito.toString(), color = Color.White)
                                }
                            }
                        }
                    ) {
                        Icon(
                            Icons.Default.ShoppingCart,
                            contentDescription = "Carrito",
                            tint = KraftOscuro
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Buscador sobre fondo blanco limpio
        OutlinedTextField(
            value = busqueda,
            onValueChange = viewModel::cambiarBusqueda,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            placeholder = { Text("Buscar combos, almendras, nueces...") },
            leadingIcon = {
                Icon(Icons.Default.Search, contentDescription = "Buscar", tint = KraftOscuro)
            },
            singleLine = true,
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                focusedBorderColor = VerdeOlivaPromo,
                unfocusedBorderColor = Color(0xFFE4DDD3)
            )
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Chips de categorías incluyendo "Combos"
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            item {
                FilterChip(
                    selected = categoriaElegida == null,
                    onClick = { viewModel.cambiarCategoria(null) },
                    label = { Text("Todos") },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = KraftOscuro,
                        selectedLabelColor = Color.White,
                        containerColor = Color.White
                    )
                )
            }
            items(categorias) { categoria ->
                FilterChip(
                    selected = categoriaElegida == categoria,
                    onClick = { viewModel.cambiarCategoria(categoria) },
                    label = {
                        Text(if (categoria == "Combos") "🔥 Combos Promo" else categoria)
                    },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = if (categoria == "Combos") VerdeOlivaPromo else KraftOscuro,
                        selectedLabelColor = Color.White,
                        containerColor = Color.White
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(bottom = 20.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Sección Banner Combos en Promo (como tu primera imagen) + Badges (segunda imagen)
            if (busqueda.isBlank() && categoriaElegida == null) {
                item(span = { GridItemSpan(2) }) {
                    Column {
                        BannerCombosKraft(
                            combos = combos,
                            alTocarCombo = alAbrirProducto,
                            alVerTodosCombos = { viewModel.cambiarCategoria("Combos") }
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        BarraBeneficios()
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = "EXPLORAR CATÁLOGO",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.ExtraBold,
                            color = KraftOscuro,
                            letterSpacing = 0.8.sp
                        )
                    }
                }
            }

            items(productos, key = { it.id }) { producto ->
                ProductoCard(producto) { alAbrirProducto(producto.id) }
            }
        }
    }
}

@Composable
private fun BannerCombosKraft(
    combos: List<Producto>,
    alTocarCombo: (Int) -> Unit,
    alVerTodosCombos: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Brush.verticalGradient(listOf(KraftMedio, KraftOscuro)))
                .padding(16.dp)
        ) {
            // Textura sutil decorativa tipo papel kraft
            Canvas(modifier = Modifier.matchParentSize()) {
                drawCircle(
                    color = Color.White.copy(alpha = 0.06f),
                    radius = size.width * 0.45f,
                    center = Offset(size.width * 0.9f, size.height * 0.15f)
                )
                drawCircle(
                    color = Color.Black.copy(alpha = 0.08f),
                    radius = size.width * 0.35f,
                    center = Offset(size.width * 0.1f, size.height * 0.9f)
                )
            }

            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "FRUTOS SECOS COMBOS",
                            color = Color.White,
                            fontWeight = FontWeight.Black,
                            fontSize = 17.sp
                        )
                        Text(
                            text = "en promo",
                            color = Color(0xFFF3E5AB),
                            fontStyle = FontStyle.Italic,
                            fontSize = 15.sp
                        )
                    }
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = VerdeOlivaPromo,
                        modifier = Modifier.clickable { alVerTodosCombos() }
                    ) {
                        Text(
                            text = "Ver promos",
                            color = Color.White,
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Tarjetas horizontales de los combos con la etiqueta verde oliva de tu imagen
                if (combos.isEmpty()) {
                    Text(
                        text = "Nuevos combos disponibles pronto",
                        color = Color.White.copy(alpha = 0.85f),
                        style = MaterialTheme.typography.bodySmall
                    )
                } else {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        items(combos) { combo ->
                            ComboPromoMiniCard(combo = combo, onClick = { alTocarCombo(combo.id) })
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ComboPromoMiniCard(combo: Producto, onClick: () -> Unit) {
    val (_, _, emoji) = estiloVisualProducto(combo)
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(14.dp),
        color = VerdeOlivaPromo,
        modifier = Modifier.width(215.dp)
    ) {
        Row(
            modifier = Modifier.padding(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Bowl ilustrado circular a la izquierda (igual a tu foto 1)
            Surface(
                shape = CircleShape,
                color = Color(0xFFFAF3E8),
                modifier = Modifier.size(54.dp),
                shadowElevation = 3.dp
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(text = emoji, fontSize = 26.sp)
                }
            }
            Spacer(modifier = Modifier.width(10.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = combo.nombre.uppercase(),
                    color = Color.White,
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.ExtraBold,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = precioChileno(combo.precio),
                    color = Color.White,
                    fontWeight = FontWeight.Black,
                    fontSize = 18.sp
                )
                if (combo.presentacion.isNotBlank()) {
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = EtiquetaCafe
                    ) {
                        Text(
                            text = combo.presentacion,
                            color = Color.White,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun BarraBeneficios() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        ItemBeneficio(Icons.Default.Star, "100% Natural", Color(0xFFE7EFE0), VerdeOlivaPromo)
        ItemBeneficio(Icons.Default.FavoriteBorder, "Calidad Top", Color(0xFFF7E6DC), KraftOscuro)
        ItemBeneficio(Icons.Default.LocationOn, "Envío Rápido", Color(0xFFEAE4D7), EtiquetaCafe)
    }
}

@Composable
private fun ItemBeneficio(
    icono: ImageVector,
    texto: String,
    fondoCirculo: Color,
    colorIcono: Color
) {
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = Color.White,
        shadowElevation = 1.dp
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(26.dp)
                    .clip(CircleShape)
                    .background(fondoCirculo),
                contentAlignment = Alignment.Center
            ) {
                Icon(icono, contentDescription = null, tint = colorIcono, modifier = Modifier.size(15.dp))
            }
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = texto,
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                color = EtiquetaCafe
            )
        }
    }
}

@Composable
private fun ProductoCard(producto: Producto, alTocar: () -> Unit) {
    val (fondoInicio, fondoFin, iconoEmoji) = estiloVisualProducto(producto)

    Card(
        onClick = alTocar,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column {
            // Ventana visual ilustrada estilo bowl sobre mesa cálida
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(115.dp)
                    .background(Brush.linearGradient(listOf(fondoInicio, fondoFin))),
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    drawCircle(
                        color = Color.White.copy(alpha = 0.18f),
                        radius = size.minDimension * 0.48f,
                        center = Offset(size.width * 0.85f, size.height * 0.2f)
                    )
                    drawCircle(
                        color = Color.White.copy(alpha = 0.12f),
                        radius = size.minDimension * 0.35f,
                        center = Offset(size.width * 0.15f, size.height * 0.85f)
                    )
                }

                // Plato / Bowl circular blanco con sombra
                Surface(
                    shape = CircleShape,
                    color = Color(0xFFFAF6F0),
                    modifier = Modifier.size(68.dp),
                    shadowElevation = 4.dp
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(text = iconoEmoji, fontSize = 32.sp)
                    }
                }

                // Pastilla oscura de gramos (estilo "250GRS" de tu imagen 1)
                if (producto.presentacion.isNotBlank()) {
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = EtiquetaCafe,
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .padding(8.dp)
                    ) {
                        Text(
                            text = producto.presentacion.uppercase(),
                            color = Color.White,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
                        )
                    }
                }
            }

            Column(modifier = Modifier.padding(12.dp)) {
                Text(
                    text = producto.categoria.uppercase(),
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = VerdeOlivaPromo
                )
                Text(
                    text = producto.nombre,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.ExtraBold,
                    color = EtiquetaCafe,
                    maxLines = 2,
                    minLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = precioChileno(producto.precio),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Black,
                            color = KraftOscuro
                        )
                        Text(
                            text = if (producto.stock > 0) "Stock: ${producto.stock}" else "Agotado",
                            style = MaterialTheme.typography.labelSmall,
                            color = if (producto.stock > 0) Color.Gray else MaterialTheme.colorScheme.error
                        )
                    }
                    Surface(
                        shape = CircleShape,
                        color = VerdeOlivaPromo,
                        modifier = Modifier.size(34.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Default.ShoppingCart,
                                contentDescription = "Ver detalle",
                                tint = Color.White,
                                modifier = Modifier.size(17.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

private fun estiloVisualProducto(producto: Producto): Triple<Color, Color, String> {
    val nombre = producto.nombre.lowercase()
    return when {
        "granola" in nombre -> Triple(Color(0xFF90A955), Color(0xFF4F772D), "🥣")
        "quinoa" in nombre || "mix" in nombre -> Triple(Color(0xFF8C6244), Color(0xFF5E3A24), "🥗")
        "almendra" in nombre -> Triple(Color(0xFFD7A86E), Color(0xFFA66E38), "🌰")
        "nuez" in nombre || "nueces" in nombre -> Triple(Color(0xFFC68B59), Color(0xFF865439), "🥜")
        "chía" in nombre || "chia" in nombre || "semilla" in nombre ->
            Triple(Color(0xFF6B9080), Color(0xFF3A5A40), "🌱")
        "pasa" in nombre -> Triple(Color(0xFF8D6B94), Color(0xFF533A71), "🍇")
        "cranberr" in nombre || "arándano" in nombre ->
            Triple(Color(0xFFBC4749), Color(0xFF78290F), "🍒")
        producto.categoria.equals("Combos", ignoreCase = true) ->
            Triple(Color(0xFF7B8B3D), Color(0xFF4F5D2F), "🎁")
        producto.categoria.equals("Semillas", ignoreCase = true) ->
            Triple(Color(0xFF588157), Color(0xFF344E41), "🌻")
        producto.categoria.equals("Deshidratados", ignoreCase = true) ->
            Triple(Color(0xFFD97724), Color(0xFF9C4A1A), "🥭")
        else -> Triple(Color(0xFFBC6C25), Color(0xFF6F4E37), "🥜")
    }
}