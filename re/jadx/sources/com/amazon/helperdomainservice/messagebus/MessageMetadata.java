package com.amazon.helperdomainservice.messagebus;

import a.F$$ExternalSyntheticOutline1;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.platform.MessageBusConstant;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MessageMetadata.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/amazon/helperdomainservice/messagebus/MessageMetadata;", "", "correlationId", "", "submitTimestamp", "", MessageBusConstant.Attributes.TIMEOUT_LEFT, "", "(Ljava/lang/String;JI)V", "getCorrelationId", "()Ljava/lang/String;", "getSubmitTimestamp", "()J", "getTimeoutLeft", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "HelperDomainServiceMessageBusModel-Android"}, k = 1, mv = {1, 1, 16})
public final /* data */ class MessageMetadata {
    private final String correlationId;
    private final long submitTimestamp;
    private final int timeoutLeft;

    public MessageMetadata(String correlationId, long j2, int i2) {
        Intrinsics.checkParameterIsNotNull(correlationId, "correlationId");
        this.correlationId = correlationId;
        this.submitTimestamp = j2;
        this.timeoutLeft = i2;
    }

    public static /* synthetic */ MessageMetadata copy$default(MessageMetadata messageMetadata, String str, long j2, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = messageMetadata.correlationId;
        }
        if ((i3 & 2) != 0) {
            j2 = messageMetadata.submitTimestamp;
        }
        if ((i3 & 4) != 0) {
            i2 = messageMetadata.timeoutLeft;
        }
        return messageMetadata.copy(str, j2, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCorrelationId() {
        return this.correlationId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getSubmitTimestamp() {
        return this.submitTimestamp;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getTimeoutLeft() {
        return this.timeoutLeft;
    }

    public final MessageMetadata copy(String correlationId, long submitTimestamp, int timeoutLeft) {
        Intrinsics.checkParameterIsNotNull(correlationId, "correlationId");
        return new MessageMetadata(correlationId, submitTimestamp, timeoutLeft);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessageMetadata)) {
            return false;
        }
        MessageMetadata messageMetadata = (MessageMetadata) other;
        return Intrinsics.areEqual(this.correlationId, messageMetadata.correlationId) && this.submitTimestamp == messageMetadata.submitTimestamp && this.timeoutLeft == messageMetadata.timeoutLeft;
    }

    public final String getCorrelationId() {
        return this.correlationId;
    }

    public final long getSubmitTimestamp() {
        return this.submitTimestamp;
    }

    public final int getTimeoutLeft() {
        return this.timeoutLeft;
    }

    public int hashCode() {
        String str = this.correlationId;
        return Integer.hashCode(this.timeoutLeft) + F$$ExternalSyntheticOutline1.m((str != null ? str.hashCode() : 0) * 31, 31, this.submitTimestamp);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("MessageMetadata(correlationId=");
        sb.append(this.correlationId);
        sb.append(", submitTimestamp=");
        sb.append(this.submitTimestamp);
        sb.append(", timeoutLeft=");
        return ExifInterface$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, this.timeoutLeft, sb);
    }
}
