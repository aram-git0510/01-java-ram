package hw01;

import java.util.Scanner;

// [문제 1] 카페 음료 주문 계산기
public class CafeOrderSolve {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int menu, num, price, sum = 0;
        do{
            System.out.println("1. 아메리카노(3000) | 2. 카페라떼(3500) | 3. 바닐라라떼(4000) | 0. 주문 종료");
            System.out.print("메뉴 번호 입력: ");

            menu = scanner.nextInt();

            switch (menu){
                case 1:
                    price = 3000;
                    break;
                case 2:
                    price = 3500;
                    break;
                case 3:
                    price = 4000;
                    break;
                case 0:
                    continue;
                default:
                    System.out.println("잘못된 메뉴 번호입니다.");
                    continue;
            }
            System.out.print("수량 입력: ");
            num = scanner.nextInt();

            if(num<1){
                System.out.println("수량은 1개 이상 입력해 주세요.");
                continue;
            }
            sum += price * num;

        }while(menu != 0);

        if(sum >= 15000){
            int discount = (int)(sum * 0.1);
            int lastPrice = sum - discount;
            System.out.println("총 주문 금액: " + sum + "원");
            System.out.println("할인 금액: " + discount + "원");
            System.out.println("최종 결제 금액: " + lastPrice + "원");
        }else{
            System.out.println("총 주문 금액: " + sum + "원");
            System.out.println("할인 금액: 0원");
            System.out.println("최종 결제 금액: " + sum + "원");
        }
    }
}
