class Solution {
    public boolean rotateString(String s, String goal) {
        if(s.length() != goal.length()) return false;

        String cancat = s+s;

         return cancat.contains(goal);
        
    }
}