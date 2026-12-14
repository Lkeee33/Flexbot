package com.amazon.flex.scheduling.shared.models;

import android.os.Parcelable;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.identity.auth.device.api.MAPActorManager;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: DataFailure.kt */
/* JADX INFO: loaded from: classes24.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001B\u0013\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\t\b\t\n\u000b\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/amazon/flex/scheduling/shared/models/DataFailure;", "Landroid/os/Parcelable;", MAPActorManager.KEY_RETRYABLE, "", "<init>", "(Z)V", "getRetryable", "()Z", "Lcom/amazon/flex/scheduling/shared/models/AvailableNowOfferError;", "Lcom/amazon/flex/scheduling/shared/models/InstantOfferError;", "Lcom/amazon/flex/scheduling/shared/models/NetworkFailure;", "Lcom/amazon/flex/scheduling/shared/models/OfferDetailsError;", "Lcom/amazon/flex/scheduling/shared/models/OfferError;", "Lcom/amazon/flex/scheduling/shared/models/OfferReplacementError;", "Lcom/amazon/flex/scheduling/shared/models/OperationFailure;", "Lcom/amazon/flex/scheduling/shared/models/ScheduleError;", "Lcom/amazon/flex/scheduling/shared/models/WorkOfferError;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class DataFailure implements Parcelable {
    public static final int $stable = 0;
    private final boolean retryable;

    private DataFailure(boolean z2) {
        this.retryable = z2;
    }

    public /* synthetic */ DataFailure(boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z2, null);
    }

    public /* synthetic */ DataFailure(boolean z2, DefaultConstructorMarker defaultConstructorMarker) {
        this(z2);
    }

    public final boolean getRetryable() {
        return this.retryable;
    }
}
