package com.amazon.flex.scheduling.offers.replacement.presentation;

import androidx.annotation.StringRes;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.ui.alerts.InAppAlertType;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReplacementResultAlert.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/flex/scheduling/offers/replacement/presentation/ReplacementResultAlert;", "", "messageResourceId", "", "alertType", "Lcom/amazon/flex/scheduling/ui/alerts/InAppAlertType;", "<init>", "(ILcom/amazon/flex/scheduling/ui/alerts/InAppAlertType;)V", "getMessageResourceId", "()I", "getAlertType", "()Lcom/amazon/flex/scheduling/ui/alerts/InAppAlertType;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ReplacementResultAlert {
    public static final int $stable = 0;
    private final InAppAlertType alertType;
    private final int messageResourceId;

    public ReplacementResultAlert(int i2, InAppAlertType alertType) {
        Intrinsics.checkNotNullParameter(alertType, "alertType");
        this.messageResourceId = i2;
        this.alertType = alertType;
    }

    public static /* synthetic */ ReplacementResultAlert copy$default(ReplacementResultAlert replacementResultAlert, int i2, InAppAlertType inAppAlertType, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = replacementResultAlert.messageResourceId;
        }
        if ((i3 & 2) != 0) {
            inAppAlertType = replacementResultAlert.alertType;
        }
        return replacementResultAlert.copy(i2, inAppAlertType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getMessageResourceId() {
        return this.messageResourceId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final InAppAlertType getAlertType() {
        return this.alertType;
    }

    public final ReplacementResultAlert copy(int messageResourceId, InAppAlertType alertType) {
        Intrinsics.checkNotNullParameter(alertType, "alertType");
        return new ReplacementResultAlert(messageResourceId, alertType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReplacementResultAlert)) {
            return false;
        }
        ReplacementResultAlert replacementResultAlert = (ReplacementResultAlert) other;
        return this.messageResourceId == replacementResultAlert.messageResourceId && this.alertType == replacementResultAlert.alertType;
    }

    public final InAppAlertType getAlertType() {
        return this.alertType;
    }

    @StringRes
    public final int getMessageResourceId() {
        return this.messageResourceId;
    }

    public int hashCode() {
        return this.alertType.hashCode() + (Integer.hashCode(this.messageResourceId) * 31);
    }

    public String toString() {
        return "ReplacementResultAlert(messageResourceId=" + this.messageResourceId + ", alertType=" + this.alertType + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
