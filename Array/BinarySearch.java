public class BinarySearch{
    public static void main(String[] args) {
        int arr[] = {1,2,3,5,10};
        int target= 10;
        int n = arr.length;
        int ans = -1;

        int s=0, e=n-1;

        while(s<=e){
            int mid = (s+e)/2;
            if (arr[mid]==target){
                ans = mid;
                break;
            }else if(arr[mid]<target){
                s = mid+1;
            }else
                e = mid-1;
        }
        System.out.println(ans);
    }
}