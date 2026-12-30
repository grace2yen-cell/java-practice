package rotation;

import java.util.Scanner;  // 사용자 입력을 위한 Scanner 클래스 import

public class SymmetryNum extends RotationNum {  // RotationNum 클래스 상속
    public SymmetryNum(char[][][] arr, Scanner scanner) {  // 생성자: 부모 생성자 호출
        super(arr, scanner);
    }

    public char[][] symmetryNum(char[][] num, int type) {  // 입력된 숫자 배열을 행과 열을 바꾸는 방식으로 대칭시키는 메서드
        int n = num.length;  // 입력 배열의 크기 (여기서는 5x5)
        char[][] symmetry = new char[n][n];  // 대칭 결과를 저장할 새 배열, 크기는 입력 배열과 동일

        for (int i = 0; i < n; i++) {  // 행 인덱스 (원본 배열의 y 좌표)
            for (int j = 0; j < n; j++) {  // 열 인덱스 (원본 배열의 x 좌표)
                if (type == 1) {  // 좌우 대칭
                    symmetry[i][n - 1 - j] = num[i][j]; 
                    // (i, j) -> (i, n-1-j): 행(i)은 그대로, 열(j)은 새 배열에서 역순(n-1-j)이 됨
                } else if (type == 2) {  // 상하 대칭
                    // (i, j) -> (n-1-i, j): 행(i)은 새 배열에서 역순(n-1-i)이 되고, 열(j)은 그대로
                    symmetry[n - 1 - i][j] = num[i][j];
                }
            }
        }
        return symmetry;  // 대칭된 배열 반환
    }

    public void processSymmetry(char[][] selectedNum) {  // 회전/대칭 처리 총괄 메서드
        System.out.print("회전(r)/대칭(s) : ");  // 회전 또는 대칭 선택 요청
        String choice = scanner.next();  // 선택 입력 받기

        if (choice.equals("r")) {  // 회전 선택 시
            super.processRotation(selectedNum);  // 부모 클래스의 회전 메서드 호출
        } else if (choice.equals("s")) {  // 대칭 선택 시
            System.out.print("좌우(1)/상하(2) : ");  // 대칭 유형 요청
            int type = scanner.hasNextInt() ? scanner.nextInt() : -1;  // 유형 입력 받기 (숫자가 아니면 -1)

            if (type != 1 && type != 2) {  // 유형 유효성 검사
                System.out.println("잘못된 입력입니다.");  // 오류 메시지 출력
                return;  // 메서드 종료
            }

            displaySelectedNum(selectedNum);  // 선택한 숫자 출력 (부모 메서드)

            char[][] symmetryNum = symmetryNum(selectedNum, type);  // 숫자 대칭
            System.out.println((type == 1 ? "좌우" : "상하") + " 대칭 후");
            displayNum(symmetryNum);  // 대칭 결과 출력 (부모 메서드)
        } else {
            System.out.println("잘못된 입력입니다.");  // 유효하지 않은 선택 시 오류 메시지
        }
    }
}