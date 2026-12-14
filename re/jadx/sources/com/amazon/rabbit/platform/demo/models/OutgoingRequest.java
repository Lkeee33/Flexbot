package com.amazon.rabbit.platform.demo.models;

import androidx.exifinterface.media.ExifInterface;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OutgoingRequest.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001d\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J)\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0006HÖ\u0081\u0004R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/platform/demo/models/OutgoingRequest;", ExifInterface.GPS_DIRECTION_TRUE, "", "data", "Lcom/amazon/rabbit/platform/demo/models/OutgoingEvent;", "action", "", "<init>", "(Lcom/amazon/rabbit/platform/demo/models/OutgoingEvent;Ljava/lang/String;)V", "getData", "()Lcom/amazon/rabbit/platform/demo/models/OutgoingEvent;", "getAction", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitPlatformDemoLib-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class OutgoingRequest<T> {
    private final String action;
    private final OutgoingEvent<T> data;

    public OutgoingRequest(OutgoingEvent<T> data, String action) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(action, "action");
        this.data = data;
        this.action = action;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OutgoingRequest copy$default(OutgoingRequest outgoingRequest, OutgoingEvent outgoingEvent, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            outgoingEvent = outgoingRequest.data;
        }
        if ((i2 & 2) != 0) {
            str = outgoingRequest.action;
        }
        return outgoingRequest.copy(outgoingEvent, str);
    }

    public final OutgoingEvent<T> component1() {
        return this.data;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAction() {
        return this.action;
    }

    public final OutgoingRequest<T> copy(OutgoingEvent<T> data, String action) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(action, "action");
        return new OutgoingRequest<>(data, action);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OutgoingRequest)) {
            return false;
        }
        OutgoingRequest outgoingRequest = (OutgoingRequest) other;
        return Intrinsics.areEqual(this.data, outgoingRequest.data) && Intrinsics.areEqual(this.action, outgoingRequest.action);
    }

    public final String getAction() {
        return this.action;
    }

    public final OutgoingEvent<T> getData() {
        return this.data;
    }

    public int hashCode() {
        return this.action.hashCode() + (this.data.hashCode() * 31);
    }

    public String toString() {
        return "OutgoingRequest(data=" + this.data + ", action=" + this.action + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
