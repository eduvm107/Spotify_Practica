package com.example.myapplication.Presentation.Home

// IMPORTS DE COMPOSE FOUNDATION - Para elementos básicos de UI
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
// IMPORTS DE MATERIAL 3 - Componentes de diseño moderno
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*

// IMPORTS DE COMPOSE RUNTIME - Para manejo de estado
import androidx.compose.runtime.*
// IMPORTS DE UI - Para modificadores y estilos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
// COIL - Librería para cargar imágenes desde URLs
import coil.compose.rememberAsyncImagePainter
import com.example.myapplication.model.Song

// COMPOSABLE PRINCIPAL - Pantalla principal de la app
// @Composable indica que esta función crea UI y puede recomponerse
@Composable
fun HomeScreen() {

    var isPlaying by remember { mutableStateOf(false) }
    var currentSong by remember { mutableStateOf<Song?>(null) }
    var likedSongs by remember { mutableStateOf(setOf<Int>()) }
    var playlistLiked by remember { mutableStateOf(false) }

    // LISTA DE CANCIONES - Datos hardcodeados de ejemplo
    val songs= listOf(
        Song(1, "Radioactive", "Imagine Dragons", "Night Visions", 3, "https://t2.genius.com/unsafe/430x430/https%3A%2F%2Fimages.genius.com%2Fa1632bc91da7a8b8a1cc63dc3b65953f.1000x1000x1.png"),
        Song(2, "Demons", "Imagine Dragons", "Night Visions", 2, "https://i1.sndcdn.com/artworks-CJBYMHp0WKr1QbUX-tNCJ4g-t500x500.png"),
        Song(3, "Believer", "Imagine Dragons", "Evolve", 3, "https://e7.pngegg.com/pngimages/731/802/png-clipart-evolve-imagine-dragons-album-lp-record-phonograph-record-digital-products-album-album-computer-wallpaper-thumbnail.png"),
        Song(4, "Thunder", "Imagine Dragons", "Evolve", 3, "https://www.nicepng.com/png/detail/8-87135_thunder-imagindragons-pink-colorful-imagine-dragons-thunder-artwork.png"),
        Song(5, "Whatever It Takes", "Imagine Dragons", "Evolve", 3, "https://i1.sndcdn.com/artworks-000390136329-xmzd3t-t1080x1080.jpg"),
        Song(6, "Natural", "Imagine Dragons", "Origins", 3, "https://cdn-images.dzcdn.net/images/cover/974997a0db8d1d0c2de1ebde4275997f/1900x1900-000000-80-0-0.jpg"),
        Song(7, "Bad Liar", "Imagine Dragons", "Origins", 4, "https://i1.sndcdn.com/artworks-000498960924-aug2iv-t500x500.jpg")

    )

    // BOX - Contenedor que permite apilar elementos uno sobre otro (como FrameLayout)
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {
        // LAZYCOLUMN - Lista vertical eficiente (solo renderiza items visibles)
        LazyColumn(
            modifier = Modifier.fillMaxSize(),

            contentPadding = PaddingValues(bottom = if (currentSong != null) 160.dp else 80.dp)
        ) {
            // ITEM - Añade un elemento único a la lista
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(320.dp)
                ) {

                    Image(
                        painter = rememberAsyncImagePainter("https://i.pinimg.com/originals/57/7e/3b/577e3bc4092c9ff86516b1783e82a5bb.jpg"),
                        contentDescription = null,
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop,
                        alpha = 1.0f
                    )

                    // CAPA DE GRADIENTE - Para mejorar legibilidad del texto
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(
                                        Color.Transparent,
                                        Color.Black,
                                    ),
                                    startY = 0f,
                                    endY = Float.POSITIVE_INFINITY
                                )
                            )
                    )


                    Column(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(24.dp)
                    ) {

                        Text(
                            text = "Today's Top Hits",
                            fontSize = 32.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Spacer(modifier = Modifier.height(8.dp))


                        Text(
                            text = "The hottest 50. Cover: Sabrina Carpenter",
                            fontSize = 14.sp,
                            color = Color.LightGray
                        )
                        Spacer(modifier = Modifier.height(12.dp))


                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "Spotify",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                        Spacer(modifier = Modifier.height(4.dp))


                        Text(
                            text = "35,212,210 saves • 2h 50m",
                            fontSize = 12.sp,
                            color = Color.Gray
                        )
                    }
                }
            }


            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp, vertical = 16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                        // BOTÓN DE LIKE
                        IconButton(onClick = { playlistLiked = !playlistLiked }) {
                            Icon(
                                imageVector = if (playlistLiked) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                                contentDescription = "Like",
                                tint = if (playlistLiked) Color(0xFF1DB954) else Color.Gray,  // Verde Spotify si tiene like
                                modifier = Modifier.size(28.dp)
                            )
                        }

                        // BOTÓN AGREGAR
                        IconButton(onClick = { }) {
                            Icon(
                                imageVector = Icons.Filled.Add,
                                contentDescription = "Add",
                                tint = Color.Gray,
                                modifier = Modifier.size(28.dp)
                            )
                        }

                        // BOTÓN MÁS OPCIONES
                        IconButton(onClick = { }) {
                            Icon(
                                imageVector = Icons.Filled.MoreVert,
                                contentDescription = "More",
                                tint = Color.Gray,
                                modifier = Modifier.size(28.dp)
                            )
                        }
                    }

                    // BOTONES DERECHA - Shuffle y Play principal
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // BOTÓN SHUFFLE
                        IconButton(onClick = { }) {
                            Icon(
                                imageVector = Icons.Filled.Refresh,
                                contentDescription = "Shuffle",
                                tint = Color.Gray,
                                modifier = Modifier.size(24.dp)
                            )
                        }

                        // BOTÓN PLAY PRINCIPAL
                        FloatingActionButton(
                            onClick = {

                                if (currentSong == null) {
                                    currentSong = songs.first()
                                }

                                isPlaying = !isPlaying
                            },
                            containerColor = Color(0xFF1DB954),
                            modifier = Modifier.size(56.dp)
                        ) {
                            Icon(
                                imageVector = if (isPlaying) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                                contentDescription = "Play",
                                tint = Color.Black,
                                modifier = Modifier.size(32.dp)
                            )
                        }
                    }
                }
            }

            // ITEMS - Itera sobre la lista de canciones y crea un SongItem por cada una
            items(songs) { song ->
                SongItem(
                    song = song,
                    isPlaying = currentSong?.id == song.id && isPlaying,
                    isLiked = likedSongs.contains(song.id),
                    onSongClick = {

                        currentSong = song
                        isPlaying = true
                    },
                    onLikeClick = {

                        likedSongs = if (likedSongs.contains(song.id)) {
                            likedSongs - song.id
                        } else {
                            likedSongs + song.id
                        }
                    }
                )
            }
        }

        // REPRODUCTOR INFERIOR - Solo se muestra si hay una canción seleccionada
        if (currentSong != null) {
            Box(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 64.dp)
            ) {
                NowPlayingBar(
                    song = currentSong!!,
                    isPlaying = isPlaying,
                    isLiked = likedSongs.contains(currentSong!!.id),
                    onPlayPauseClick = { isPlaying = !isPlaying },
                    onLikeClick = {
                        likedSongs = if (likedSongs.contains(currentSong!!.id)) {
                            likedSongs - currentSong!!.id
                        } else {
                            likedSongs + currentSong!!.id
                        }
                    }
                )
            }
        }


        BottomNavigationBar(modifier = Modifier.align(Alignment.BottomCenter))
    }
}

// COMPOSABLE DE ITEM DE CANCIÓN - Representa cada canción en la lista
@Composable
fun SongItem(
    song: Song,
    isPlaying: Boolean,
    isLiked: Boolean,
    onSongClick: () -> Unit,
    onLikeClick: () -> Unit
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onSongClick)
            .background(if (isPlaying) Color(0xFF1F1F1F) else Color.Transparent)
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // IMAGEN DE LA CANCIÓN
        Image(
            painter = rememberAsyncImagePainter(song.imageUrl),
            contentDescription = null,
            modifier = Modifier
                .size(48.dp)
                .clip(RoundedCornerShape(4.dp)),
            contentScale = ContentScale.Crop
        )

        // INFORMACIÓN DE LA CANCIÓN - Título y artista
        Column(
            modifier = Modifier
                .weight(1f)  // Toma todo el espacio disponible
                .padding(horizontal = 12.dp)
        ) {
            // TÍTULO
            Text(
                text = song.title,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = if (isPlaying) Color(0xFF1DB954) else Color.White,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            // ARTISTA
            Text(
                text = song.artist,
                fontSize = 12.sp,
                color = Color.Gray,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }

        // BOTÓN LIKE
        IconButton(onClick = onLikeClick) {
            Icon(
                imageVector = if (isLiked) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                contentDescription = "Like",
                tint = if (isLiked) Color(0xFF1DB954) else Color.Gray,
                modifier = Modifier.size(18.dp)
            )
        }

        // DURACIÓN DE LA CANCIÓN
        Text(
            text = song.duration.toString(),
            fontSize = 12.sp,
            color = Color.Gray,
            modifier = Modifier.width(40.dp)  // Ancho fijo para alinear
        )

        // BOTÓN MÁS OPCIONES
        IconButton(onClick = { }) {
            Icon(
                imageVector = Icons.Filled.MoreVert,
                contentDescription = "More",
                tint = Color.Gray,
                modifier = Modifier.size(18.dp)
            )
        }
    }
}

// COMPOSABLE DE BARRA DE REPRODUCCIÓN - Muestra la canción actual en reproducción
@Composable
fun NowPlayingBar(
    song: Song,
    isPlaying: Boolean,
    isLiked: Boolean,
    onPlayPauseClick: () -> Unit,
    onLikeClick: () -> Unit
) {
    // COLUMN - Contenedor vertical (como LinearLayout vertical)
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(

                Brush.horizontalGradient(
                    colors = listOf(
                        Color(0xFF7C3AED),
                        Color(0xFF6366F1),
                        Color(0xFF7C3AED)
                    )
                )
            )
            .padding(16.dp)
    ) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Image(
                painter = rememberAsyncImagePainter(song.imageUrl),
                contentDescription = null,
                modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(4.dp)),
                contentScale = ContentScale.Crop
            )

            // TÍTULO Y ARTISTA
            Column(
                modifier = Modifier
                    .weight(1f)  // Toma espacio disponible
                    .padding(horizontal = 12.dp)
            ) {
                Text(
                    text = song.title,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.White,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = song.artist,
                    fontSize = 12.sp,
                    color = Color(0xFFE5E5E5),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            // BOTÓN LIKE
            IconButton(onClick = onLikeClick) {
                Icon(
                    imageVector = if (isLiked) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                    contentDescription = "Like",
                    tint = if (isLiked) Color(0xFF1DB954) else Color.White,
                    modifier = Modifier.size(22.dp)
                )
            }

            // BOTÓN PLAY/PAUSE
            IconButton(onClick = onPlayPauseClick) {
                Icon(
                    imageVector = if (isPlaying) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                    contentDescription = "Play/Pause",
                    tint = Color.White,
                    modifier = Modifier.size(32.dp)
                )
            }
        }

        // BARRA DE PROGRESO - Muestra el progreso de la canción
        Spacer(modifier = Modifier.height(8.dp))
        LinearProgressIndicator(
            progress = { 0.33f },
            modifier = Modifier
                .fillMaxWidth()
                .height(4.dp)
                .clip(RoundedCornerShape(2.dp)),
            color = Color.White,
            trackColor = Color.White.copy(alpha = 0.3f)
        )
    }
}

// COMPOSABLE DE BARRA DE NAVEGACIÓN - Home, Search, Library
@Composable
fun BottomNavigationBar(modifier: Modifier = Modifier) {

    Surface(
        modifier = modifier.fillMaxWidth(),
        color = Color.Black,
        tonalElevation = 8.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            // ITEMS DE NAVEGACIÓN
            BottomNavItem(icon = Icons.Filled.Home, label = "Home", selected = false)
            BottomNavItem(icon = Icons.Filled.Search, label = "Search", selected = false)
            BottomNavItem(icon = Icons.AutoMirrored.Filled.List, label = "Your Library", selected = true)
        }
    }
}

// COMPOSABLE DE ITEM DE NAVEGACIÓN - Cada botón de la barra inferior
@Composable
fun BottomNavItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    selected: Boolean
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.padding(8.dp)
    ) {
        // ICONO
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = if (selected) Color.White else Color.Gray,
            modifier = Modifier.size(24.dp)
        )
        Spacer(modifier = Modifier.height(4.dp))

        // LABEL/TEXTO
        Text(
            text = label,
            fontSize = 10.sp,
            color = if (selected) Color.White else Color.Gray,
            fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal
        )

        // INDICADOR DE SELECCIÓN - Línea verde debajo si está seleccionado
        if (selected) {
            Spacer(modifier = Modifier.height(2.dp))
            Box(
                modifier = Modifier
                    .width(48.dp)
                    .height(2.dp)
                    .background(Color(0xFF1DB954), RoundedCornerShape(1.dp))
            )
        }
    }
}
