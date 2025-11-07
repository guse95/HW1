package com.example.test_compose

import android.content.Context
import android.content.res.Configuration
import android.os.Bundle
import android.widget.Button
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.snapping.SnapPosition
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.unit.sp
import com.example.test_compose.ui.theme.Test_composeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Myscreen()
        }
    }
}


object ScreenConstants {
    const val PORTRAIT_COLUMNS = 3
    const val LANDSCAPE_COLUMNS = 4
    val BUTTON_SIZE = 50.dp
    val GRID_SPACING = 8.dp
    val BUTTON_PADDING = 4.dp
    val CORNER_RADIUS = 8.dp
    val SCREEN_PADDING = 8.dp
}

@Composable
private fun getSquareColor(item: Int): Color {
    return if (item % 2 == 0)
        colorResource(R.color.evenRectangle)
    else
        colorResource(R.color.oddRectangle)
}

@Composable
private fun Myscreen() {
    val config = LocalConfiguration.current
    val columnsCount = if (config.orientation == Configuration.ORIENTATION_LANDSCAPE)
        ScreenConstants.LANDSCAPE_COLUMNS
    else
        ScreenConstants.PORTRAIT_COLUMNS

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(ScreenConstants.SCREEN_PADDING),
        verticalArrangement = Arrangement.spacedBy(ScreenConstants.GRID_SPACING)
    ) {
        var count by rememberSaveable { mutableIntStateOf(0) }
        val list = List(count) { it }

        LazyVerticalGrid(
            columns = GridCells.Fixed(columnsCount),
            horizontalArrangement = Arrangement.spacedBy(ScreenConstants.GRID_SPACING),
            verticalArrangement = Arrangement.spacedBy(ScreenConstants.GRID_SPACING),
            modifier = Modifier.weight(1f)
        ) {
            items(items = list) { item ->
                Box(
                    modifier = Modifier
                        .background(
                            color = getSquareColor(item),
                            shape = RectangleShape
                        )
                        .fillMaxWidth()
                        .aspectRatio(1f)
                        .clickable(
                            onClick = {
                                if (item + 1 == count)
                                    count -= 1
                            }
                        )
                ) {
                    Text(
                        text = item.toString(),
                        modifier = Modifier.align(Alignment.Center),
                    )
                }
            }
        }

        Button(
            onClick = { count += 1 },
            modifier = Modifier
                .align(Alignment.End)
                .size(ScreenConstants.BUTTON_SIZE)
                .padding(top = ScreenConstants.BUTTON_PADDING),
            colors = ButtonDefaults.buttonColors(
                containerColor = colorResource(R.color.ButtonColor)
            ),
            shape = RoundedCornerShape(ScreenConstants.CORNER_RADIUS)
        ) {
            Text(
                text = stringResource(R.string.ButtonName),
                textAlign = TextAlign.Center
            )
        }
    }
}


@Preview(showBackground = true)
@Composable
private fun MyScreenPrev() {
    Myscreen()
}