package uff.gemesio.ugo.checkin_service.document;

import java.time.Instant;
import java.util.Map;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "checkins")
public class CheckinDocument {

    @Id
    private String id;
    private String userId;
    private String location;
    private Instant checkinTime;
    private Instant checkoutTime;
    private String status;
    private Map<String, Object> metadata;
    private Instant createdAt;

    public CheckinDocument() {
    }

    public CheckinDocument(String id,
                           String userId,
                           String location,
                           Instant checkinTime,
                           Instant checkoutTime,
                           String status,
                           Map<String, Object> metadata,
                           Instant createdAt) {
        this.id = id;
        this.userId = userId;
        this.location = location;
        this.checkinTime = checkinTime;
        this.checkoutTime = checkoutTime;
        this.status = status;
        this.metadata = metadata;
        this.createdAt = createdAt;
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public Instant getCheckinTime() {
        return checkinTime;
    }

    public void setCheckinTime(Instant checkinTime) {
        this.checkinTime = checkinTime;
    }

    public Instant getCheckoutTime() {
        return checkoutTime;
    }

    public void setCheckoutTime(Instant checkoutTime) {
        this.checkoutTime = checkoutTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Map<String, Object> getMetadata() {
        return metadata;
    }

    public void setMetadata(Map<String, Object> metadata) {
        this.metadata = metadata;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public static final class Builder {
        private String id;
        private String userId;
        private String location;
        private Instant checkinTime;
        private Instant checkoutTime;
        private String status;
        private Map<String, Object> metadata;
        private Instant createdAt;

        private Builder() {
        }

        public Builder id(String id) {
            this.id = id;
            return this;
        }

        public Builder userId(String userId) {
            this.userId = userId;
            return this;
        }

        public Builder location(String location) {
            this.location = location;
            return this;
        }

        public Builder checkinTime(Instant checkinTime) {
            this.checkinTime = checkinTime;
            return this;
        }

        public Builder checkoutTime(Instant checkoutTime) {
            this.checkoutTime = checkoutTime;
            return this;
        }

        public Builder status(String status) {
            this.status = status;
            return this;
        }

        public Builder metadata(Map<String, Object> metadata) {
            this.metadata = metadata;
            return this;
        }

        public Builder createdAt(Instant createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        public CheckinDocument build() {
            return new CheckinDocument(id, userId, location, checkinTime, checkoutTime, status, metadata, createdAt);
        }
    }
}
