void main() {
    int arr[] = {1,1,1,2,3,4,5,5,5};

    int count = 1;   // First element is always unique

    for(int i = 1; i < arr.length; i++) {
        if(arr[i] != arr[i - 1]) {
            count++;
        }
    }

    IO.println(count);
}