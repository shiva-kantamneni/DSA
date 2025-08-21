import java.util.Scanner;

public class QuickSort {
    public static void quickSort(int[] arr, int l, int h) {
        if (l < h) {
            int pivot = findIndex(arr, l, h);
            quickSort(arr, l, pivot - 1);
            quickSort(arr, pivot + 1, h);
        }
    }

    public static int findIndex(int[] arr, int l, int h) {
        int pivot = arr[l];
        int low = l ;
        int high = h;

        while (low < high) {
            while (low <=h-1 && arr[low] <= pivot) {
                low++;
            }
            while (high>=l+1 && arr[high]> pivot) {
                high--;
            }

            if (low < high) {
                int temp = arr[low];
                arr[low] = arr[high];
                arr[high] = temp;
            }
        }

        // Swap pivot with arr[high] to place it correctly
        int temp = arr[l];
        arr[l] = arr[high];
        arr[high] = temp;

        return high;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        quickSort(arr, 0, n - 1);

        for (int i = 0; i < n; i++) {
            System.out.println(arr[i]);
        }
    }
}
