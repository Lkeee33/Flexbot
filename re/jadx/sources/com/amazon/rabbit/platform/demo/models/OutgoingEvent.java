package com.amazon.rabbit.platform.demo.models;

import androidx.exifinterface.media.ExifInterface;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OutgoingEvent.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\r\u001a\u00020\u0004HÆ\u0003J\u000e\u0010\u000e\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\u000bJ(\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00028\u0000HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0005\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/platform/demo/models/OutgoingEvent;", ExifInterface.GPS_DIRECTION_TRUE, "", "operation", "Lcom/amazon/rabbit/platform/demo/models/RemoteOperation;", "payload", "<init>", "(Lcom/amazon/rabbit/platform/demo/models/RemoteOperation;Ljava/lang/Object;)V", "getOperation", "()Lcom/amazon/rabbit/platform/demo/models/RemoteOperation;", "getPayload", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "component2", "copy", "(Lcom/amazon/rabbit/platform/demo/models/RemoteOperation;Ljava/lang/Object;)Lcom/amazon/rabbit/platform/demo/models/OutgoingEvent;", "equals", "", "other", "hashCode", "", "toString", "", "RabbitPlatformDemoLib-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class OutgoingEvent<T> {
    private final RemoteOperation operation;
    private final T payload;

    public OutgoingEvent(RemoteOperation operation, T t2) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        this.operation = operation;
        this.payload = t2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OutgoingEvent copy$default(OutgoingEvent outgoingEvent, RemoteOperation remoteOperation, Object obj, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            remoteOperation = outgoingEvent.operation;
        }
        if ((i2 & 2) != 0) {
            obj = outgoingEvent.payload;
        }
        return outgoingEvent.copy(remoteOperation, obj);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final RemoteOperation getOperation() {
        return this.operation;
    }

    public final T component2() {
        return this.payload;
    }

    public final OutgoingEvent<T> copy(RemoteOperation operation, T payload) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        return new OutgoingEvent<>(operation, payload);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OutgoingEvent)) {
            return false;
        }
        OutgoingEvent outgoingEvent = (OutgoingEvent) other;
        return this.operation == outgoingEvent.operation && Intrinsics.areEqual(this.payload, outgoingEvent.payload);
    }

    public final RemoteOperation getOperation() {
        return this.operation;
    }

    public final T getPayload() {
        return this.payload;
    }

    public int hashCode() {
        int iHashCode = this.operation.hashCode() * 31;
        T t2 = this.payload;
        return iHashCode + (t2 == null ? 0 : t2.hashCode());
    }

    public String toString() {
        return "OutgoingEvent(operation=" + this.operation + ", payload=" + this.payload + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
