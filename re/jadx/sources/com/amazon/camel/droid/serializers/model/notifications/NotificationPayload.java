package com.amazon.camel.droid.serializers.model.notifications;

import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import com.amazon.rabbit.android.amxl.onroad.util.weight.WeightUnit;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.Serializable;

/* JADX INFO: loaded from: classes23.dex */
public class NotificationPayload implements Serializable {

    @JsonProperty(WeightUnit.TONS)
    private NotificationType notificationType;

    @JsonProperty("v")
    private Integer version;

    public static class NotificationPayloadBuilder {
        private NotificationType notificationType;
        private Integer version;

        public NotificationPayload build() {
            return new NotificationPayload(this.notificationType, this.version);
        }

        @JsonProperty(WeightUnit.TONS)
        public NotificationPayloadBuilder notificationType(NotificationType notificationType) {
            this.notificationType = notificationType;
            return this;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("NotificationPayload.NotificationPayloadBuilder(notificationType=");
            sb.append(this.notificationType);
            sb.append(", version=");
            return Transition$$ExternalSyntheticLambda2.m(sb, this.version, CrashDetailKeys.CLOSED_PARENTHESIS);
        }

        @JsonProperty("v")
        public NotificationPayloadBuilder version(Integer num) {
            this.version = num;
            return this;
        }
    }

    public NotificationPayload() {
    }

    public NotificationPayload(NotificationType notificationType, Integer num) {
        this.notificationType = notificationType;
        this.version = num;
    }

    public static NotificationPayloadBuilder builder() {
        return new NotificationPayloadBuilder();
    }

    public NotificationType getNotificationType() {
        return this.notificationType;
    }

    public Integer getVersion() {
        return this.version;
    }

    @JsonProperty(WeightUnit.TONS)
    public void setNotificationType(NotificationType notificationType) {
        this.notificationType = notificationType;
    }

    @JsonProperty("v")
    public void setVersion(Integer num) {
        this.version = num;
    }

    public String toString() {
        return "NotificationPayload(notificationType=" + getNotificationType() + ", version=" + getVersion() + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
