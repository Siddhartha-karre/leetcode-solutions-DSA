class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        int count = 0;
        for(char ch: s.toCharArray()){
            if(freq[ch-'a'] == 0) count++;
            freq[ch-'a']+=1;
        }

        if(count<=k) return 0;

        Arrays.sort(freq);
        int remove = 0;

        for(int i = 26-count; i<26-k; i++){
            remove+=freq[i];
        }

        return remove;
        
    }
}