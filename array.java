class array {
    public static void main(String[] args) {
        //store elements in array
        int arr[] = {10, 20, 30, 40, 50};
        //store the index of 10 in a variable
        int temp = arr[0];
        //to traverse from starting index to end index
        for (int i = 0; i < arr.length - 1; i++) {
            arr[i] = arr[i + 1];
        }
        //place the temp variable in last index in array
        arr[arr.length - 1] = temp;
        //print the array
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}