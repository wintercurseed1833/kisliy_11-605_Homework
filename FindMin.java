public class FindMin {
    public static void main(String[] args) {
        int[] data = {7, -2, 9, 0};
        int min = data[0];
        for (int i = 1; i < data.length; i++) {
            if (data[i] < min) min = data[i];
        }
        System.out.println(min);
    }
}