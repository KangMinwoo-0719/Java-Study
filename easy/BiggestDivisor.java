import java.util.Scanner;

public class BiggestDivisor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int divisor = 0;
        // 1 ~ num - 1 범위 반복
        for(int i = 1; i < num; i++){
            
            // 약수인 경우 새로 갱신
            if (num % i == 0){
                divisor = i;
            }
        }
        // 최대 진약수 출력
        System.out.println("가장 큰 진약수: " + divisor);
        sc.close();
    }
}
