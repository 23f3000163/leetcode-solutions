class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String, Integer> map = new HashMap<>();
        for (String string : arr) {
            map.put(string, map.getOrDefault(string, 0) + 1);
        }

        int time = 0;
        String ans = "";
        for (String str : arr) {
            int value = map.get(str);

            if (value == 1 && time != k) {
                time++;
            }
            if (value == 1 && time == k) {
                ans = str;
                break;
            }
        }
        return ans;
    }
}