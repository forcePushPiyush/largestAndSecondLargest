class largestAndSecondLargest {
    public static ArrayList<Integer> largestAndSecondLargest(int arr[]) {
        int max=arr[0];
        for(int i=1;i<arr.length;i++){
            if(arr[i]>max){
                max=arr[i];
        }
    }
    int secondmax=-1;
    for(int i=0;i<arr.length;i++){
        if(arr[i]>secondmax && arr[i]!=max){
            secondmax=arr[i];
        }
    }
    ArrayList<Integer> result= new ArrayList<>();
    result.add(max);
    result.add(secondmax);
    return result;
    }
}