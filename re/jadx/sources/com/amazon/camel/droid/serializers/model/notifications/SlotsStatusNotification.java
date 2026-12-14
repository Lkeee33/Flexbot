package com.amazon.camel.droid.serializers.model.notifications;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.fasterxml.jackson.annotation.JsonProperty;

/* JADX INFO: loaded from: classes23.dex */
public class SlotsStatusNotification extends NotificationPayload {

    @JsonProperty("a")
    private Integer slotsCounts;

    @JsonProperty("b")
    private int slotsFullBitVector;

    @JsonProperty("c")
    private int slotsOpenBitVector;

    public SlotsStatusNotification() {
    }

    public SlotsStatusNotification(Integer num, int i2, int i3) {
        this.slotsCounts = num;
        this.slotsFullBitVector = i2;
        this.slotsOpenBitVector = i3;
    }

    public SlotsStatusNotification(Integer num, int i2, int i3, Integer num2, NotificationType notificationType) {
        super(notificationType, num2);
        this.slotsCounts = num;
        this.slotsFullBitVector = i2;
        this.slotsOpenBitVector = i3;
    }

    public Integer getSlotsCounts() {
        return this.slotsCounts;
    }

    public int getSlotsFullBitVector() {
        return this.slotsFullBitVector;
    }

    public int getSlotsOpenBitVector() {
        return this.slotsOpenBitVector;
    }

    @JsonProperty("a")
    public void setSlotsCounts(Integer num) {
        this.slotsCounts = num;
    }

    @JsonProperty("b")
    public void setSlotsFullBitVector(int i2) {
        this.slotsFullBitVector = i2;
    }

    @JsonProperty("c")
    public void setSlotsOpenBitVector(int i2) {
        this.slotsOpenBitVector = i2;
    }

    @Override // com.amazon.camel.droid.serializers.model.notifications.NotificationPayload
    public String toString() {
        return "SlotsStatusNotification(slotsCounts=" + getSlotsCounts() + ", slotsFullBitVector=" + getSlotsFullBitVector() + ", slotsOpenBitVector=" + getSlotsOpenBitVector() + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
