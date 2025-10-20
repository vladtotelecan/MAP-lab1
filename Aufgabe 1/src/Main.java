import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[] grades = {29, 37, 38, 41, 84, 67};
        int[] gradesTooLow = getGradesTooLow(grades);

        System.out.println("Grades: " + Arrays.toString(grades));
        System.out.println("Grades too low: " + Arrays.toString(gradesTooLow));
        System.out.println("Average grade: " + average(grades));
        System.out.println("Rounded grades: " + Arrays.toString(getRoundedGrades(grades)));
        System.out.println("Max rounded grade: " + getMax(grades));
    }

    public static int[] getGradesTooLow(int[] grades) {
        int[] temp = new int[grades.length];
        int count = 0;

        for (int i = 0; i < grades.length; i++) {
            int roundedGrade = roundGrade(grades[i]);
            if (roundedGrade < 40) {
                temp[count] = roundedGrade;
                count++;
            }
        }

        int[] result = new int[count];
        System.arraycopy(temp, 0, result, 0, count);
        return result;
    }

    public static int roundGrade(int grade) {
        if (grade < 38) {
            return grade;
        }

        int nextMultiple = ((grade / 5) + 1) * 5;

        if (nextMultiple - grade < 3) {
            grade = nextMultiple;
        }

        return grade;
    }

    public static double average(int[] grades) {
        double sum = 0;

        for (int i = 0; i < grades.length; i++) {
            sum += grades[i];
        }

        return sum / grades.length;
    }

    public static int[] getRoundedGrades(int[] grades) {
        int [] result = new int[grades.length];

        for (int i = 0; i < grades.length; i++) {
            int roundedGrade = roundGrade(grades[i]);
            if(roundedGrade != grades[i]) {
                result[i] = roundedGrade;
            }

            else  {
                result[i] = grades[i];
            }
        }

        return result;

    }

    public static int getMax(int[] grades) {
        int[] temp = getRoundedGrades(grades);
        int max = temp[0];

        for (int i = 1; i < temp.length; i++) {
            if (temp[i] > max) {
                max = temp[i];
            }
        }

        return max;
    }
}
