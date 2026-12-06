import java.util.Scanner;

public class Streak {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int prev = Integer.MIN_VALUE;
        int streak = 0;
        
        // streak이 3이 될 때 까지 반복
        while ( streak < 3 ) {

            // 정수 입력받기
            int x = sc.nextInt();

            // 입력받은 정수가 prev와 같은 경우 streak + 1
            if ( x == prev ) {
                streak += 1;
            }

            // 다른 경우 streak = 1, prev = x
            else {
                streak = 1;
                prev = x;
            }
        }

        // "종료" 출력하기
        System.out.println("종료");
        sc.close();
    }
}