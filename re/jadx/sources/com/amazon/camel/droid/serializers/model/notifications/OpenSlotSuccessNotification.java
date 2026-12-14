package com.amazon.camel.droid.serializers.model.notifications;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.fasterxml.jackson.annotation.JsonProperty;

/* JADX INFO: loaded from: classes23.dex */
public final class OpenSlotSuccessNotification extends NotificationPayload {

    @JsonProperty("a")
    private Integer slotId;

    public OpenSlotSuccessNotification() {
    }

    public OpenSlotSuccessNotification(Integer num) {
        this.slotId = num;
    }

    public Integer getSlotId() {
        return this.slotId;
    }

    @JsonProperty("a")
    public void setSlotId(Integer num) {
        this.slotId = num;
    }

    @Override // com.amazon.camel.droid.serializers.model.notifications.NotificationPayload
    public String toString() {
        return "OpenSlotSuccessNotification(slotId=" + getSlotId() + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
