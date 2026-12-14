package com.amazon.rabbit.doorstepservices.presentation.view;

import a.G$$ExternalSyntheticOutline0;
import a.J$$ExternalSyntheticOutline0;
import android.graphics.Bitmap;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QrCodePanelState.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0007HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/view/QrCodePanelState;", "", "bitmap", "Landroid/graphics/Bitmap;", "isResendEnabled", "", "attemptsRemainingText", "", "<init>", "(Landroid/graphics/Bitmap;ZLjava/lang/String;)V", "getBitmap", "()Landroid/graphics/Bitmap;", "()Z", "getAttemptsRemainingText", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class QrCodePanelState {
    private final String attemptsRemainingText;
    private final Bitmap bitmap;
    private final boolean isResendEnabled;

    public QrCodePanelState(Bitmap bitmap, boolean z2, String str) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        this.bitmap = bitmap;
        this.isResendEnabled = z2;
        this.attemptsRemainingText = str;
    }

    public static /* synthetic */ QrCodePanelState copy$default(QrCodePanelState qrCodePanelState, Bitmap bitmap, boolean z2, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            bitmap = qrCodePanelState.bitmap;
        }
        if ((i2 & 2) != 0) {
            z2 = qrCodePanelState.isResendEnabled;
        }
        if ((i2 & 4) != 0) {
            str = qrCodePanelState.attemptsRemainingText;
        }
        return qrCodePanelState.copy(bitmap, z2, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Bitmap getBitmap() {
        return this.bitmap;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsResendEnabled() {
        return this.isResendEnabled;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAttemptsRemainingText() {
        return this.attemptsRemainingText;
    }

    public final QrCodePanelState copy(Bitmap bitmap, boolean isResendEnabled, String attemptsRemainingText) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return new QrCodePanelState(bitmap, isResendEnabled, attemptsRemainingText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QrCodePanelState)) {
            return false;
        }
        QrCodePanelState qrCodePanelState = (QrCodePanelState) other;
        return Intrinsics.areEqual(this.bitmap, qrCodePanelState.bitmap) && this.isResendEnabled == qrCodePanelState.isResendEnabled && Intrinsics.areEqual(this.attemptsRemainingText, qrCodePanelState.attemptsRemainingText);
    }

    public final String getAttemptsRemainingText() {
        return this.attemptsRemainingText;
    }

    public final Bitmap getBitmap() {
        return this.bitmap;
    }

    public int hashCode() {
        int iM = J$$ExternalSyntheticOutline0.m(this.bitmap.hashCode() * 31, 31, this.isResendEnabled);
        String str = this.attemptsRemainingText;
        return iM + (str == null ? 0 : str.hashCode());
    }

    public final boolean isResendEnabled() {
        return this.isResendEnabled;
    }

    public String toString() {
        Bitmap bitmap = this.bitmap;
        boolean z2 = this.isResendEnabled;
        String str = this.attemptsRemainingText;
        StringBuilder sb = new StringBuilder("QrCodePanelState(bitmap=");
        sb.append(bitmap);
        sb.append(", isResendEnabled=");
        sb.append(z2);
        sb.append(", attemptsRemainingText=");
        return G$$ExternalSyntheticOutline0.m(sb, str, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
