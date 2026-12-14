package com.amazon.rabbit.android.business.businesshours;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.stops.model.Stop;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.shared.deeplinking.DeeplinkManagerKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BusinessHoursPhotoCaptureContract.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\rJ\u000e\u0010\u000e\u001a\u00020\u0005HÀ\u0003¢\u0006\u0002\b\u000fJ\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/business/businesshours/BusinessHoursPhotoCaptureContract;", "", "stop", "Lcom/amazon/rabbit/android/data/stops/model/Stop;", DeeplinkManagerKt.VALID_HOST, "Lcom/amazon/rabbit/android/business/businesshours/BusinessHoursPhotoCaptureCallbacks;", "<init>", "(Lcom/amazon/rabbit/android/data/stops/model/Stop;Lcom/amazon/rabbit/android/business/businesshours/BusinessHoursPhotoCaptureCallbacks;)V", "getStop$app_StandaloneDefaultPermProdRelease", "()Lcom/amazon/rabbit/android/data/stops/model/Stop;", "getCallbacks$app_StandaloneDefaultPermProdRelease", "()Lcom/amazon/rabbit/android/business/businesshours/BusinessHoursPhotoCaptureCallbacks;", "component1", "component1$app_StandaloneDefaultPermProdRelease", "component2", "component2$app_StandaloneDefaultPermProdRelease", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BusinessHoursPhotoCaptureContract {
    public static final int $stable = 8;
    private final BusinessHoursPhotoCaptureCallbacks callbacks;
    private final Stop stop;

    public BusinessHoursPhotoCaptureContract(Stop stop, BusinessHoursPhotoCaptureCallbacks callbacks) {
        Intrinsics.checkNotNullParameter(stop, "stop");
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        this.stop = stop;
        this.callbacks = callbacks;
    }

    public static /* synthetic */ BusinessHoursPhotoCaptureContract copy$default(BusinessHoursPhotoCaptureContract businessHoursPhotoCaptureContract, Stop stop, BusinessHoursPhotoCaptureCallbacks businessHoursPhotoCaptureCallbacks, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            stop = businessHoursPhotoCaptureContract.stop;
        }
        if ((i2 & 2) != 0) {
            businessHoursPhotoCaptureCallbacks = businessHoursPhotoCaptureContract.callbacks;
        }
        return businessHoursPhotoCaptureContract.copy(stop, businessHoursPhotoCaptureCallbacks);
    }

    /* JADX INFO: renamed from: component1$app_StandaloneDefaultPermProdRelease, reason: from getter */
    public final Stop getStop() {
        return this.stop;
    }

    /* JADX INFO: renamed from: component2$app_StandaloneDefaultPermProdRelease, reason: from getter */
    public final BusinessHoursPhotoCaptureCallbacks getCallbacks() {
        return this.callbacks;
    }

    public final BusinessHoursPhotoCaptureContract copy(Stop stop, BusinessHoursPhotoCaptureCallbacks callbacks) {
        Intrinsics.checkNotNullParameter(stop, "stop");
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        return new BusinessHoursPhotoCaptureContract(stop, callbacks);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BusinessHoursPhotoCaptureContract)) {
            return false;
        }
        BusinessHoursPhotoCaptureContract businessHoursPhotoCaptureContract = (BusinessHoursPhotoCaptureContract) other;
        return Intrinsics.areEqual(this.stop, businessHoursPhotoCaptureContract.stop) && Intrinsics.areEqual(this.callbacks, businessHoursPhotoCaptureContract.callbacks);
    }

    public final BusinessHoursPhotoCaptureCallbacks getCallbacks$app_StandaloneDefaultPermProdRelease() {
        return this.callbacks;
    }

    public final Stop getStop$app_StandaloneDefaultPermProdRelease() {
        return this.stop;
    }

    public int hashCode() {
        return this.callbacks.hashCode() + (this.stop.hashCode() * 31);
    }

    public String toString() {
        return "BusinessHoursPhotoCaptureContract(stop=" + this.stop + ", callbacks=" + this.callbacks + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
