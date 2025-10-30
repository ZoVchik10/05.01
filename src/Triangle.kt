import kotlin.math.abs
import kotlin.math.sqrt
data class Point(val x: Double, val y: Double)
class Triangle(val a: Point, val b: Point, val c: Point) {
    private fun formula (p1: Point, p2: Point, p3: Point): Double {
        // p1 и p2 — точки основания, p3 — вершина, из которой опускается высота
        // 1. Длина основания (расстояние между p1 и p2)
        val baseLength = sqrt((p2.x - p1.x) * (p2.x - p1.x) + (p2.y - p1.y) * (p2.y - p1.y))
        // 2. Уравнение прямой, проходящей через p1 и p2: Ax + By + C = 0
        val A = p2.y - p1.y
        val B = p1.x - p2.x
        val C = p2.x * p1.y - p1.x * p2.y
        // 3. Расстояние от точки p3 до прямой (высота)
        val height = abs(A * p3.x + B * p3.y + C) / sqrt(A * A + B * B)
        // 4. Площадь: 1/2 * основание * высота
        return 0.5 * baseLength * height
    }
    // Проверяет, находится ли точка внутри треугольника
    fun containsPoint(point: Point): Boolean {
        // Площадь основного треугольника
        val triangleABC = triangle(a, b, c)
        // Площади треугольников с точкой
        val areaPBC = area(point, b, c)
        val areaPAC = area(a, point, c)
        val areaPAB = area(a, b, point)
        // Сумма площадей малых треугольников
        val totalSmallArea = areaPBC + areaPAC + areaPAB
        // Сравниваем с учётом погрешности
        val epsilon = 1e-10
        return abs(areaABC - totalSmallArea) < epsilon
    }
}
