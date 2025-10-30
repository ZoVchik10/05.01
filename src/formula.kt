
fun formula (base: Double, height: Double): Double {
    if (base <= 0 || height <= 0) {
        throw IllegalArgumentException("Основание и высота должны быть положительными")
    }
    return (base * height) / 2
}
