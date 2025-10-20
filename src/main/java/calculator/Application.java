package calculator;

import camp.nextstep.edu.missionutils.Console;

import java.util.regex.Pattern;

public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");

        String input = Console.readLine();

        String delim = extractDelimiter(input);

        System.out.println(delim);




    }

    public static String extractDelimiter(String input){
        String delimiter = ",|:";
        // delimiter 기준 //와 \n 사이의 문자열을 하나의 구분자로 생각
        // 길이가 1이상이어도 하나의 구분자로 생각하고 구현
        // //":"":!@\\n 이면 ":"":!@이 구분자

        if(input.startsWith("//")){
            int indexOfNewLine = input.indexOf("\n");
            if(indexOfNewLine == -1){
                throw new IllegalArgumentException("//로 시작할 경우 \\n이 있어야 합니다.");
            }

            String customDelimiter = input.substring(2,indexOfNewLine);

            if(customDelimiter.isEmpty()){
                throw new IllegalArgumentException("//와 \\n 사이에는 구분자가 있어야 합니다.");
            }

            return Pattern.quote(customDelimiter);
        }

        return delimiter;
    }
}
