class Solution {
    public int minimumBuckets(String hamsters) {
        int n=hamsters.length();
        int bucket=0;
        int prevBucket=-1;
        for(int i=0;i<n;i++){
            if(hamsters.charAt(i)=='H'){
                if(i>0 && prevBucket==i-1)continue;
                if(i+1<n && hamsters.charAt(i+1)=='.'){
                    prevBucket=i+1;
                    bucket++;
                }
                else if(i-1>=0 && hamsters.charAt(i-1)=='.'){
                    prevBucket=i-1;
                    bucket++;
                }
                else{
                    return -1;
                }
            }
            
        }
        return bucket;
    }
}