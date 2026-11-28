class Solution {
    public boolean lemonadeChange(int[] bills) {
        int n = bills.length;
        int smaller = 0;
        int larger = 0;

        for (int i = 0; i < n; i++) {
            if (bills[i] == 5) {
               smaller++;
            }
            else if (bills[i] == 10) {
                if (smaller == 0) {
                    return false;
                }
                smaller--;
                larger++;
            }
            else {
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