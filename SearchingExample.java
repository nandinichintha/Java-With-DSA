class SearchingExample
{
    public static int linearSearch(int[] arr,int target){
        int i,index=-1;
        boolean dorkindi=false;
        for(i=0;i<arr.length;i++){
            if(arr[i]==target){
                index=i;
                dorkindi=true;
            }
        }
        if(dorkindi==true){
            return index;
        }
        else{
            return -1;
        }
    }
    public static void main(String args[])
    {
        int[] arr={5,10,6,2,4,6,4,89};
        int target=4;
        System.out.println(linearSearch(arr,target));
    }
}