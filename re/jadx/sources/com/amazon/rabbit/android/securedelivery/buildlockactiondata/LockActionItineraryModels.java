package com.amazon.rabbit.android.securedelivery.buildlockactiondata;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.data.stops.MagicStopsDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BuildLockActionDataTask.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\nJ\u001b\u0010\u000b\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/buildlockactiondata/LockActionItineraryModels;", "", MagicStopsDaoConstants.TABLE_SUBSTOPS, "", "Lcom/amazon/rabbit/android/securedelivery/buildlockactiondata/LockActionSubstop;", "<init>", "(Ljava/util/List;)V", "getSubstops$RabbitAndroidSecureDelivery_release", "()Ljava/util/List;", "component1", "component1$RabbitAndroidSecureDelivery_release", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LockActionItineraryModels {
    private final List<LockActionSubstop> substops;

    /* JADX WARN: Multi-variable type inference failed */
    public LockActionItineraryModels() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public LockActionItineraryModels(List<LockActionSubstop> list) {
        this.substops = list;
    }

    public /* synthetic */ LockActionItineraryModels(List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LockActionItineraryModels copy$default(LockActionItineraryModels lockActionItineraryModels, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = lockActionItineraryModels.substops;
        }
        return lockActionItineraryModels.copy(list);
    }

    public final List<LockActionSubstop> component1$RabbitAndroidSecureDelivery_release() {
        return this.substops;
    }

    public final LockActionItineraryModels copy(List<LockActionSubstop> substops) {
        return new LockActionItineraryModels(substops);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof LockActionItineraryModels) && Intrinsics.areEqual(this.substops, ((LockActionItineraryModels) other).substops);
    }

    public final List<LockActionSubstop> getSubstops$RabbitAndroidSecureDelivery_release() {
        return this.substops;
    }

    public int hashCode() {
        List<LockActionSubstop> list = this.substops;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        return j$a$$ExternalSyntheticOutline1.m("LockActionItineraryModels(substops=", CrashDetailKeys.CLOSED_PARENTHESIS, this.substops);
    }
}
