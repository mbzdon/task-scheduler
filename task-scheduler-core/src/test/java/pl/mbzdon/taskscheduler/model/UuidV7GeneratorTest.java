package pl.mbzdon.taskscheduler.model;

import org.junit.jupiter.api.Test;

import java.security.SecureRandom;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class UuidV7GeneratorTest {

    private static final long TIMESTAMP = 1_700_000_000_000L;

    private final Clock clock = Clock.fixed(Instant.ofEpochMilli(TIMESTAMP), ZoneOffset.UTC);
    private final UuidV7Generator generator = new UuidV7Generator(clock, new SecureRandom());

    @Test
    void shouldGenerateVersion7Uuid() {
        UUID uuid = generator.generateV7();

        assertThat(uuid.version()).isEqualTo(7);
    }

    @Test
    void shouldPlaceTimestampInFirst48Bits() {
        UUID uuid = generator.generateV7();

        long extractedTimestamp = uuid.getMostSignificantBits() >>> 16;

        assertThat(extractedTimestamp).isEqualTo(TIMESTAMP);
    }

    @Test
    void shouldGenerateVariant2Uuid() {
        UUID uuid = generator.generateV7();

        assertThat(uuid.variant()).isEqualTo(2);
    }

    @Test
    void shouldGenerateDifferentUuidsWhenCalledAtTheSameTime() {
        UUID first = generator.generateV7();
        UUID second = generator.generateV7();

        assertThat(first).isNotEqualTo(second);
    }

    @Test
    void shouldGenerateGreaterUuidWhenCreatedLater() {
        UUID first = generator.generateV7();
        Clock laterClock = Clock.fixed(Instant.ofEpochMilli(TIMESTAMP + 1), ZoneOffset.UTC);
        UuidV7Generator laterGenerator = new UuidV7Generator(laterClock, new SecureRandom());

        UUID second = laterGenerator.generateV7();

        assertThat(first.toString()).isLessThan(second.toString());
    }

    @Test
    void shouldThrowNullPointerWhenClockIsNull() {
        assertThatThrownBy(() -> new UuidV7Generator(null, new SecureRandom()))
            .isInstanceOf(NullPointerException.class);
    }

    @Test
    void shouldThrowNullPointerWhenGeneratorIsNull() {
        assertThatThrownBy(() -> new UuidV7Generator(clock, null))
            .isInstanceOf(NullPointerException.class);
    }

}
