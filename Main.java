import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Scanner;

public class Main {

    // проверяет, начинается ли файл с нужных байтов
    static boolean startsWith(byte[] head, int count, int... sign) {
        if (count < sign.length) {
            return false;
        }
        for (int i = 0; i < sign.length; i++) {
            if ((head[i] & 0xFF) != sign[i]) {
                return false;
            }
        }
        return true;
    }

    static String getType(String path) {
        byte[] head = new byte[12];
        int count;
        try (InputStream in = new FileInputStream(path)) {
            count = in.readNBytes(head, 0, 12);
        } catch (IOException e) {
            return "ошибка чтения (" + e.getMessage() + ")";
        }

        if (count == 0) {
            return "пустой файл";
        }
        if (startsWith(head, count, 0xFF, 0xD8, 0xFF)) {
            return "jpg";
        }
        if (startsWith(head, count, 0x89, 0x50, 0x4E, 0x47, 0x0D, 0x0A, 0x1A, 0x0A)) {
            return "png";
        }
        if (startsWith(head, count, 0x47, 0x49, 0x46, 0x38)) {
            return "gif";
        }
        if (startsWith(head, count, 0x52, 0x49, 0x46, 0x46)) {
            return "webp";
        }
        // mp3 бывает с тегом ID3 или сразу с аудио-кадром
        if (startsWith(head, count, 0x49, 0x44, 0x33)
                || startsWith(head, count, 0xFF, 0xFB)
                || startsWith(head, count, 0xFF, 0xF3)
                || startsWith(head, count, 0xFF, 0xF2)) {
            return "mp3";
        }
        return "неизвестно";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        for (int i = 1; i <= 2; i++) {
            System.out.println("Введите путь к файлу " + i + ":");
            String path = sc.nextLine().trim().replace("\"", "");
            System.out.println("Тип файла: " + getType(path));
        }
    }
}
