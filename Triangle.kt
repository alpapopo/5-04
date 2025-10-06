import kotlin.math.sqrt

//треугольник с тремя вершинами a b c
class Triangle(a: Point, b: Point, c: Point) {
    val a = a
    val b = b
    val c = c

    // вычисления центра описанной окружности
    fun circumcenter(): Point {
        //вычисляем делитель d который используется в формулах для центра описанной окружност
        val d = 2 * (a.x * (b.y - c.y) + b.x * (c.y - a.y) + c.x * (a.y - b.y))

        //вычисляем координату ux - абсциссу центра описанной окружности
        //формула берёт длины в квадрате (x² + y²) каждой точки, умноженные на разности координат по y
        val ux = ((a.x * a.x + a.y * a.y) * (b.y - c.y) +
                (b.x * b.x + b.y * b.y) * (c.y - a.y) +
                (c.x * c.x + c.y * c.y) * (a.y - b.y)) / d

        // Вычисляем координату uy - ординату центра описанной окружности
        // Аналогично ux, но используя разности координат по x
        val uy = ((a.x * a.x + a.y * a.y) * (c.x - b.x) +
                (b.x * b.x + b.y * b.y) * (a.x - c.x) +
                (c.x * c.x + c.y * c.y) * (b.x - a.x)) / d

        //возвращаем новую точку с координатами центра
        return Point(ux, uy)
    }

    //вычисления радиуса описанной окружности
    fun circumradius(): Double {
        val center = circumcenter()
        val dx = center.x - a.x
        val dy = center.y - a.y

        return sqrt(dx * dx + dy * dy)
    }
}
