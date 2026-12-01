package com.example.manicero.view

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.manicero.model.Producto
import com.example.manicero.viewmodel.DetalleViewModel

private val FondoCremaDetalle = Color(0xFFFAF6F0)
private val KraftOscuroDetalle = Color(0xFF6F4E37)
private val VerdeOlivaDetalle = Color(0xFF7B8B3D)
private val EtiquetaCafeDetalle = Color(0xFF3B2B23)

@Composable
fun DetalleScreen(
    usuarioId: Int,
    alVolver: () -> Unit,
    alIrAlCarrito: () -> Unit,
    viewModel: DetalleViewModel = viewModel()
) {
    val producto by viewModel.producto.collectAsState()
    val cantidad by viewModel.cantidad.collectAsState()
    val mensaje by viewModel.mensaje.collectAsState()
    val actual = producto
    val aviso = mensaje

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(FondoCremaDetalle)
            .verticalScroll(rememberScrollState())
    ) {
        if (actual == null) {
            IconButton(onClick = alVolver, modifier = Modifier.padding(8.dp)) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver")
            }
            Box(
                modifier = Modifier.fillMaxWidth().height(240.dp),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(color = KraftOscuroDetalle)
            }
        } else {
            val (fondoInicio, fondoFin, iconoEmoji) = estiloDetalleProducto(actual)

            // Cabecera ilustrada estilo bowl
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp)
                    .background(Brush.linearGradient(listOf(fondoInicio, fondoFin)))
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    drawCircle(
                        color = Color.White.copy(alpha = 0.14f),
                        radius = size.minDimension * 0.5f,
                        center = Offset(size.width * 0.88f, size.height * 0.2f)
                    )
                    drawCircle(
                        color = Color.Black.copy(alpha = 0.08f),
                        radius = size.minDimension * 0.4f,
                        center = Offset(size.width * 0.12f, size.height * 0.85f)
                    )
                }

                Surface(
                    shape = CircleShape,
                    color = FondoCremaDetalle,
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(16.dp)
                        .size(40.dp),
                    shadowElevation = 2.dp
                ) {
                    IconButton(onClick = alVolver) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Volver",
                            tint = EtiquetaCafeDetalle
                        )
                    }
                }

                Surface(
                    shape = CircleShape,
                    color = FondoCremaDetalle,
                    modifier = Modifier
                        .align(Alignment.Center)
                        .size(100.dp),
                    shadowElevation = 6.dp
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(text = iconoEmoji, fontSize = 48.sp)
                    }
                }

                if (actual.codigoQr.isNotBlank()) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = EtiquetaCafeDetalle,
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .padding(14.dp)
                    ) {
                        Text(
                            text = "QR: ${actual.codigoQr}",
                            color = Color.White,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }
            }

            // Contenido principal sobre fondo crema
            Column(modifier = Modifier.padding(20.dp)) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = VerdeOlivaDetalle
                    ) {
                        Text(
                            text = actual.categoria.uppercase(),
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                    if (actual.presentacion.isNotBlank()) {
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = EtiquetaCafeDetalle
                        ) {
                            Text(
                                text = actual.presentacion.uppercase(),
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = actual.nombre,
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Black,
                    color = EtiquetaCafeDetalle
                )

                Spacer(modifier = Modifier.height(6.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = precioChileno(actual.precio),
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Black,
                        color = KraftOscuroDetalle
                    )
                    Text(
                        text = if (actual.stock > 0) "Disponible: ${actual.stock} un." else "Agotado",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = if (actual.stock > 0) VerdeOlivaDetalle else MaterialTheme.colorScheme.error
                    )
                }

                if (actual.descripcion.isNotBlank()) {
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = actual.descripcion,
                        style = MaterialTheme.typography.bodyMedium,
                        color = EtiquetaCafeDetalle.copy(alpha = 0.8f)
                    )
                }

                Spacer(modifier = Modifier.height(20.dp))

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            FilledTonalIconButton(onClick = viewModel::bajar, enabled = cantidad > 1) {
                                Text("−", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                            }
                            AnimatedContent(targetState = cantidad, label = "cantidad") { valor ->
                                Text(
                                    text = valor.toString(),
                                    style = MaterialTheme.typography.titleLarge,
                                    fontWeight = FontWeight.Black,
                                    color = EtiquetaCafeDetalle
                                )
                            }
                            FilledTonalIconButton(
                                onClick = viewModel::subir,
                                enabled = cantidad < actual.stock
                            ) {
                                Icon(Icons.Default.Add, contentDescription = "Aumentar")
                            }
                        }

                        Column(horizontalAlignment = Alignment.End) {
                            Text(
                                text = "Subtotal",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.Gray
                            )
                            Text(
                                text = precioChileno(actual.precio * cantidad),
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Black,
                                color = KraftOscuroDetalle
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(18.dp))

                Button(
                    onClick = { viewModel.agregar(usuarioId) },
                    enabled = actual.stock > 0,
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = VerdeOlivaDetalle,
                        contentColor = Color.White
                    ),
                    modifier = Modifier.fillMaxWidth().height(50.dp)
                ) {
                    Icon(Icons.Default.ShoppingCart, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Agregar al carrito", fontWeight = FontWeight.Bold)
                }

                AnimatedVisibility(visible = aviso != null) {
                    Column {
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = aviso?.texto.orEmpty(),
                            fontWeight = FontWeight.Bold,
                            color = if (aviso?.exito == true) VerdeOlivaDetalle else MaterialTheme.colorScheme.error
                        )
                        if (aviso?.exito == true) {
                            Spacer(modifier = Modifier.height(8.dp))
                            OutlinedButton(
                                onClick = alIrAlCarrito,
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text("Ir al carrito", color = KraftOscuroDetalle, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
        }
    }
}

private fun estiloDetalleProducto(producto: Producto): Triple<Color, Color, String> {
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