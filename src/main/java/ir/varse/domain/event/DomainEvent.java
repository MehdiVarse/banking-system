package ir.varse.domain.event;

import java.time.Instant;

public interface DomainEvent {

    Instant occurredAt();
}