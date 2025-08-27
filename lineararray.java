class lineararray{
    public static void main(String[] args) {
        int arr[]={4,5,8,7,14,65,22,45,77,12,20,};
        int a=22;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==a){
                System.out.println(i);
            }
        }
    }
}