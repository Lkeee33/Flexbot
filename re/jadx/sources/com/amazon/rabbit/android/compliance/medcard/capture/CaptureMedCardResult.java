package com.amazon.rabbit.android.compliance.medcard.capture;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CaptureMedCardContract.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/compliance/medcard/capture/CaptureMedCardResult;", "", "base64EncodedJpeg", "", "<init>", "(Ljava/lang/String;)V", "getBase64EncodedJpeg", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitDriverDocumentVerification-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CaptureMedCardResult {
    private final String base64EncodedJpeg;

    /* JADX WARN: Multi-variable type inference failed */
    public CaptureMedCardResult() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public CaptureMedCardResult(String str) {
        this.base64EncodedJpeg = str;
    }

    public /* synthetic */ CaptureMedCardResult(String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str);
    }

    public static /* synthetic */ CaptureMedCardResult copy$default(CaptureMedCardResult captureMedCardResult, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = captureMedCardResult.base64EncodedJpeg;
        }
        return captureMedCardResult.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBase64EncodedJpeg() {
        return this.base64EncodedJpeg;
    }

    public final CaptureMedCardResult copy(String base64EncodedJpeg) {
        return new CaptureMedCardResult(base64EncodedJpeg);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CaptureMedCardResult) && Intrinsics.areEqual(this.base64EncodedJpeg, ((CaptureMedCardResult) other).base64EncodedJpeg);
    }

    public final String getBase64EncodedJpeg() {
        return this.base64EncodedJpeg;
    }

    public int hashCode() {
        String str = this.base64EncodedJpeg;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("CaptureMedCardResult(base64EncodedJpeg=", this.base64EncodedJpeg, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
