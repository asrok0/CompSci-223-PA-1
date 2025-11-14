public class Sorting {

    public static void selectionSort(int[] array, int arrayLength) { //Complete this

        for (int i=0; i < arrayLength-1; i++) {
            int minIndex = i;
            int holder = 0;

            for (int j = i+1; j < arrayLength; j++) {
                if (array[j] < array[minIndex])
                    minIndex = j;
            }

            if (i != minIndex) {
                holder = array[minIndex];
                array[minIndex] = array[i];
                array[i] = holder;
            }

        }
    } //End selectionSort

    public static void insertionSort(int[] array, int arrayLength) { //Complete this

        for (int i=1; i < arrayLength; i++) {
            int temp = array[i];
            int j = i;

            while (j > 0 && temp < array[j - 1]) {
                array[j] = array[j - 1];
                j--;
            }

            array[j] = temp;

        }
    } //End insertionSort

} //End Class
