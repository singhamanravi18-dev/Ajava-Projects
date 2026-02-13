package Quiz;

public class Main {

    public static void main(String[] args) {

        String roll = Login.doLogin();

        if(roll != null) {

            int marks = Quiz.startQuiz();

            Result.showResult(roll, marks);
        }
    }
}