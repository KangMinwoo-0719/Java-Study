import java.util.Scanner;

public class IsPrime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        sc.close();
        boolean isPrime = true;
        
        // 2부터 num 미만 범위까지 순회
        for(int i = 2; i < num; i++){

            // 약수 존재 시 소수 아님
            if (num % i == 0){
                isPrime = false;
            }
        }

        // 소수인 경우 "소수" 출력
        if(isPrime){
            System.out.println("소수");
        }
        // 소수가 아닌 경우 "소수 아님" 출력
        else{
            System.out.println("소수 아님");
        }    
    }
}
