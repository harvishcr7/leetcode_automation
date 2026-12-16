class Solution {
    public void duplicateZeros(int[] arr) {
        int zeros = 0;
        int length = arr.length;
        
        for (int i = 0; i < length; i++) {
            if (arr[i] == 0) {
                zeros++;
            }
        }
        
        int i = length - 1;
        int j = length + zeros - 1;
        
        while (i >= 0 && j >= 0) {
            if (arr[i] == 0) {
                if (j < length) {
                    arr[j] = 0;
                }
                j--;
                if (j < length) {
                    arr[j] = 0;
                }
            } else {
                if (j < length) {
                    arr[j] = arr[i];
                }
            }
            i--;
            j--;
        }
    }
}