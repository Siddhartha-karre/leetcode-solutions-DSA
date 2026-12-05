class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder();
        
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            
            if (sb.length() > 0) {
                int diff = Math.abs(sb.charAt(sb.length() - 1) - ch);
                if (diff == 1 || diff == 25) {
                    sb.deleteCharAt(sb.length() - 1);
                    continue;
                }
            }
            
            sb.append(ch);
        }
        
        return sb.toString();
    }
}