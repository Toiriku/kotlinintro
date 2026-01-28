class Student(name: String, age: Int) : Human(name, age) {
    val courses = ArrayList<CourseRecord>()

    fun addCourse(course: CourseRecord) {
        courses.add(course)
    }

    fun weightedAverage(): Double {
        if (courses.isEmpty()) return 0.0
        val totalCredits = courses.sumOf { it.credits }
        return courses.sumOf { it.grade * it.credits } / totalCredits
    }

    fun minMaxGrades(): Pair<Double, Double> {
        val grades = courses.map { it.grade }
        return (grades.minOrNull() ?: 0.0) to (grades.maxOrNull() ?: 0.0)
    }
}