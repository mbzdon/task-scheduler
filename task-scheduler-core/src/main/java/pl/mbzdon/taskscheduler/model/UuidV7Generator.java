package pl.mbzdon.taskscheduler.model;

import java.security.SecureRandom;
import java.time.Clock;
import java.util.Objects;
import java.util.UUID;
import java.util.random.RandomGenerator;

public final class UuidV7Generator {

    private final Clock clock;
    private final RandomGenerator randomGenerator;

    public UuidV7Generator(Clock clock, RandomGenerator randomGenerator) {
        this.clock = Objects.requireNonNull(clock);
        this.randomGenerator = Objects.requireNonNull(randomGenerator);
    }

    public UuidV7Generator() {
        this(Clock.systemUTC(), new SecureRandom());
    }

    public UUID generateV7() {
        return new UUID(mostSigBits(), leastSigBits());
    }

    private long mostSigBits() {
        long timestamp = clock.millis() << 16;
        long version = 7L << 12;
        long random = randomGenerator.nextLong() & 0xFFFL;
        return timestamp | version | random;
    }

    private long leastSigBits() {
        long lsb = randomGenerator.nextLong();
        lsb = lsb & 0x3FFFFFFFFFFFFFFFL;
        return lsb | 0x8000000000000000L;
    }
}
