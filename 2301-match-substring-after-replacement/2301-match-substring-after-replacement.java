class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        if (s.contains(sub))
            return true;
        int n = s.length(), len = sub.length();
        boolean[][] canMap = new boolean[128][128];
        for (char[] map : mappings)
            canMap[map[0]][map[1]] = true;
        for (int i = 0; i < n - len + 1; i++) {
            boolean match = true;
            for (int j = i; j < i + len; j++) {
                char sChar = s.charAt(j), subChar = sub.charAt(j - i);
                if(sChar != subChar && !canMap[subChar][sChar]){
                    match = false;
                    break;
                }
            }
            if(match) return true;
        }
        return false;
    }
}