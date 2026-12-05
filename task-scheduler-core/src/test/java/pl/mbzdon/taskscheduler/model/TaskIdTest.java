package pl.mbzdon.taskscheduler.model;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class TaskIdTest {

    @Test
    void shouldThrowNullPointerWhenValueIsNull() {
        assertThatThrownBy(() -> new TaskId(null)).isInstanceOf(NullPointerException.class);
    }

    @Test
    void shouldGenerateUuidV7() {
        TaskId random = TaskId.random();

        assertThat(random.value().version()).isEqualTo(7);
    }

    @Test
    void shouldGenerateTwoDifferentIdsForTwoCalls() {
        TaskId first = TaskId.random();
        TaskId second = TaskId.random();

        assertThat(first).isNotEqualTo(second);
    }

    @Test
    void shouldConvertToTheSameIdFromString() {
        TaskId random = TaskId.random();

        assertThat(TaskId.of(random.toString())).isEqualTo(random);
    }

    @Test
    void shouldThrowIllegalArgumentExceptionWhenIncorrectString() {
        assertThatThrownBy(() -> TaskId.of("not-uuid"))
            .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void shouldThrowNullPointerWhenStringIsNull() {
        assertThatThrownBy(() -> TaskId.of(null))
            .isInstanceOf(NullPointerException.class);
    }
}
