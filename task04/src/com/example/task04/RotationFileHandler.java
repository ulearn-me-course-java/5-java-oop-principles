package com.example.task04;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalAdjusters;
import java.util.Objects;

/**
 * Файловый обработчик с автоматической ротацией файлов по заданному временному интервалу.
 */
public class RotationFileHandler extends FileHandler {

    private static final DateTimeFormatter FILE_TIMESTAMP_FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss");

    private final ChronoUnit rotationUnit;

    /**
     * Создаёт обработчик с ротацией файлов по строковому базовому пути.
     *
     * @param baseFilePath базовый путь к файлу (например, {@code "logs/app.log"})
     * @param rotationUnit единица времени для интервала ротации
     * @throws NullPointerException если любой из аргументов равен {@code null}
     */
    public RotationFileHandler(String baseFilePath, ChronoUnit rotationUnit) {
        this(Paths.get(Objects.requireNonNull(baseFilePath, "Базовый путь не может быть null")), rotationUnit);
    }

    /**
     * Создаёт обработчик с ротацией файлов по базовому объекту {@link Path}.
     *
     * @param baseFilePath базовый путь к файлу
     * @param rotationUnit единица времени для интервала ротации
     * @throws NullPointerException если любой из аргументов равен {@code null}
     */
    public RotationFileHandler(Path baseFilePath, ChronoUnit rotationUnit) {
        super(baseFilePath);
        this.rotationUnit = Objects.requireNonNull(rotationUnit, "Интервал ротации не может быть null");
    }

    /**
     * Возвращает единицу времени, определяющую интервал ротации.
     *
     * @return единица времени {@link ChronoUnit}
     */
    public ChronoUnit getRotationUnit() {
        return rotationUnit;
    }

    /**
     * Вычисляет актуальный файл для текущего временного интервала и записывает в него сообщение.
     *
     * @param message отформатированное сообщение логгера
     */
    @Override
    public void handle(String message) {
        Path currentFile = resolveCurrentFilePath(LocalDateTime.now());
        writeToFile(currentFile, message);
    }

    /**
     * Формирует путь к файлу для указанной метки времени с учётом интервала ротации.
     *
     * @param dateTime текущие дата и время
     * @return путь к файлу с добавленной временной меткой
     */
    private Path resolveCurrentFilePath(LocalDateTime dateTime) {
        LocalDateTime truncated = truncateDateTime(dateTime, rotationUnit);
        String timestamp = truncated.format(FILE_TIMESTAMP_FORMATTER);

        Path basePath = getFilePath();
        String fileName = basePath.getFileName().toString();
        int dotIndex = fileName.lastIndexOf('.');

        String rotatedFileName = (dotIndex > 0)
                ? fileName.substring(0, dotIndex) + "_" + timestamp + fileName.substring(dotIndex)
                : fileName + "_" + timestamp;

        Path parent = basePath.getParent();
        return (parent != null) ? parent.resolve(rotatedFileName) : Paths.get(rotatedFileName);
    }

    /**
     * Округляет метку времени вниз до начала заданного интервала {@link ChronoUnit}.
     *
     * @param dateTime исходные дата и время
     * @param unit     единица времени округления
     * @return округлённая метка времени
     * @throws UnsupportedOperationException если единица времени не поддерживается для ротации
     */
    private LocalDateTime truncateDateTime(LocalDateTime dateTime, ChronoUnit unit) {
        switch (unit) {
            case WEEKS:
                return dateTime.toLocalDate()
                        .with(TemporalAdjusters.previousOrSame(java.time.DayOfWeek.MONDAY))
                        .atStartOfDay();
            case MONTHS:
                return dateTime.withDayOfMonth(1).truncatedTo(ChronoUnit.DAYS);
            case YEARS:
                return dateTime.withDayOfYear(1).truncatedTo(ChronoUnit.DAYS);
            default:
                if (unit.getDuration().compareTo(ChronoUnit.DAYS.getDuration()) <= 0) {
                    return dateTime.truncatedTo(unit);
                }
                throw new UnsupportedOperationException("Неподдерживаемая единица ротации: " + unit);
        }
    }
}