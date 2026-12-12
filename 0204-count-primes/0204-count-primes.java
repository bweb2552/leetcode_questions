class Solution {
    public int countPrimes(int n) {
        if(n<=2)return 0;
        boolean[] sieves=new boolean[n];
        for(int index=0;index<n;index++)
                  sieves[index]=true;
            sieves[0]=false;sieves[1]=false;
            for(int index=2;index*index<n;index++){
                if(sieves[index]){
                    for(int jack=index*index;jack<n;jack+=index)sieves[jack]=false;

                }
            }
            int count=0;
            for(int index=2;index<n;index++){
                if(sieves[index])count++;
            }
            return count;    
            }
             
    }