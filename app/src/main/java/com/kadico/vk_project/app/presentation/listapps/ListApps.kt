package com.kadico.vk_project.app.presentation.listapps


import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import com.kadico.vk_project.R
import com.kadico.vk_project.app.domain.App
import com.kadico.vk_project.app.presentation.theme.VKprojectTheme
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

/*
    Список приложений
*/








// Stateful composable
@Composable
fun ListApps(
    viewModel: ListAppsViewModel,
    onAppClick: () -> Unit,
) {


    val uiState = viewModel.uiState
        .collectAsStateWithLifecycle().value



    // Создаем состояние для Snackbar и область для запуска корутин
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    ListApps(
        uiState = uiState,
        snackbarHostState = snackbarHostState,
        scope = scope,
        onAppClick = onAppClick
    )

}






// Stateless composable
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListApps(
    uiState: ListAppsUiState,
    snackbarHostState: SnackbarHostState,
    scope: CoroutineScope,
    onAppClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier,
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        topBar = {
            Column {
                TopAppBar(
                    title = {
                        Text(
                            stringResource(R.string.toolbar),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    },
                    navigationIcon = {
                        IconButton(onClick = {
                            scope.launch {
                                snackbarHostState.showSnackbar("Находится в разработке")
                            }
                        }) {
                            Icon(
                                imageVector = Icons.Filled.Info,
                                contentDescription = "Menu",
                                tint = MaterialTheme.colorScheme.secondary
                            )
                        }
                    },
                    actions = {
                        IconButton(onClick = {
                            scope.launch {
                                snackbarHostState.showSnackbar("Находится в разработке")
                            }
                        }) {
                            Icon(
                                imageVector = Icons.Filled.Favorite,
                                contentDescription = "Favorite",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                )
                HorizontalDivider(
                    thickness = 1.dp,
                    color = MaterialTheme.colorScheme.outlineVariant
                )
            }
        }
    ) { innerPadding ->


        when (uiState) {


            ListAppsUiState.Loading -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }


            is ListAppsUiState.Success -> {

                LazyColumn(
                    contentPadding = innerPadding,
                    verticalArrangement = Arrangement.spacedBy(20.dp)
                ) {

                    // items(listApps) перебирает элементы коллекции и предоставляет очередной item. Внутри лямбды ты описываешь, как отобразить этот item
                    items(uiState.apps) { item ->



                        // Получаем рейтинг приложения по его идентификатору
                        val rating: Float? = uiState.ratings[item.id]


                        AppItem(
                            item = item,
                            rating = rating,
                            onAppClick = onAppClick
                        )
                    }
                }

            }


            ListAppsUiState.Error -> {
                Text(
                    text = stringResource(R.string.error_listapps),
                    modifier = Modifier.padding(innerPadding)
                )
            }
        }
    }

}






// Создаем переиспользуемую вёрстку для одного элемента приложения
@Composable
fun AppItem(
    item: App,
    rating: Float?,
    onAppClick: () -> Unit,
) {
    Column(
        modifier = Modifier
            .background(color = Color(0xFFEDF2F8))
    ) {

        Column(
            modifier = Modifier
                .padding(start = 16.dp, end = 16.dp, top = 8.dp)
                .clickable {
                    onAppClick()
                },
            horizontalAlignment = Alignment.Start,
            ) {


            AsyncImage(                                                                                 // Загрузка и отображение изображения по URL
                model = item.iconUrl,
                contentDescription = item.titleApp,
                modifier = Modifier.size(48.dp),
                contentScale = ContentScale.Crop
            )

            Row() {
                Text(text = item.titleApp, style = MaterialTheme.typography.titleMedium)

                Spacer(modifier = Modifier.padding(5.dp))

                if (rating != null) {

                    Icon(
                        imageVector = Icons.Filled.Star,
                        contentDescription = stringResource(R.string.rating),
                        tint = Color(0xFFFFB300),
                        modifier = Modifier.size(16.dp)
                    )

                    Text(
                        text = rating.toString(),
                        style = MaterialTheme.typography.bodyMedium
                    )
                }

            }


            Text(
                text = item.categoryApp,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.secondary
            )
            Text(
                text = item.descriptionApp,
                style = MaterialTheme.typography.bodySmall,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )


            // Полоса-разделитель
            HorizontalDivider(
                modifier = Modifier.padding(top = 16.dp),
                thickness = 1.dp,
                color = MaterialTheme.colorScheme.outlineVariant
            )
        }

    }
}






@Preview(showBackground = true)
@Composable
fun PreviewListApps() {
    VKprojectTheme {
        ListApps(
            uiState = ListAppsUiState.Success(
                apps = listOf(
                    App(
                        id = "1",
                        iconUrl = "https://example.com/icon.jpg",
                        titleApp = "VK Mail",
                        descriptionApp = "Быстрая и безопасная почта",
                        categoryApp = "Инструменты"
                    )
                )
            ),
            snackbarHostState = remember { SnackbarHostState() },
            scope = rememberCoroutineScope(),
            onAppClick = {}
        )
    }
}