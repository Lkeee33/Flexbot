package com.amazon.rabbit.returns.business.returnscopy;

import a.F$$ExternalSyntheticOutline0;
import androidx.camera.camera2.internal.Camera2CapturePipeline$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;

/* JADX INFO: compiled from: CleardeckCopy.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/returns/business/returnscopy/ReturnLaterCopy;", "", "eligibilityWarningRes", "", "alreadyReturnedHeaderRes", "alreadyReturnedBodyRes", "<init>", "(III)V", "getEligibilityWarningRes", "()I", "getAlreadyReturnedHeaderRes", "getAlreadyReturnedBodyRes", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ReturnLaterCopy {
    private final int alreadyReturnedBodyRes;
    private final int alreadyReturnedHeaderRes;
    private final int eligibilityWarningRes;

    public ReturnLaterCopy(int i2, int i3, int i4) {
        this.eligibilityWarningRes = i2;
        this.alreadyReturnedHeaderRes = i3;
        this.alreadyReturnedBodyRes = i4;
    }

    public static /* synthetic */ ReturnLaterCopy copy$default(ReturnLaterCopy returnLaterCopy, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i2 = returnLaterCopy.eligibilityWarningRes;
        }
        if ((i5 & 2) != 0) {
            i3 = returnLaterCopy.alreadyReturnedHeaderRes;
        }
        if ((i5 & 4) != 0) {
            i4 = returnLaterCopy.alreadyReturnedBodyRes;
        }
        return returnLaterCopy.copy(i2, i3, i4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getEligibilityWarningRes() {
        return this.eligibilityWarningRes;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getAlreadyReturnedHeaderRes() {
        return this.alreadyReturnedHeaderRes;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getAlreadyReturnedBodyRes() {
        return this.alreadyReturnedBodyRes;
    }

    public final ReturnLaterCopy copy(int eligibilityWarningRes, int alreadyReturnedHeaderRes, int alreadyReturnedBodyRes) {
        return new ReturnLaterCopy(eligibilityWarningRes, alreadyReturnedHeaderRes, alreadyReturnedBodyRes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReturnLaterCopy)) {
            return false;
        }
        ReturnLaterCopy returnLaterCopy = (ReturnLaterCopy) other;
        return this.eligibilityWarningRes == returnLaterCopy.eligibilityWarningRes && this.alreadyReturnedHeaderRes == returnLaterCopy.alreadyReturnedHeaderRes && this.alreadyReturnedBodyRes == returnLaterCopy.alreadyReturnedBodyRes;
    }

    public final int getAlreadyReturnedBodyRes() {
        return this.alreadyReturnedBodyRes;
    }

    public final int getAlreadyReturnedHeaderRes() {
        return this.alreadyReturnedHeaderRes;
    }

    public final int getEligibilityWarningRes() {
        return this.eligibilityWarningRes;
    }

    public int hashCode() {
        return Integer.hashCode(this.alreadyReturnedBodyRes) + F$$ExternalSyntheticOutline0.m(this.alreadyReturnedHeaderRes, Integer.hashCode(this.eligibilityWarningRes) * 31, 31);
    }

    public String toString() {
        return ExifInterface$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, this.alreadyReturnedBodyRes, Camera2CapturePipeline$$ExternalSyntheticOutline0.m("ReturnLaterCopy(eligibilityWarningRes=", this.eligibilityWarningRes, ", alreadyReturnedHeaderRes=", this.alreadyReturnedHeaderRes, ", alreadyReturnedBodyRes="));
    }
}
