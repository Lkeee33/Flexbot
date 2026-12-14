package com.amazon.rabbit.android.scanner.bric;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.shared.ValidationType;
import com.amazon.rabbit.platform.tasks.aspects.AspectExecutorInteractor;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScanContract.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/scanner/bric/ScanFeedback;", "", AspectExecutorInteractor.RUNTIME_RESOURCE, "Lcom/amazon/rabbit/android/shared/ValidationType;", "message", "", "<init>", "(Lcom/amazon/rabbit/android/shared/ValidationType;Ljava/lang/String;)V", "getStyle", "()Lcom/amazon/rabbit/android/shared/ValidationType;", "getMessage", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidScanner_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ScanFeedback {
    private final String message;
    private final ValidationType style;

    public ScanFeedback(ValidationType style, String str) {
        Intrinsics.checkNotNullParameter(style, "style");
        this.style = style;
        this.message = str;
    }

    public /* synthetic */ ScanFeedback(ValidationType validationType, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(validationType, (i2 & 2) != 0 ? null : str);
    }

    public static /* synthetic */ ScanFeedback copy$default(ScanFeedback scanFeedback, ValidationType validationType, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            validationType = scanFeedback.style;
        }
        if ((i2 & 2) != 0) {
            str = scanFeedback.message;
        }
        return scanFeedback.copy(validationType, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ValidationType getStyle() {
        return this.style;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    public final ScanFeedback copy(ValidationType style, String message) {
        Intrinsics.checkNotNullParameter(style, "style");
        return new ScanFeedback(style, message);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScanFeedback)) {
            return false;
        }
        ScanFeedback scanFeedback = (ScanFeedback) other;
        return this.style == scanFeedback.style && Intrinsics.areEqual(this.message, scanFeedback.message);
    }

    public final String getMessage() {
        return this.message;
    }

    public final ValidationType getStyle() {
        return this.style;
    }

    public int hashCode() {
        int iHashCode = this.style.hashCode() * 31;
        String str = this.message;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "ScanFeedback(style=" + this.style + ", message=" + this.message + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
