public class MarkAdapter implements GradeSystem {

    private OldMarkSystem oldSystem;

    public MarkAdapter(OldMarkSystem oldSystem) {
        this.oldSystem = oldSystem;
    }

    @Override
    public String getGrade() {

        int marks = oldSystem.getTotalMarks();

        if (marks >= 90) {
            return "A";
        } else if (marks >= 80) {
            return "B";
        } else if (marks >= 70) {
            return "C";
        } else if (marks >= 50) {
            return "D";
        } else {
            return "F";
        }

    }

}