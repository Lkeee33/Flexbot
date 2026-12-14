package com.amazon.rabbit.android.raus;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import org.bouncycastle.asn1.bc.ExternalValue$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: AssetReader.kt */
/* JADX INFO: loaded from: classes10.dex */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/raus/CompleteVersion;", "", "major", "", "minor", "<init>", "(II)V", "getMajor", "()I", "getMinor", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "RabbitAssetsUpdateService-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CompleteVersion {
    private final int major;
    private final int minor;

    public CompleteVersion(int i2, int i3) {
        this.major = i2;
        this.minor = i3;
    }

    public static /* synthetic */ CompleteVersion copy$default(CompleteVersion completeVersion, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = completeVersion.major;
        }
        if ((i4 & 2) != 0) {
            i3 = completeVersion.minor;
        }
        return completeVersion.copy(i2, i3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getMajor() {
        return this.major;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getMinor() {
        return this.minor;
    }

    public final CompleteVersion copy(int major, int minor) {
        return new CompleteVersion(major, minor);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CompleteVersion)) {
            return false;
        }
        CompleteVersion completeVersion = (CompleteVersion) other;
        return this.major == completeVersion.major && this.minor == completeVersion.minor;
    }

    public final int getMajor() {
        return this.major;
    }

    public final int getMinor() {
        return this.minor;
    }

    public int hashCode() {
        return Integer.hashCode(this.minor) + (Integer.hashCode(this.major) * 31);
    }

    public String toString() {
        return ExternalValue$$ExternalSyntheticOutline0.m("CompleteVersion(major=", this.major, ", minor=", this.minor, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
