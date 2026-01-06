package com.kuspanova.hard;

import java.io.*;

public class Main {

    static class TraceableBufferedReader extends BufferedReader {
        private String name;

        public TraceableBufferedReader(Reader in, String name) {
            super(in);
            this.name = name;
            System.out.println(name + ": СОЗДАН");
        }

        @Override
        public String readLine() throws IOException {
            String line = super.readLine();
            if (line != null) {
                System.out.println(name + ": прочитал строку: " + line);
            }
            return line;
        }

        @Override
        public void close() throws IOException {
            System.out.println(name + ": ВЫЗВАН close()");
            super.close();
            System.out.println(name + ": ЗАКРЫТ успешно");
        }
    }

    public static void main(String[] args) throws IOException {
        File tempFile = File.createTempFile("trywithresources", ".txt");
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))) {
            writer.write("Первая строка\n");
            writer.write("Вторая строка\n");
            writer.write("Третья строка\n");
            writer.write("Четвертая строка\n");
        }

        System.out.println("=== ЭКСПЕРИМЕНТ С TRY-WITH-RESOURCES ===\n");

        System.out.println("1. Открываем файл в try-with-resources:");
        try (TraceableBufferedReader reader = new TraceableBufferedReader(
                new FileReader(tempFile), "МойReader")) {
            System.out.println("\n2. Начинаем чтение:");
            String line;
            int count = 0;
            while ((line = reader.readLine()) != null) {
                count++;
                if (count == 2) {
                    System.out.println("\n3. ВНИМАНИЕ: Выбрасываю исключение на строке " + count + "!");
                    throw new IOException("ИСКУССТВЕННАЯ ОШИБКА: Сбой на строке " + count);
                }
                System.out.println("   Обработано строк: " + count);
            }
        } catch (IOException e) {
            System.out.println("\n4. Поймано исключение: " + e.getMessage());
        }
        System.out.println("\n5. Программа продолжает работу после try-catch");

        System.out.println("\n6. Пробуем открыть файл снова:");
        try (TraceableBufferedReader reader2 = new TraceableBufferedReader(
                new FileReader(tempFile), "ВторойReader")) {
            System.out.println("УСПЕХ: Файл снова открылся!");
            System.out.println("Значит, первый reader корректно закрылся.");
        }
        tempFile.delete();
    }
}