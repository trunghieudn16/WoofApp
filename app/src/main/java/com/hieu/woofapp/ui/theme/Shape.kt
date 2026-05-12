package com.hieu.woofapp.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

val Shapes = Shapes(
    // Ảnh chó — bo góc nhỏ (50% = hình tròn)
    small = RoundedCornerShape(50.dp),
    // Card của mỗi dog item — bo góc vừa
    medium = RoundedCornerShape(bottomStart = 16.dp, topEnd = 16.dp),
    // Card lớn hơn nếu cần
    large = RoundedCornerShape(0.dp)
)

