import java.util.Scanner;

public class BestZero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int best = 0;
        // n 범위 반복
        for (int i = 0; i < n; i++) {

            // 정수 입력받기    
            int value = sc.nextInt();

            // 첫 번째 정수는 무조건 best(0에 가까운 정수) 값
            if (i == 0) {
                best = value;
            }

            // 입력받은 정수가 best보다 작은 경우 갱신
            if (Math.abs(value) < Math.abs(best)) {
                best = value;
            }
        }
        // 0에 가장 가까운 값 best 출력
        System.out.println("0에 가장 가까운 값: " + best);
    }
}
