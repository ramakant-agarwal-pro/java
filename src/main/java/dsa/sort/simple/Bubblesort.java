package dsa.sort.simple;

public class Bubblesort {
    public static void main(String[] args) {
        int counter = 100;
        int[] inputArray = new int[counter],anotherInputArray = new int[counter],selectionSortInputArray = new int[counter];
        for (int i = 0; i < counter; i++) {
            Double tempVal = Math.random() * 100;
            inputArray[i] = tempVal.intValue();
            anotherInputArray[i] = tempVal.intValue();
            selectionSortInputArray[i] = tempVal.intValue();
        }
        /*System.out.println("initialized array ");
        for (int i : inputArray) {
            System.out.print(i + ".");
        }*/

        bubbleSort1(anotherInputArray);
        bubbleSort(inputArray);

        System.out.println("\nsorted array ");
        for (int i : inputArray) {
            System.out.print(i + ".");
        }

        System.out.println("\nanother sorted array ");
        for (int i : anotherInputArray) {
            System.out.print(i + ".");
        }

        System.out.println("\nBubblesort.main");

    }


    private static void bubbleSort(int[] inputArray) {
        long statimeInMillis = System.currentTimeMillis();
        int swapCount = 0;
        for (int i = 0; i < inputArray.length - 1; i++) {
            for (int j = i + 1; j < inputArray.length; j++) {
                if (inputArray[i] > inputArray[j]) {
                    int temp = inputArray[i];
                    inputArray[i] = inputArray[j];
                    inputArray[j] = temp;
                    ++swapCount;
                }
                /*for (int k : inputArray) {
                    System.out.print(k + ".");
                }
                System.out.println("");
                 */

            }
        }
        System.out.println("\nbubbleSort swapCount " + swapCount);
    }

    private static void bubbleSort1(int[] inputArray) {
        long statimeInMillis = System.currentTimeMillis();
        int swapCount = 0;
        for (int out = inputArray.length - 1; out >1  ; out--) {
            for (int in = 0; in <out; in++) {
                if (inputArray[in] > inputArray[in+1]) {
                    int temp = inputArray[in];
                    inputArray[in] = inputArray[in+1];
                    inputArray[in+1] = temp;
                    ++swapCount;
                }
               /* for (int k : inputArray) {
                    System.out.print(k + ".");
                }
                System.out.println("");
                */

            }
        }
        System.out.println("\nbubbleSort1 swapCount " + swapCount);
    }
}
