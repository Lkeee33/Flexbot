package com.amazon.flex.rabbit.sentinel.statemachine.states.takeSelfieManual.bric;

import android.graphics.Bitmap;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TakeSelfieSMContract.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J+\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/statemachine/states/takeSelfieManual/bric/TakeSelfieSMOutput;", "", "resultType", "Lcom/amazon/flex/rabbit/sentinel/statemachine/states/takeSelfieManual/bric/ResultType;", "formattedBitmap", "Landroid/graphics/Bitmap;", "uploadBitmap", "<init>", "(Lcom/amazon/flex/rabbit/sentinel/statemachine/states/takeSelfieManual/bric/ResultType;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)V", "getResultType", "()Lcom/amazon/flex/rabbit/sentinel/statemachine/states/takeSelfieManual/bric/ResultType;", "getFormattedBitmap", "()Landroid/graphics/Bitmap;", "getUploadBitmap", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TakeSelfieSMOutput {
    public static final int $stable = 8;
    private final Bitmap formattedBitmap;
    private final ResultType resultType;
    private final Bitmap uploadBitmap;

    public TakeSelfieSMOutput(ResultType resultType, Bitmap bitmap, Bitmap bitmap2) {
        Intrinsics.checkNotNullParameter(resultType, "resultType");
        this.resultType = resultType;
        this.formattedBitmap = bitmap;
        this.uploadBitmap = bitmap2;
    }

    public /* synthetic */ TakeSelfieSMOutput(ResultType resultType, Bitmap bitmap, Bitmap bitmap2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(resultType, (i2 & 2) != 0 ? null : bitmap, (i2 & 4) != 0 ? null : bitmap2);
    }

    public static /* synthetic */ TakeSelfieSMOutput copy$default(TakeSelfieSMOutput takeSelfieSMOutput, ResultType resultType, Bitmap bitmap, Bitmap bitmap2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            resultType = takeSelfieSMOutput.resultType;
        }
        if ((i2 & 2) != 0) {
            bitmap = takeSelfieSMOutput.formattedBitmap;
        }
        if ((i2 & 4) != 0) {
            bitmap2 = takeSelfieSMOutput.uploadBitmap;
        }
        return takeSelfieSMOutput.copy(resultType, bitmap, bitmap2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ResultType getResultType() {
        return this.resultType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Bitmap getFormattedBitmap() {
        return this.formattedBitmap;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Bitmap getUploadBitmap() {
        return this.uploadBitmap;
    }

    public final TakeSelfieSMOutput copy(ResultType resultType, Bitmap formattedBitmap, Bitmap uploadBitmap) {
        Intrinsics.checkNotNullParameter(resultType, "resultType");
        return new TakeSelfieSMOutput(resultType, formattedBitmap, uploadBitmap);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TakeSelfieSMOutput)) {
            return false;
        }
        TakeSelfieSMOutput takeSelfieSMOutput = (TakeSelfieSMOutput) other;
        return this.resultType == takeSelfieSMOutput.resultType && Intrinsics.areEqual(this.formattedBitmap, takeSelfieSMOutput.formattedBitmap) && Intrinsics.areEqual(this.uploadBitmap, takeSelfieSMOutput.uploadBitmap);
    }

    public final Bitmap getFormattedBitmap() {
        return this.formattedBitmap;
    }

    public final ResultType getResultType() {
        return this.resultType;
    }

    public final Bitmap getUploadBitmap() {
        return this.uploadBitmap;
    }

    public int hashCode() {
        int iHashCode = this.resultType.hashCode() * 31;
        Bitmap bitmap = this.formattedBitmap;
        int iHashCode2 = (iHashCode + (bitmap == null ? 0 : bitmap.hashCode())) * 31;
        Bitmap bitmap2 = this.uploadBitmap;
        return iHashCode2 + (bitmap2 != null ? bitmap2.hashCode() : 0);
    }

    public String toString() {
        return "TakeSelfieSMOutput(resultType=" + this.resultType + ", formattedBitmap=" + this.formattedBitmap + ", uploadBitmap=" + this.uploadBitmap + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
