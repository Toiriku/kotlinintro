class Major(val name: String) {
    private val students = ArrayList<Student>()

    fun addStudent(student: Student) {
        students.add(student)
    }

    fun stats(): Triple<Double, Double, Double> {
        val studentAverages = students.map { it.weightedAverage() }
        if (studentAverages.isEmpty()) return Triple(0.0, 0.0, 0.0)
        val min = studentAverages.minOrNull() ?: 0.0
        val max = studentAverages.maxOrNull() ?: 0.0
        val avg = studentAverages.average()
        return Triple(min, max, avg)
    }

    fun stats(courseName: String): Triple<Double, Double, Double> {
        val filteredStudents = students.filter { student ->
            student.courses.any { it.name == courseName }
        }
        if (filteredStudents.isEmpty()) return Triple(0.0, 0.0, 0.0)
        
        val studentAverages = filteredStudents.map { it.weightedAverage() }
        val min = studentAverages.minOrNull() ?: 0.0
        val max = studentAverages.maxOrNull() ?: 0.0
        
        val courseGrades = filteredStudents.flatMap { student ->
            student.courses.filter { it.name == courseName }.map { it.grade }
        }
        val avg = courseGrades.average()
        
        return Triple(min, max, avg)
    }
}