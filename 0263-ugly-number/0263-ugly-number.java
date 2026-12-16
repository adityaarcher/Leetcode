class Solution {
    public boolean isUgly(int n) {
     if(n<=0){
        return false;
     }
     while(n%2==0){
        n/=2;
     }
      while(n%3==0){
        n/=3;
     }
      while(n%5==0){
        n/=5;
     }
     return n==1 ; // tab tak divide karo jabtak one nahi ata sab while pe try karega agar divide ke baad one aya toh ugly nhi toh kisi or factor ka prime
    }
}