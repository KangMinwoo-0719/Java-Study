import java.util.Scanner;

public class PerfectNum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = 0;

        // 1 ~ n - 1 범위 반복
        for ( int i = 1; i < n; i++){

            // 약수인 경우 sum 변수에 누적
            if (n % i == 0) {
                sum += i;
            }
        }
        // 총 누적 합이 n과 같은 경우 "완전수" 출력
        if ( sum == n ) {
            System.out.println("완전수");
        }
        
        // 아닌 경우 "완전수 아님" 출력
        else {
            System.out.println("완전수 아님");
        }
        sc.close();
    }
}
