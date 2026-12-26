class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] ans = new boolean[101];

        for (int bulb : bulbs) {
            if (ans[bulb] == false) {
                ans[bulb] = true;
            }
            else if (ans[bulb] == true) {
                ans[bulb] = false;
            }
        }
        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < 101; i++) {
            if (ans[i] == true) {
                result.add(i);
            }
        }
        return result;
    }
}