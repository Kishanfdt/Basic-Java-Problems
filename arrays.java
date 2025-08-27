public class arrays {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 5, -1, -2, -3, 1, 2, 6, 7, 8};

        int maxLen = 0;
        int maxStart = 0;
        int currLen = 0;
        int currStart = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > 0) {
                if (currLen == 0) currStart = i;
                currLen++;
                if (currLen > maxLen) {
                    maxLen = currLen;
                    maxStart = currStart;
                }
            } else {
                currLen = 0;
            }
        }

        System.out.print("Largest consecutive positive numbers: ");
        for (int i = maxStart; i < maxStart + maxLen; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}