package Arrays;

public class Array2ndMax {

    public static void main(String[] args) {

        int arr[] = {10, 25, 5, 40, 30};

        int max = arr[0];
        int secondMax = arr[0];

        for (int i = 0; i < arr.length; i++)
        {
            if (arr[i] > max)
            {
                secondMax = max;
                max = arr[i];
            }
            else if (arr[i] > secondMax && arr[i] != max)
            {
                secondMax = arr[i];
            }
        }

        System.out.println("Second Largest: " + secondMax);
    }
}
