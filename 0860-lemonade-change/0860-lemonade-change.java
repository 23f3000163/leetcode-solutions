class Solution {
    public boolean lemonadeChange(int[] bills) {
        int n = bills.length;
        int smaller = 0;
        int larger = 0;

        for (int i = 0; i < n; i++) {
            if (smaller == 0 && bills[i] > 5) {
                return false;
            }
            if (bills[i] == 5) {
               smaller++;
            }
            if (bills[i] == 10 && smaller > 0) {
                smaller--;
                larger++;
            }
            if (bills[i] == 20) {
                if (smaller > 0 && larger > 0) {
                    smaller--;
                    larger--;
                }
                else if (smaller >= 3 && larger == 0) {
                    smaller = smaller - 3;
                }
                else {
                    return false;
                }
                
            }
        }
        return true;
    }
}