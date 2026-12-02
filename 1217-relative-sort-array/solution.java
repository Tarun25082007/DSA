class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {
        int[] x = new int[1001];
        for(int i = 0 ; i<arr1.length ;i++){
            x[arr1[i]]++;
        }
     int i = 0 ;
     int j = 0 ;
     while (i<arr1.length && j<arr2.length){
        while (x[arr2[j]] != 0){
            arr1[i++] = arr2[j];
            x[arr2[j]]--;
        }
        j++;
     }
            for(int k = 0 ; k<x.length ;k++){
                while (x[k]!=0){
                    arr1[i++] = k;
                    x[k]--;
                }
            }
     return arr1 ;
    }
}
