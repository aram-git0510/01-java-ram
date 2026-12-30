package ch08;

public class ForSolve {
    public static void main(String[] args){
        // 1~100 합계
        int sum = 0;
        for(int i = 1; i <= 100; i++) {
            sum += i;
        }
        System.out.println("1~100 합계: " + sum);

        // 1~100 홀수 합계
        int odd = 0;
        for(int i = 1; i <= 100; i++){
            if(i % 2 == 1){
                odd += i;
            }
        }
        System.out.println(odd);

        // 1~100 짝수 합계
        int even = 0;
        for(int i = 1; i <= 100; i++){
            if(i % 2 == 0){
                even += i;
            }
        }
        System.out.println(even);

    }
}
