class Solution {
    public int countPrimes(int n) {
        Boolean[] prime = new Boolean[n];
        for(int i=2;i<n;i++)
            prime[i]=true;
        //sieve logic()
        for(int i=2;i*i<n;i++){
            if(prime[i]){
                for(int j=i*i;j<n;j+=i){
                    prime[j]=false;
                }
            }
        }
        int c=0;
        for(int i=2;i<n;i++){
            if(prime[i]) c++;

        }   
        return c; 

    }
}