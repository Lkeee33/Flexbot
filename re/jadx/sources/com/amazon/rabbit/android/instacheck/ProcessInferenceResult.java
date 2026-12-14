package com.amazon.rabbit.android.instacheck;

import com.amazon.rabbit.android.instacheck.datamodels.PhotoFeedback;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ModelInferenceProcessor.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/instacheck/ProcessInferenceResult;", "", "confidenceValue", "", "photoFeedback", "Lcom/amazon/rabbit/android/instacheck/datamodels/PhotoFeedback;", "allowBypass", "", "<init>", "(DLcom/amazon/rabbit/android/instacheck/datamodels/PhotoFeedback;Z)V", "getConfidenceValue", "()D", "getPhotoFeedback", "()Lcom/amazon/rabbit/android/instacheck/datamodels/PhotoFeedback;", "getAllowBypass", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "RabbitAndroidInstaCheck_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ProcessInferenceResult {
    private final boolean allowBypass;
    private final double confidenceValue;
    private final PhotoFeedback photoFeedback;

    public ProcessInferenceResult(double d2, PhotoFeedback photoFeedback, boolean z2) {
        this.confidenceValue = d2;
        this.photoFeedback = photoFeedback;
        this.allowBypass = z2;
    }

    public /* synthetic */ ProcessInferenceResult(double d2, PhotoFeedback photoFeedback, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(d2, photoFeedback, (i2 & 4) != 0 ? true : z2);
    }

    public static /* synthetic */ ProcessInferenceResult copy$default(ProcessInferenceResult processInferenceResult, double d2, PhotoFeedback photoFeedback, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            d2 = processInferenceResult.confidenceValue;
        }
        if ((i2 & 2) != 0) {
            photoFeedback = processInferenceResult.photoFeedback;
        }
        if ((i2 & 4) != 0) {
            z2 = processInferenceResult.allowBypass;
        }
        return processInferenceResult.copy(d2, photoFeedback, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getConfidenceValue() {
        return this.confidenceValue;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PhotoFeedback getPhotoFeedback() {
        return this.photoFeedback;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getAllowBypass() {
        return this.allowBypass;
    }

    public final ProcessInferenceResult copy(double confidenceValue, PhotoFeedback photoFeedback, boolean allowBypass) {
        return new ProcessInferenceResult(confidenceValue, photoFeedback, allowBypass);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProcessInferenceResult)) {
            return false;
        }
        ProcessInferenceResult processInferenceResult = (ProcessInferenceResult) other;
        return Double.compare(this.confidenceValue, processInferenceResult.confidenceValue) == 0 && this.photoFeedback == processInferenceResult.photoFeedback && this.allowBypass == processInferenceResult.allowBypass;
    }

    public final boolean getAllowBypass() {
        return this.allowBypass;
    }

    public final double getConfidenceValue() {
        return this.confidenceValue;
    }

    public final PhotoFeedback getPhotoFeedback() {
        return this.photoFeedback;
    }

    public int hashCode() {
        int iHashCode = Double.hashCode(this.confidenceValue) * 31;
        PhotoFeedback photoFeedback = this.photoFeedback;
        return Boolean.hashCode(this.allowBypass) + ((iHashCode + (photoFeedback == null ? 0 : photoFeedback.hashCode())) * 31);
    }

    public String toString() {
        return "ProcessInferenceResult(confidenceValue=" + this.confidenceValue + ", photoFeedback=" + this.photoFeedback + ", allowBypass=" + this.allowBypass + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
