public class Classroom {

    public final int roomNumber; // instance variable
    public final int gradeLevel; // instance variable
    private Teacher teacher; // instance variable
    private Student[] students; // instance variable
    private int numStudents; // instance variable

    private boolean graduated; // step#7

    public Classroom(int room, int grade) {
        roomNumber = room;
        gradeLevel = grade;
        students = new Student[30];
        numStudents = 0;
        graduated = false;
    }

    public void assignTeacher(Teacher t) {
        teacher = t;
    }

    public void assignStudent(Student s) {
        if (numStudents == students.length) {
            System.out.println(this + " is full");
            return;
        }
        if (s.gradeLevel() != gradeLevel) {
            System.out.println("Cannot enroll " + s + " in " + this);
            return;
        }

        students[numStudents] = s;
        numStudents += 1;
    }


    public void graduate() {
         if (!graduated) {
             for (int i = 0; i < numStudents; i++) {
                 students[i].enroll(gradeLevel + 1); //
             }
             graduated = true;
         } else if (graduated) {
             System.out.println("Class has already graduated!");
         }
    }

    public String toString() {
        return "Classroom " + roomNumber + " grade:" + gradeLevel;
    }

    public String roster() {
        StringBuilder s = new StringBuilder();
        for (int i=0; i<numStudents; i++) {
            s.append(students[i].toString());
            s.append("\n"); // newline
        }
        return s.toString();
    }

    public int classSize() { return numStudents; }

    public boolean isGraduated() { return graduated; }

}
