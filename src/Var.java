public class Var {
    static void main() {
        //변수란? 하나의 값을 저장하기 위한 공간
        // 1. 저장 공간 만들기 -> EX) int age; int -> 정수
        // 2. 쓰기 - ( W ) -> EX) age = 10;
        // 3. 읽기 - ( R ) ->EX) System.out.print(age); age의 값을 출력한다. <- 10을 읽어서
        // ======= 변수의 값 변경 하기 =======
        int age;
        age = 10;
        age = age + 1;
        System.out.println(age);
        // int age; 변수 선언 -> age = 10; 여기서 10을 저장함
        // age = age + 1; 뒤에서 먼저 계산이 되고 11 -> age 이 됨. 이 결과가 age에 저장이 됨

        // ===== 두 변수의 값 교환 =====
        // int x = 10; ->이 문장은 int x; x = 10;
        // 이 문장이 한 문장으로 합쳐진거임 -> 변수 x를 선언하고 거기에 10 저장 한거임
        // int y = 20;
        // 두 변수를 교환하기 위해서는
        // 빈컵 역활을 해주는 새로운 변수가 필요함 -> tmp   int tmp
        // tmp = x;
        // x= y;
        // y = tmp;


    }
}
