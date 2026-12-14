package com.amazon.rabbit.localrushretail.business.data;

import aws.sdk.kotlin.services.comprehend.serde.DetectDominantLanguageOperationDeserializerKt$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocalRushRetailNotification.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/localrushretail/business/data/LocalRushRetailNotification;", "", "content", "", "delay", "", "<init>", "(Ljava/lang/String;J)V", "getContent", "()Ljava/lang/String;", "getDelay", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitLocalRushRetail-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LocalRushRetailNotification {
    private final String content;
    private final long delay;

    public LocalRushRetailNotification(String content, long j2) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.content = content;
        this.delay = j2;
    }

    public static /* synthetic */ LocalRushRetailNotification copy$default(LocalRushRetailNotification localRushRetailNotification, String str, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = localRushRetailNotification.content;
        }
        if ((i2 & 2) != 0) {
            j2 = localRushRetailNotification.delay;
        }
        return localRushRetailNotification.copy(str, j2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getDelay() {
        return this.delay;
    }

    public final LocalRushRetailNotification copy(String content, long delay) {
        Intrinsics.checkNotNullParameter(content, "content");
        return new LocalRushRetailNotification(content, delay);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocalRushRetailNotification)) {
            return false;
        }
        LocalRushRetailNotification localRushRetailNotification = (LocalRushRetailNotification) other;
        return Intrinsics.areEqual(this.content, localRushRetailNotification.content) && this.delay == localRushRetailNotification.delay;
    }

    public final String getContent() {
        return this.content;
    }

    public final long getDelay() {
        return this.delay;
    }

    public int hashCode() {
        return Long.hashCode(this.delay) + (this.content.hashCode() * 31);
    }

    public String toString() {
        StringBuilder sbM = DetectDominantLanguageOperationDeserializerKt$$ExternalSyntheticOutline0.m(this.delay, "LocalRushRetailNotification(content=", this.content, ", delay=");
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
