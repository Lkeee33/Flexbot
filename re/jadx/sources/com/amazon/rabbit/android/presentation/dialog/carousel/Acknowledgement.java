package com.amazon.rabbit.android.presentation.dialog.carousel;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.firebase.FirebaseCommonRegistrar$$ExternalSyntheticLambda0;
import kotlin.Metadata;

/* JADX INFO: compiled from: ViewCarouselContract.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/presentation/dialog/carousel/Acknowledgement;", "", "isAcknowledged", "", "<init>", "(Z)V", "isAcknowledged$RabbitAndroidCommon_release", "()Z", "component1", "component1$RabbitAndroidCommon_release", "copy", "equals", "other", "hashCode", "", "toString", "", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Acknowledgement {
    public static final int $stable = 0;
    private final boolean isAcknowledged;

    public Acknowledgement(boolean z2) {
        this.isAcknowledged = z2;
    }

    public static /* synthetic */ Acknowledgement copy$default(Acknowledgement acknowledgement, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = acknowledgement.isAcknowledged;
        }
        return acknowledgement.copy(z2);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidCommon_release, reason: from getter */
    public final boolean getIsAcknowledged() {
        return this.isAcknowledged;
    }

    public final Acknowledgement copy(boolean isAcknowledged) {
        return new Acknowledgement(isAcknowledged);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof Acknowledgement) && this.isAcknowledged == ((Acknowledgement) other).isAcknowledged;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isAcknowledged);
    }

    public final boolean isAcknowledged$RabbitAndroidCommon_release() {
        return this.isAcknowledged;
    }

    public String toString() {
        return FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m("Acknowledgement(isAcknowledged=", CrashDetailKeys.CLOSED_PARENTHESIS, this.isAcknowledged);
    }
}
