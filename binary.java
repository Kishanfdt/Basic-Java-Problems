class binary {
    public static void main(String []args){
        int arr[] = {1, 5, 7, 8, 9, 12, 15, 18, 20};
        int a = 18;   
        int l = 0;
        int h = arr.length - 1;

        while (l <= h) {
            int mid = (l + h) / 2;

            if (arr[mid] == a) {
                System.out.println("Found at index: " + mid);
                return; 
            }
            else if (arr[mid] < a) {
                l = mid + 1;
            }
            else {
                h = mid - 1;
            }
        }

        System.out.println("Not Found");
    }
}
