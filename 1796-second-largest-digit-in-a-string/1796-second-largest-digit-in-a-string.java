class Solution {
    public int secondHighest(String s) {

        TreeSet<Integer> set = new TreeSet<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (Character.isDigit(ch)) {
                set.add(ch - '0');
            }
        }
        ArrayList<Integer> arr = new ArrayList<>(set);
        int n = arr.size();
        if (n < 2) {
            return -1;
        }
        else {
            return arr.get(n - 2);
        }
    }
}