package pl.mbzdon.taskscheduler.model;

import java.util.Objects;
import java.util.UUID;

public record TaskId(UUID value) {

    private static final UuidV7Generator GENERATOR = new UuidV7Generator();

    public TaskId {
        Objects.requireNonNull(value);
    }

    public static TaskId random() {
        return new TaskId(GENERATOR.generateV7());
    }

    public static TaskId of(String value) {
        return new TaskId(UUID.fromString(value));
    }

    @Override
    public String toString() {
        return value.toString();
    }
}
