class Solution {
    public boolean isPrefixString(String s, String[] words) {

        String full = "";
        
        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            full = full + word;

            if (full.equals(s)) {
                return true;
            }
            
            if (full.length() > s.length()) {
                return false;
            }
        }
        return false;
    }
}