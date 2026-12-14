package com.example.task04;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.Objects;

/**
 * Обработчик сообщений, записывающий логи в указанный файл в режиме дозаписи.
 */
public class FileHandler implements MessageHandler {

    private final Path filePath;

    /**
     * Создаёт файловый обработчик по строковому пути к файлу.
     *
     * @param filePath путь к файлу логов
     * @throws NullPointerException если {@code filePath} равен {@code null}
     */
    public FileHandler(String filePath) {
        this(Paths.get(Objects.requireNonNull(filePath, "Путь к файлу не может быть null")));
    }

    /**
     * Создаёт файловый обработчик по объекту {@link Path}.
     *
     * @param filePath путь к файлу логов
     * @throws NullPointerException если {@code filePath} равен {@code null}
     */
    public FileHandler(Path filePath) {
        this.filePath = Objects.requireNonNull(filePath, "Путь к файлу не может быть null");
    }

    /**
     * Возвращает путь к целевому файлу логов.
     *
     * @return путь к файлу
     */
    public Path getFilePath() {
        return filePath;
    }

    /**
     * Записывает сообщение в целевой файл.
     *
     * @param message отформатированное сообщение логгера
     * @throws UncheckedIOException при ошибке ввода-вывода во время записи в файл
     */
    @Override
    public void handle(String message) {
        writeToFile(filePath, message);
    }

    /**
     * Выполняет потокобезопасную дозапись строки в указанный файл, создавая родительские директории при необходимости.
     *
     * @param targetPath путь к файлу для записи
     * @param message    текст сообщения
     * @throws UncheckedIOException при ошибке ввода-вывода
     */
    protected void writeToFile(Path targetPath, String message) {
        try {
            Path parent = targetPath.getParent();
            if (parent != null) {
                Files.createDirectories(parent);
            }
            try (BufferedWriter writer = Files.newBufferedWriter(
                    targetPath,
                    StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE,//создать файл, если его нет
                    StandardOpenOption.APPEND)) {//дописывать текст в конец
                writer.write(message);
                writer.newLine();
                //writer.close() вызывается неявно при закрытии блока try-with-resources (даже если внутри упало исключение)
            }
        } catch (IOException e) {
            throw new UncheckedIOException("Ошибка записи лога в файл: " + targetPath, e);
        }
    }
}