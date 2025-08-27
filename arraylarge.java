class arraylarge{
    public static void main(String[] args) {
        int arr[]={10,45,78,96,22,5};
        int max=arr[0];
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]>max){
                max=arr[i];
            }
        }
        System.err.println("largest element is "+max);
    }
}