import java.util.Scanner;
class Solution {
    public boolean isPalindrome(int x) {
        
        
        int x1=x;
        int rev=0;
        while (x1>0){
            rev=rev*10 +(x1%10);
            x1/=10;
        }
        if(rev==x){
            return true;
        }
        else{
            return false;
        }
        

        
    }
    public  void main(String[] args){
        int x;
        Scanner sc=new Scanner(System.in);

        x=sc.nextInt();
        isPalindrome(x);

    } 
}