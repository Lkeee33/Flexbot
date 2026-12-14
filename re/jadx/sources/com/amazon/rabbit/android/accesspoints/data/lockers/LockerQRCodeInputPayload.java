package com.amazon.rabbit.android.accesspoints.data.lockers;

import androidx.collection.ArraySet$$ExternalSyntheticOutline0;
import androidx.compose.runtime.CompositionImpl$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LockerQRCodeInput.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u0015\u001a\u00020\u0016J\u0016\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\u0018J\u0016\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\u001aJ\u0016\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\u001cJ\u0016\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\u001eJQ\u0010\u001f\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010#\u001a\u00020$HÖ\u0081\u0004J\n\u0010%\u001a\u00020\u0004HÖ\u0081\u0004R\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000e¨\u0006&"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/data/lockers/LockerQRCodeInputPayload;", "", "deliveries", "", "", "redirectDeliveries", "Lcom/amazon/rabbit/android/accesspoints/data/lockers/ScannableIDWithDimension;", "returnPickups", "reDeliveryPickups", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getDeliveries$RabbitAndroidAccessPoints_release", "()Ljava/util/List;", "setDeliveries$RabbitAndroidAccessPoints_release", "(Ljava/util/List;)V", "getRedirectDeliveries$RabbitAndroidAccessPoints_release", "setRedirectDeliveries$RabbitAndroidAccessPoints_release", "getReturnPickups$RabbitAndroidAccessPoints_release", "setReturnPickups$RabbitAndroidAccessPoints_release", "getReDeliveryPickups$RabbitAndroidAccessPoints_release", "setReDeliveryPickups$RabbitAndroidAccessPoints_release", "log", "", "component1", "component1$RabbitAndroidAccessPoints_release", "component2", "component2$RabbitAndroidAccessPoints_release", "component3", "component3$RabbitAndroidAccessPoints_release", "component4", "component4$RabbitAndroidAccessPoints_release", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LockerQRCodeInputPayload {
    private List<String> deliveries;
    private List<String> reDeliveryPickups;
    private List<ScannableIDWithDimension> redirectDeliveries;
    private List<String> returnPickups;

    public LockerQRCodeInputPayload() {
        this(null, null, null, null, 15, null);
    }

    public LockerQRCodeInputPayload(List<String> list, List<ScannableIDWithDimension> list2, List<String> list3, List<String> list4) {
        this.deliveries = list;
        this.redirectDeliveries = list2;
        this.returnPickups = list3;
        this.reDeliveryPickups = list4;
    }

    public /* synthetic */ LockerQRCodeInputPayload(List list, List list2, List list3, List list4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : list, (i2 & 2) != 0 ? null : list2, (i2 & 4) != 0 ? null : list3, (i2 & 8) != 0 ? null : list4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LockerQRCodeInputPayload copy$default(LockerQRCodeInputPayload lockerQRCodeInputPayload, List list, List list2, List list3, List list4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = lockerQRCodeInputPayload.deliveries;
        }
        if ((i2 & 2) != 0) {
            list2 = lockerQRCodeInputPayload.redirectDeliveries;
        }
        if ((i2 & 4) != 0) {
            list3 = lockerQRCodeInputPayload.returnPickups;
        }
        if ((i2 & 8) != 0) {
            list4 = lockerQRCodeInputPayload.reDeliveryPickups;
        }
        return lockerQRCodeInputPayload.copy(list, list2, list3, list4);
    }

    public final List<String> component1$RabbitAndroidAccessPoints_release() {
        return this.deliveries;
    }

    public final List<ScannableIDWithDimension> component2$RabbitAndroidAccessPoints_release() {
        return this.redirectDeliveries;
    }

    public final List<String> component3$RabbitAndroidAccessPoints_release() {
        return this.returnPickups;
    }

    public final List<String> component4$RabbitAndroidAccessPoints_release() {
        return this.reDeliveryPickups;
    }

    public final LockerQRCodeInputPayload copy(List<String> deliveries, List<ScannableIDWithDimension> redirectDeliveries, List<String> returnPickups, List<String> reDeliveryPickups) {
        return new LockerQRCodeInputPayload(deliveries, redirectDeliveries, returnPickups, reDeliveryPickups);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LockerQRCodeInputPayload)) {
            return false;
        }
        LockerQRCodeInputPayload lockerQRCodeInputPayload = (LockerQRCodeInputPayload) other;
        return Intrinsics.areEqual(this.deliveries, lockerQRCodeInputPayload.deliveries) && Intrinsics.areEqual(this.redirectDeliveries, lockerQRCodeInputPayload.redirectDeliveries) && Intrinsics.areEqual(this.returnPickups, lockerQRCodeInputPayload.returnPickups) && Intrinsics.areEqual(this.reDeliveryPickups, lockerQRCodeInputPayload.reDeliveryPickups);
    }

    public final List<String> getDeliveries$RabbitAndroidAccessPoints_release() {
        return this.deliveries;
    }

    public final List<String> getReDeliveryPickups$RabbitAndroidAccessPoints_release() {
        return this.reDeliveryPickups;
    }

    public final List<ScannableIDWithDimension> getRedirectDeliveries$RabbitAndroidAccessPoints_release() {
        return this.redirectDeliveries;
    }

    public final List<String> getReturnPickups$RabbitAndroidAccessPoints_release() {
        return this.returnPickups;
    }

    public int hashCode() {
        List<String> list = this.deliveries;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<ScannableIDWithDimension> list2 = this.redirectDeliveries;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.returnPickups;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<String> list4 = this.reDeliveryPickups;
        return iHashCode3 + (list4 != null ? list4.hashCode() : 0);
    }

    public final void log() {
        List<String> list = this.deliveries;
        if (list == null && this.redirectDeliveries == null && this.returnPickups == null && this.reDeliveryPickups == null) {
            RLog.e("LockerQRCodeInputPayload", "Tried to create a checkin qr code containing no scannable ids or access codes", (Throwable) null);
            return;
        }
        List<String> list2 = list;
        if (list2 != null && !list2.isEmpty()) {
            RLog.i("LockerQRCodeInputPayload", "With deliveries " + this.deliveries, (Throwable) null);
        }
        List<ScannableIDWithDimension> list3 = this.redirectDeliveries;
        if (list3 != null && !list3.isEmpty()) {
            RLog.i("LockerQRCodeInputPayload", "With redirects " + this.redirectDeliveries, (Throwable) null);
        }
        List<String> list4 = this.returnPickups;
        if (list4 != null && !list4.isEmpty()) {
            RLog.i("LockerQRCodeInputPayload", "With returns " + this.returnPickups, (Throwable) null);
        }
        List<String> list5 = this.reDeliveryPickups;
        if (list5 == null || list5.isEmpty()) {
            return;
        }
        RLog.i("LockerQRCodeInputPayload", "With pickups " + this.reDeliveryPickups, (Throwable) null);
    }

    public final void setDeliveries$RabbitAndroidAccessPoints_release(List<String> list) {
        this.deliveries = list;
    }

    public final void setReDeliveryPickups$RabbitAndroidAccessPoints_release(List<String> list) {
        this.reDeliveryPickups = list;
    }

    public final void setRedirectDeliveries$RabbitAndroidAccessPoints_release(List<ScannableIDWithDimension> list) {
        this.redirectDeliveries = list;
    }

    public final void setReturnPickups$RabbitAndroidAccessPoints_release(List<String> list) {
        this.returnPickups = list;
    }

    public String toString() {
        List<String> list = this.deliveries;
        List<ScannableIDWithDimension> list2 = this.redirectDeliveries;
        return ArraySet$$ExternalSyntheticOutline0.m(CompositionImpl$$ExternalSyntheticOutline0.m("LockerQRCodeInputPayload(deliveries=", ", redirectDeliveries=", ", returnPickups=", list, list2), this.returnPickups, ", reDeliveryPickups=", this.reDeliveryPickups, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
