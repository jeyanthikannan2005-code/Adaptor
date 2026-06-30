public class Main {

    public static void main(String[] args) {

        OldMarkSystem oldStudent = new OldMarkSystem(85);

        GradeSystem adapter = new MarkAdapter(oldStudent);

        System.out.println("Total Marks : " + oldStudent.getTotalMarks());

        System.out.println("Grade : " + adapter.getGrade());

    }

}