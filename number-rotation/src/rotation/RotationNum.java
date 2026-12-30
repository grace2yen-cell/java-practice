package rotation;

import java.util.Scanner;  // 사용자 입력을 위한 Scanner 클래스 import

public class RotationNum {
    protected char[][][] nArr;  // 3개의 숫자 배열, 자식 클래스 접근 가능
    protected Scanner scanner;  // Main에서 전달받아 함께 사용하는 Scanner

    public RotationNum(char[][][] arr, Scanner scanner) {  // 생성자: 3차원 배열과 Scanner를 받아 초기화
        this.nArr = arr;
        this.scanner = scanner;
    }

    public void displayNum(char[][] num) {  // 선택한 숫자를 화면에 출력하는 메서드
        for (char[] row : num) {  // 각 행에 대해 반복
            for (char c : row) {  // 행의 각 문자에 대해 반복
                System.out.print(c + " ");  // 문자와 공백 출력
            }
            System.out.println();  // 줄 바꿈
        }
    }

    protected void displaySelectedNum(char[][] selectedNum) {  // 선택한 숫자 출력 메서드
        System.out.println("선택한 숫자:");
        displayNum(selectedNum);  // displayNum 메서드 호출
        System.out.println();
    }

    public char[][] rotateNum(char[][] num, int degree) {  // 입력된 숫자 배열을 주어진 각도로 회전시키는 메서드
        int n = num.length;  // 입력 배열의 크기 (여기서는 5x5)
        char[][] rotated = new char[n][n];  // 회전 결과를 저장할 새 배열, 크기는 입력 배열과 동일

        for (int i = 0; i < n; i++) {  // 행 인덱스 (원본 배열의 y 좌표)
            for (int j = 0; j < n; j++) {  // 열 인덱스 (원본 배열의 x 좌표)
                switch (degree) {  // 회전 각도에 따라 다른 처리
                    case 90:  // 90도 시계 방향 회전
                        // (i, j) -> (j, n-1-i): 원본의 행이 새 배열의 역순 열이 되고, 원본의 열은 새 배열의 행이 됨
                        rotated[j][n - 1 - i] = num[i][j];
                        break;
                    case 180:  // 180도 회전
                        // (i, j) -> (n-1-i, n-1-j): 원본의 행과 열 모두 새 배열에서 역순이 됨
                        rotated[n - 1 - i][n - 1 - j] = num[i][j];
                        break;
                    case 270:  // 270도 시계 방향 회전 (또는 90도 반시계 방향)
                        // (i, j) -> (n-1-j, i): 원본의 행이 새 배열의 열이 되고, 원본의 열은 새 배열의 역순 행이 됨
                        rotated[n - 1 - j][i] = num[i][j];
                        break;
                }
            }
        }
        return rotated;  // 회전된 배열 반환
    }

    public void processRotation(char[][] selectedNum) {  // 회전 처리 총괄 메서드
        System.out.print("회전각도(90/180/270) : ");  // 회전 각도 요청
        int degree = scanner.hasNextInt() ? scanner.nextInt() : -1;  // 각도 입력 받기 (숫자가 아니면 -1)

        if (degree != 90 && degree != 180 && degree != 270) {  // 각도 유효성 검사
            System.out.println("잘못된 입력입니다.");  // 오류 메시지 출력
            return;  // 메서드 종료
        }

        displaySelectedNum(selectedNum);  // 선택한 숫자 출력

        char[][] rotatedNum = rotateNum(selectedNum, degree);  // 숫자 회전
        System.out.println(degree + "도 회전 후");
        displayNum(rotatedNum);  // 회전 결과 출력
    }
}