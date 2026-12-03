public class DayTwoDinner {
    public static void main(String[] args) {

        int[] array = {4, -3, 4, -2, 3, -1};
        System.out.println("The number of negative numbers is " + countNegatives(array));

    }

    public static int countNegatives(int[] array) {
        int count = 0;
        for (int counter = 0; counter < array.length; counter++) {
            if (array[counter] < 0) {
                count++;
            }
        }
        return count;
    }
}
