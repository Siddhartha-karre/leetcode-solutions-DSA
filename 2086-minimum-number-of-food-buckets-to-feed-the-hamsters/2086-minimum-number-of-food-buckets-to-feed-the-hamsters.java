class Solution {
    public int minimumBuckets(String hamsters) {
        char[] ham = hamsters.toCharArray();
        int n=ham.length, count = 0;
        if (n==1) return (ham[0]=='H')?-1: 0;
        for(int i=0; i<n; i++){
            if(ham[i]=='.' || ham[i]=='F') continue;
            else{
                if(i==0){
                    if(ham[1]=='H') return -1;
                    count++;
                    ham[1]='F';
                    continue;
                }else if(i==n-1){
                    if(ham[n-2]=='H') return -1;
                    else if(ham[n-2]=='F') continue;
                    else{
                        count++;
                        continue;
                    }
                }else{
                    if(ham[i-1] == 'H' && ham[i+1] == 'H') return -1;
                    if(ham[i-1]=='F') continue;
                    if(ham[i+1]=='.'){
                        count++;
                        ham[i+1]='F';
                        continue;
                    }
                    if(ham[i+1]=='H'){
                        count++;
                        ham[i-1]='F';
                    }
                }
            }
        }
        return count;
    }
}