package rotation;

import java.util.Scanner;  // 사용자 입력을 위한 Scanner 클래스 import

public class Main {
    public static void main(String[] args) {
        char[][][] nArr = {  // 3개의 숫자를 3차원 배열로 표현
            {  // 숫자 1 - 5x5 배열
                {' ', ' ', ' ', ' ', '■'},
                {' ', ' ', ' ', ' ', '■'},
                {' ', ' ', ' ', ' ', '■'},
                {' ', ' ', ' ', ' ', '■'},
                {' ', ' ', ' ', ' ', '■'}
            },
            {  // 숫자 2 - 5x5 배열
                {' ', '■', '■', '■', '■'},
                {' ', ' ', ' ', ' ', '■'},
                {' ', '■', '■', '■', '■'},
                {' ', '■', ' ', ' ', ' '},
                {' ', '■', '■', '■', '■'}
            },
            {  // 숫자 3 - 5x5 배열
                {' ', '■', '■', '■', '■'},
                {' ', ' ', ' ', ' ', '■'},
                {' ', '■', '■', '■', '■'},
                {' ', ' ', ' ', ' ', '■'},
                {' ', '■', '■', '■', '■'}
            }
        };

        Scanner scanner = new Scanner(System.in);  // 사용자 입력을 위한 Scanner 객체 생성
        System.out.print("원하는 숫자(1~3): ");  // 사용자에게 숫자 선택 요청
        int numChoice = scanner.hasNextInt() ? scanner.nextInt() : -1;  // 정수로 입력받음, 숫자가 아니면 -1로 처리해 아래 검증에서 걸러냄

        if (numChoice < 1 || numChoice > 3) {  // 입력값 검증: 1부터 3 사이의 값인지 확인
            System.out.println("잘못된 입력입니다.");  // 오류 메시지 출력
            return;  // 프로그램 종료
        }

        char[][] selectedNum = nArr[numChoice - 1];  // 선택한 숫자를 배열에서 가져옴(ex. 1은 0인덱스를 가져와야함 -> numChoice - 1인 이유)
        
        SymmetryNum sNum = new SymmetryNum(nArr, scanner);  // SymmetryNum 객체 생성, 숫자 배열과 Scanner 전달
        sNum.processSymmetry(selectedNum);  // 선택한 숫자에 대해 회전/대칭 처리 시작
    }
}