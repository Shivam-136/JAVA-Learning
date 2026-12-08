class LinearSearch {
    public static void main(String[] args) {
      int arr[] = {10,20,30,40,50};
          int target = 40;
          int n = arr.length, ans = -1;

        for (int i=0; i<n; i++){
            if (arr[i] == target){
                ans = i;
            }
        }
        System.out.println(ans);
    }
}