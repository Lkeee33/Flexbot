package com.amazon.helperdomainservice.messagebus;

import a.F$$ExternalSyntheticOutline1;
import androidx.camera.view.PendingValue$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.platform.MessageBusConstant;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AttributesMetadata.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/helperdomainservice/messagebus/AttributesMetadata;", "", "correlationId", "", MessageBusConstant.Attributes.SUBMITTED_TIMESTAMP, "", MessageBusConstant.Attributes.TIMEOUT_LEFT, "(Ljava/lang/String;JJ)V", "getCorrelationId", "()Ljava/lang/String;", "getSubmittedTimestamp", "()J", "getTimeoutLeft", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "HelperDomainServiceMessageBusModel-Android"}, k = 1, mv = {1, 1, 16})
public final /* data */ class AttributesMetadata {
    private final String correlationId;
    private final long submittedTimestamp;
    private final long timeoutLeft;

    public AttributesMetadata(String correlationId, long j2, long j3) {
        Intrinsics.checkParameterIsNotNull(correlationId, "correlationId");
        this.correlationId = correlationId;
        this.submittedTimestamp = j2;
        this.timeoutLeft = j3;
    }

    public static /* synthetic */ AttributesMetadata copy$default(AttributesMetadata attributesMetadata, String str, long j2, long j3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = attributesMetadata.correlationId;
        }
        if ((i2 & 2) != 0) {
            j2 = attributesMetadata.submittedTimestamp;
        }
        if ((i2 & 4) != 0) {
            j3 = attributesMetadata.timeoutLeft;
        }
        return attributesMetadata.copy(str, j2, j3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCorrelationId() {
        return this.correlationId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getSubmittedTimestamp() {
        return this.submittedTimestamp;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getTimeoutLeft() {
        return this.timeoutLeft;
    }

    public final AttributesMetadata copy(String correlationId, long submittedTimestamp, long timeoutLeft) {
        Intrinsics.checkParameterIsNotNull(correlationId, "correlationId");
        return new AttributesMetadata(correlationId, submittedTimestamp, timeoutLeft);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AttributesMetadata)) {
            return false;
        }
        AttributesMetadata attributesMetadata = (AttributesMetadata) other;
        return Intrinsics.areEqual(this.correlationId, attributesMetadata.correlationId) && this.submittedTimestamp == attributesMetadata.submittedTimestamp && this.timeoutLeft == attributesMetadata.timeoutLeft;
    }

    public final String getCorrelationId() {
        return this.correlationId;
    }

    public final long getSubmittedTimestamp() {
        return this.submittedTimestamp;
    }

    public final long getTimeoutLeft() {
        return this.timeoutLeft;
    }

    public int hashCode() {
        String str = this.correlationId;
        return Long.hashCode(this.timeoutLeft) + F$$ExternalSyntheticOutline1.m((str != null ? str.hashCode() : 0) * 31, 31, this.submittedTimestamp);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AttributesMetadata(correlationId=");
        sb.append(this.correlationId);
        sb.append(", submittedTimestamp=");
        sb.append(this.submittedTimestamp);
        sb.append(", timeoutLeft=");
        return PendingValue$$ExternalSyntheticOutline0.m(this.timeoutLeft, CrashDetailKeys.CLOSED_PARENTHESIS, sb);
    }
}
