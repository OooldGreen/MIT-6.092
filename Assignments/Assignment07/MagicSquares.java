import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class MagicSquares {
    public static boolean testMagic(String pathName) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader(pathName));

        boolean isMagic = true;
        int lastSum = -1;

        String line;
        while((line = reader.readLine()) != null) {
            
            // 跳过空行
            if(line.trim().isEmpty()) {
                continue;
            }

            String[] chars = line.split("\t");
            int sum = 0;
            for(String ch : chars) {
                if(!ch.isEmpty()) 
                    sum += Integer.parseInt(ch);
            }
            // System.out.println(sum);

            if(lastSum == -1) {
                lastSum = sum;
            } else if (lastSum != sum) {
                isMagic = false;
                break;
            }

        }
        reader.close();
        return isMagic;
    }

    public static void main(String[] args) throws IOException {
        String file1 = "/Users/shiyuchang/Desktop/杂七杂八/1.学习/3. Java/Assignments/Assignment07/Mercury.txt";
        String file2 = "/Users/shiyuchang/Desktop/杂七杂八/1.学习/3. Java/Assignments/Assignment07/Luna.txt";

        System.out.println(testMagic(file1));
        System.out.println(testMagic(file2));
    }
}