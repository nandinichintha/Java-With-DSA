class SearchingExample2
{
    public static int linearSearch(int[] arr,int target){
        int i,index=-1;
        for(i=0;i<arr.length;i++){
            if(arr[i]==target){
                index=i;
                break;
            }
        }
            return index;
    }
    public static void main(String args[])
    {
        int[] arr={5,10,6,10,32,67,4,32};
        int target=100;
        int result=linearSearch(arr, target);
        if(result!=-1){
        System.out.println("Eement Found at index: "+result);
        }
        else{
            System.out.println("Element Not Found");
        }
    }
}