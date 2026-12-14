package com.amazon.weblab.util;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.weblab.AmazonWeblabLogLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AmazonWeblabLog.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/amazon/weblab/util/AmazonWeblabLog;", "", "level", "Lcom/amazon/weblab/AmazonWeblabLogLevel;", "message", "", "(Lcom/amazon/weblab/AmazonWeblabLogLevel;Ljava/lang/String;)V", "getLevel", "()Lcom/amazon/weblab/AmazonWeblabLogLevel;", "getMessage", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "WeblabAndroidClient_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class AmazonWeblabLog {
    private final AmazonWeblabLogLevel level;
    private final String message;

    public AmazonWeblabLog(AmazonWeblabLogLevel level, String message) {
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(message, "message");
        this.level = level;
        this.message = message;
    }

    public static /* synthetic */ AmazonWeblabLog copy$default(AmazonWeblabLog amazonWeblabLog, AmazonWeblabLogLevel amazonWeblabLogLevel, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            amazonWeblabLogLevel = amazonWeblabLog.level;
        }
        if ((i2 & 2) != 0) {
            str = amazonWeblabLog.message;
        }
        return amazonWeblabLog.copy(amazonWeblabLogLevel, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AmazonWeblabLogLevel getLevel() {
        return this.level;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    public final AmazonWeblabLog copy(AmazonWeblabLogLevel level, String message) {
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(message, "message");
        return new AmazonWeblabLog(level, message);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AmazonWeblabLog)) {
            return false;
        }
        AmazonWeblabLog amazonWeblabLog = (AmazonWeblabLog) other;
        return this.level == amazonWeblabLog.level && Intrinsics.areEqual(this.message, amazonWeblabLog.message);
    }

    public final AmazonWeblabLogLevel getLevel() {
        return this.level;
    }

    public final String getMessage() {
        return this.message;
    }

    public int hashCode() {
        return this.message.hashCode() + (this.level.hashCode() * 31);
    }

    public String toString() {
        return "AmazonWeblabLog(level=" + this.level + ", message=" + this.message + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
