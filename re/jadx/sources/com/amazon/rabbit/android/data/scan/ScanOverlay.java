package com.amazon.rabbit.android.data.scan;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScanOverlay.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ&\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/data/scan/ScanOverlay;", "", "directive", "", "backgroundColour", "", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;)V", "getDirective", "()Ljava/lang/String;", "getBackgroundColour", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Integer;)Lcom/amazon/rabbit/android/data/scan/ScanOverlay;", "equals", "", "other", "hashCode", "toString", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ScanOverlay {
    public static final int $stable = 0;
    private final Integer backgroundColour;
    private final String directive;

    public ScanOverlay(String str, Integer num) {
        this.directive = str;
        this.backgroundColour = num;
    }

    public /* synthetic */ ScanOverlay(String str, Integer num, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : num);
    }

    public static /* synthetic */ ScanOverlay copy$default(ScanOverlay scanOverlay, String str, Integer num, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = scanOverlay.directive;
        }
        if ((i2 & 2) != 0) {
            num = scanOverlay.backgroundColour;
        }
        return scanOverlay.copy(str, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDirective() {
        return this.directive;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getBackgroundColour() {
        return this.backgroundColour;
    }

    public final ScanOverlay copy(String directive, Integer backgroundColour) {
        return new ScanOverlay(directive, backgroundColour);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScanOverlay)) {
            return false;
        }
        ScanOverlay scanOverlay = (ScanOverlay) other;
        return Intrinsics.areEqual(this.directive, scanOverlay.directive) && Intrinsics.areEqual(this.backgroundColour, scanOverlay.backgroundColour);
    }

    public final Integer getBackgroundColour() {
        return this.backgroundColour;
    }

    public final String getDirective() {
        return this.directive;
    }

    public int hashCode() {
        String str = this.directive;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.backgroundColour;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "ScanOverlay(directive=" + this.directive + ", backgroundColour=" + this.backgroundColour + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
