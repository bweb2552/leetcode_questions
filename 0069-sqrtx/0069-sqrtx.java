class Solution {
    public int mySqrt(int x) {
        if(x==0 || x==1) return x;
        long s=1;
        long e=x;long m=-1;
        while(s<=e){
            m=s+(e-s)/2;
            if(m*m==x) return (int) m;
            if(m*m<x) s=m+1;
            else e=m-1;
        }
        return (int) e;
    }
}