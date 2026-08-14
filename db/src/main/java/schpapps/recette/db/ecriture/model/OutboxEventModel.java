package schpapps.recette.db.ecriture.model;

import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.Instant;

@Entity
@Table(name = "OUTBOX_EVENT")
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@ToString
public class OutboxEventModel {

    @Column(name = "OUEV_ID")
    @EqualsAndHashCode.Include
    @Id
    private String id;

    @Column(name = "OUEV_AGGREGATE_TYPE", nullable = false)
    private String aggregateType;

    @Column(name = "OUEV_AGGREGATE_ID", nullable = false)
    private String aggregateId;

    @Column(name = "OUEV_EVENT_TYPE", nullable = false)
    private String eventType;

    @Column(name = "OUEV_PAYLOAD", columnDefinition = "TEXT", nullable = false)
    private String payload;

    @Column(name = "OUEV_OCCURED_ON", nullable = false)
    private Instant occurredOn;

    @Enumerated(EnumType.STRING)
    @Column(name = "OUEV_STATUS", nullable = false)
    private OutboxStatus status;

    public String getId() {
        return id;
    }

    public void setId(final String id) {
        this.id = id;
    }

    public String getAggregateType() {
        return aggregateType;
    }

    public void setAggregateType(final String aggregateType) {
        this.aggregateType = aggregateType;
    }

    public String getAggregateId() {
        return aggregateId;
    }

    public void setAggregateId(final String aggregateId) {
        this.aggregateId = aggregateId;
    }

    public String getEventType() {
        return eventType;
    }

    public void setEventType(final String eventType) {
        this.eventType = eventType;
    }

    public String getPayload() {
        return payload;
    }

    public void setPayload(final String payload) {
        this.payload = payload;
    }

    public Instant getOccurredOn() {
        return occurredOn;
    }

    public void setOccurredOn(final Instant occuredOn) {
        this.occurredOn = occuredOn;
    }

    public OutboxStatus getStatus() {
        return status;
    }

    public void setStatus(final OutboxStatus status) {
        this.status = status;
    }

    /**
     * Les statuts possibles pour un événement.
     */
    public enum OutboxStatus {

        PENDING,
        PROCESSED,
        FAILED

    }
}
