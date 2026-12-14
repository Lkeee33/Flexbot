package com.amazon.rabbit.android.onroad.ees;

import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.JsonElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SendEESEventsContract.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0010\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0011J\u000e\u0010\u0012\u001a\u00020\u0005HÀ\u0003¢\u0006\u0002\b\u0013J\u000e\u0010\u0014\u001a\u00020\u0007HÀ\u0003¢\u0006\u0002\b\u0015J'\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0005HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0006\u001a\u00020\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/amazon/rabbit/android/onroad/ees/SendEESEventsContract;", "", "type", "Lcom/amazon/rabbit/android/onroad/ees/EESEventType;", ExecutionEventDaoConstants.COLUMN_EVENT_NAME, "", "payLoad", "Lcom/google/gson/JsonElement;", "<init>", "(Lcom/amazon/rabbit/android/onroad/ees/EESEventType;Ljava/lang/String;Lcom/google/gson/JsonElement;)V", "getType$RabbitAndroidOnRoad_release", "()Lcom/amazon/rabbit/android/onroad/ees/EESEventType;", "getEventName$RabbitAndroidOnRoad_release", "()Ljava/lang/String;", "getPayLoad$RabbitAndroidOnRoad_release", "()Lcom/google/gson/JsonElement;", "component1", "component1$RabbitAndroidOnRoad_release", "component2", "component2$RabbitAndroidOnRoad_release", "component3", "component3$RabbitAndroidOnRoad_release", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SendEESEventsContract {
    private final String eventName;
    private final JsonElement payLoad;
    private final EESEventType type;

    public SendEESEventsContract(EESEventType type, String eventName, JsonElement payLoad) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(payLoad, "payLoad");
        this.type = type;
        this.eventName = eventName;
        this.payLoad = payLoad;
    }

    public static /* synthetic */ SendEESEventsContract copy$default(SendEESEventsContract sendEESEventsContract, EESEventType eESEventType, String str, JsonElement jsonElement, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            eESEventType = sendEESEventsContract.type;
        }
        if ((i2 & 2) != 0) {
            str = sendEESEventsContract.eventName;
        }
        if ((i2 & 4) != 0) {
            jsonElement = sendEESEventsContract.payLoad;
        }
        return sendEESEventsContract.copy(eESEventType, str, jsonElement);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidOnRoad_release, reason: from getter */
    public final EESEventType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidOnRoad_release, reason: from getter */
    public final String getEventName() {
        return this.eventName;
    }

    /* JADX INFO: renamed from: component3$RabbitAndroidOnRoad_release, reason: from getter */
    public final JsonElement getPayLoad() {
        return this.payLoad;
    }

    public final SendEESEventsContract copy(EESEventType type, String eventName, JsonElement payLoad) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(payLoad, "payLoad");
        return new SendEESEventsContract(type, eventName, payLoad);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SendEESEventsContract)) {
            return false;
        }
        SendEESEventsContract sendEESEventsContract = (SendEESEventsContract) other;
        return this.type == sendEESEventsContract.type && Intrinsics.areEqual(this.eventName, sendEESEventsContract.eventName) && Intrinsics.areEqual(this.payLoad, sendEESEventsContract.payLoad);
    }

    public final String getEventName$RabbitAndroidOnRoad_release() {
        return this.eventName;
    }

    public final JsonElement getPayLoad$RabbitAndroidOnRoad_release() {
        return this.payLoad;
    }

    public final EESEventType getType$RabbitAndroidOnRoad_release() {
        return this.type;
    }

    public int hashCode() {
        return this.payLoad.hashCode() + c$$ExternalSyntheticOutline0.m(this.type.hashCode() * 31, 31, this.eventName);
    }

    public String toString() {
        return "SendEESEventsContract(type=" + this.type + ", eventName=" + this.eventName + ", payLoad=" + this.payLoad + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
