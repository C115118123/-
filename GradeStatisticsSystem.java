import java.util.ArrayList;
import java.util.Scanner;

public class GradeStatisticsSystem {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> names = new ArrayList<>();
        ArrayList<Double> scores = new ArrayList<>();

        System.out.println("=== 學生成績統計與分析系統 ===");
        System.out.print("請輸入學生人數：");
        
        int count = getValidInt(scanner);
        while (count <= 0) {
            System.out.print("人數必須大於 0，請重新輸入：");
            count = getValidInt(scanner);
        }

        // 1. 輸入學生姓名與成績
        for (int i = 0; i < count; i++) {
            System.out.print("請輸入第 " + (i + 1) + " 位學生姓名：");
            String name = scanner.next();
            names.add(name);

            System.out.print("請輸入 " + name + " 的成績 (0~100)：");
            double score = getValidScore(scanner);
            scores.add(score);
        }

        // 2. 進行統計運算並輸出結果
        printStatistics(names, scores);
        scanner.close();
    }

    // 驗證整數輸入（防呆機制）
    public static int getValidInt(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            System.out.print("輸入格式錯誤，請輸入整數：");
            scanner.next();
        }
        return scanner.nextInt();
    }

    // 驗證成績範圍 0~100（防呆機制）
    public static double getValidScore(Scanner scanner) {
        while (true) {
            if (scanner.hasNextDouble()) {
                double score = scanner.nextDouble();
                if (score >= 0 && score <= 100) {
                    return score;
                } else {
                    System.out.print("成績必須介於 0 到 100 之間，請重新輸入：");
                }
            } else {
                System.out.print("輸入格式錯誤，請輸入數字：");
                scanner.next();
            }
        }
    }

    // 計算並輸出統計報告
    public static void printStatistics(ArrayList<String> names, ArrayList<Double> scores) {
        double sum = 0;
        double max = scores.get(0);
        double min = scores.get(0);
        String topStudent = names.get(0);
        int passCount = 0;

        System.out.println("\n--- 成績明細 ---");
        for (int i = 0; i < scores.size(); i++) {
            double currentScore = scores.get(i);
            String currentName = names.get(i);
            String status = (currentScore >= 60) ? "及格" : "不及格";

            System.out.printf("%s：%.1f 分 (%s)%n", currentName, currentScore, status);

            sum += currentScore;
            if (currentScore > max) {
                max = currentScore;
                topStudent = currentName;
            }
            if (currentScore < min) {
                min = currentScore;
            }
            if (currentScore >= 60) {
                passCount++;
            }
        }

        double average = sum / scores.size();
        double passRate = ((double) passCount / scores.size()) * 100;

        System.out.println("\n--- 全班統計分析 ---");
        System.out.printf("全班總分：%.1f 分%n", sum);
        System.out.printf("全班平均：%.2f 分%n", average);
        System.out.printf("最高分：%.1f 分（%s）%n", max, topStudent);
        System.out.printf("最低分：%.1f 分%n", min);
        System.out.printf("及格人數：%d / %d 人（及格率：%.1f%%）%n", passCount, scores.size(), passRate);
    }
}