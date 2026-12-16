package question2
import kotlin.math.sqrt

fun main(){
    val t = Triangle(3.0 , 4.0 ,5.0)
    println(t)
    println(t.getArea())
    println(t.getPerimeter())

    val r = Rectangle(5.0 ,2.0 ,"red" , true)
    println(r)
    println(r.getArea())
    println(r.getPerimeter())

}

open class GeometricObject(var color: String = "white", var filled: Boolean = false){
    override fun toString(): String {
        return "color = $color , filled=$filled"
    }
}
class Triangle(var side1: Double = 1.0 , var side2:Double = 1.0 , var side3 : Double = 1.0 ) : GeometricObject() {

    fun getArea(): Double {
        val s = (side1 + side2 + side3) / 2
        return sqrt(s * (s - side1) * (s - side2) * (s - side3))
    }

    fun getPerimeter(): Double {
        return side1 + side2 + side3
    }

    override fun toString(): String {
        return "Triangle : side1 = $side1 , side2 = $side2 ,side3 = $side3 "

    }
}

    class Rectangle(
        var width: Double = 1.0,
        var height: Double = 1.0,
        color: String = "white",
        filled: Boolean = false
    ) : GeometricObject(color, filled) {
        fun getArea(): Double {
            return width * height
        }

        fun getPerimeter(): Double {
            return 2 * (width + height)
        }

        override fun toString(): String {
            return "Rectangle : height = $height , width = $width"

        }

    }
