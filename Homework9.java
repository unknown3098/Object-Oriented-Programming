import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Scanner;

public class Homework9 {
    public static void main(String[] args) {
        HashMap<String, String> accounts = new HashMap<>();

        try {
            Scanner fileScanner = new Scanner(new File("db.txt"));
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine().trim();
                if (line.length() > 0) {
                    String[] parts = line.split("[\\s,]+");
                    if (parts.length >= 2) {
                        accounts.put(parts[0].trim(), parts[1].trim());
                    }
                }
            }
            fileScanner.close();
        } catch (FileNotFoundException e) {
            System.out.println("db.txt 파일을 찾을 수 없습니다.");
            return;
        }

        Scanner sc = new Scanner(System.in);
        boolean loggedIn = false;

        while (!loggedIn) {
            System.out.println("id와 password를 입력해주세요.");
            System.out.print("id : ");
            String id = sc.nextLine().trim();

            if (!accounts.containsKey(id)) {
                System.out.println("입력하신 id는 존재하지 않습니다. 다시 입력해주세요.");
                System.out.println();
            } else {
                System.out.print("password : ");
                String password = sc.nextLine().trim();

                if (accounts.get(id).equals(password)) {
                    System.out.println("id와 비밀번호가 일치합니다.");
                    loggedIn = true;
                } else {
                    System.out.println("비밀번호가 일치하지 않습니다. 다시 입력해주세요.");
                    System.out.println();
                }
            }
        }

        sc.close();
    }
}
