import java.util.Scanner;

public class PosNegSum{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int posSum = 0;
        int negAbsSum = 0;

        // num 범위 반복
        for ( int i = 0; i < num; i++ ) {

            // 정수 입력받기
            int value = sc.nextInt();

            // 양수인 경우 양수 합 누적
            if (value > 0) {
                posSum += value;
            }

            // 음수인 경우 절대값 누적
            else {
                negAbsSum += Math.abs(value);
            }
        }
        // 양수, 음수 절대값 누적값 출력
        System.out.println("양수 합: " + posSum);
        System.out.println("음수의 절댓값 합: " + negAbsSum);
        sc.close();
    }
}