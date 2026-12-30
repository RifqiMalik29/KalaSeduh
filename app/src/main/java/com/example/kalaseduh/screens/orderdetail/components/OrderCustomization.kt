package com.example.kalaseduh.screens.orderdetail.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kalaseduh.components.SelectableChip
import com.example.kalaseduh.ui.theme.OnSurfaceLight

@Composable
fun <T> OrderCustomization(
    modifier: Modifier = Modifier,
    items: List<T>,
    label: (T) -> String,
    equalWidth: Boolean = false,
    selectedItem: T,
    onItemClicked: (T) -> Unit,
    sectionTitle: String,
    labelStyle: TextStyle = TextStyle(
        fontWeight = FontWeight.Bold,
        fontSize = 14.sp
    )
) {
    OptionSection(
        modifier,
        items,
        label,
        equalWidth,
        selectedItem,
        onItemClicked,
        sectionTitle,
        labelStyle
    )
}

@Composable
private fun SegmentTitle(
    title: String
) {
    Text(
        title,
        fontSize = 16.sp,
        fontWeight = FontWeight.Bold,
        color = OnSurfaceLight
    )
}

@Composable
private fun <T> OptionSection(
    modifier: Modifier = Modifier,
    items: List<T>,
    label: (T) -> String,
    equalWidth: Boolean = false,
    selectedItem: T,
    onItemClicked: (T) -> Unit,
    sectionTitle: String,
    labelStyle: TextStyle
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        SegmentTitle(sectionTitle)
        if (equalWidth) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items.forEach { item ->
                    val isSelected = item == selectedItem
                    SelectableChip(
                        label(item),
                        isSelected,
                        onClick = { onItemClicked(item) },
                        modifier = Modifier.weight(1f),
                        textStyle = labelStyle
                    )
                }
            }
        } else {
            LazyRow (
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(items) { item ->
                    val isSelected = item == selectedItem
                    SelectableChip(
                        label(item),
                        isSelected,
                        onClick = { onItemClicked(item) },
                        modifier = Modifier,
                        textStyle = labelStyle
                    )
                }
            }
        }
    }
}

//@Preview
//@Composable
//private fun OrderCustomizationPreview() {
//    OrderCustomization()
//}