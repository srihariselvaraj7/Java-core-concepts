package vinsinfo;
public class primeNum {
    public static void main(String[] args) {
        int n=40;
        for(int i=2;i<=n;i++){
            if(isPrime(i))
                System.out.print(i+" ");
        }
    }

    public static boolean isPrime(int k){
        for(int i=2;i<k;i++){
            if(k%i==0)
                return false;
        }
        return true;
    }
}
