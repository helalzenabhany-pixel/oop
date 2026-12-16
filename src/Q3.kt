package question3
fun main(){
    val s = Student ("Zeinab","Cairo")
    s.addCourseGrade("Math", 90)
    s.addCourseGrade("Kotlin", 80)
    println(s)
    s.printGrades()
    println(s.getAverageGrades())

    val t = Teacher("Ahmed","Giza")
    println(t)
    println(t.addCourse("OOP"))
    println(t.addCourse("OOP"))
    println(t.removeCourse("OOP"))
    println(t.removeCourse("OOP"))

}

open class Person (var name : String , var address:String){
    override fun toString(): String {
        return "$name($address)"

    }
}
class Student(name:String , address:String) : Person(name ,address) {
    var numCourses = 0
    val courses = mutableListOf<String>()
    val grades = mutableListOf<Int>()

    fun addCourseGrade(course: String, grade: Int) {
        courses.add(course)
        grades.add(grade)
        numCourses++
    }

    fun printGrades() {
        for (i in 0 until numCourses) {
            println("${courses[i]} : ${grades[i]}")
        }
    }

    fun getAverageGrades(): Double {
        var sum = 0
        for (g in grades) {
            sum += g

        }
        return sum.toDouble() / numCourses

    }

    override fun toString(): String {
        return "Student: " + super.toString()
    }
}


class Teacher(name:String , address:String) : Person(name ,address) {
    var numCourses = 0
    val courses = mutableListOf<String>()

    fun addCourse(course: String) : Boolean {
        if(courses.contains(course)){
            return false
        }
        courses.add(course)
        numCourses++
        return true
    }

    fun removeCourse(course:String): Boolean {
        if(!courses.contains(course)){
            return false
        }
        courses.remove(course)
        numCourses--
        return true
    }


    override fun toString(): String {
        return "Teacher: " + super.toString()
    }
}


