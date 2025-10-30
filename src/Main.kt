
fun main() {
    // Вершины треугольника
    val a = Point(0.0, 0.0)
    val b = Point(4.0, 0.0)
    val c = Point(2.0, 3.0)

    val triangle = Triangle(a, b, c)

    // Точка для проверки
    val p1 = Point(2.0, 1.0)  // внутри
    val p2 = Point(5.0, 2.0)  // вне

    println("Точка $p1 внутри треугольника: ${triangle.containsPoint(p1)}")
    println("Точка $p2 внутри треугольника: ${triangle.containsPoint(p2)}")
}
