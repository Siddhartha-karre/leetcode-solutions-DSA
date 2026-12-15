class Solution {
    public String replaceDigits(String s) {
        char[] ch = s.toCharArray();

        for(int i=0; i<ch.length; i++){
            if(i%2==1){
                ch[i] = (char)(ch[i-1]+ch[i]-'0');
            }
        }

        return new String(ch);

    }
}