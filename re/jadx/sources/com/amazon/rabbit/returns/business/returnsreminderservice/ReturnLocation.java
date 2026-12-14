package com.amazon.rabbit.returns.business.returnsreminderservice;

import a.D$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReturnsReminderServiceNotification.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/returns/business/returnsreminderservice/ReturnLocation;", "", "locationId", "", "locationName", "returnableItemExternalList", "", "Lcom/amazon/rabbit/returns/business/returnsreminderservice/ReturnableItemExternal;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getLocationId", "()Ljava/lang/String;", "getLocationName", "getReturnableItemExternalList", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ReturnLocation {
    private final String locationId;
    private final String locationName;
    private final List<ReturnableItemExternal> returnableItemExternalList;

    public ReturnLocation(String str, String str2, List<ReturnableItemExternal> list) {
        this.locationId = str;
        this.locationName = str2;
        this.returnableItemExternalList = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ReturnLocation copy$default(ReturnLocation returnLocation, String str, String str2, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = returnLocation.locationId;
        }
        if ((i2 & 2) != 0) {
            str2 = returnLocation.locationName;
        }
        if ((i2 & 4) != 0) {
            list = returnLocation.returnableItemExternalList;
        }
        return returnLocation.copy(str, str2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLocationId() {
        return this.locationId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLocationName() {
        return this.locationName;
    }

    public final List<ReturnableItemExternal> component3() {
        return this.returnableItemExternalList;
    }

    public final ReturnLocation copy(String locationId, String locationName, List<ReturnableItemExternal> returnableItemExternalList) {
        return new ReturnLocation(locationId, locationName, returnableItemExternalList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReturnLocation)) {
            return false;
        }
        ReturnLocation returnLocation = (ReturnLocation) other;
        return Intrinsics.areEqual(this.locationId, returnLocation.locationId) && Intrinsics.areEqual(this.locationName, returnLocation.locationName) && Intrinsics.areEqual(this.returnableItemExternalList, returnLocation.returnableItemExternalList);
    }

    public final String getLocationId() {
        return this.locationId;
    }

    public final String getLocationName() {
        return this.locationName;
    }

    public final List<ReturnableItemExternal> getReturnableItemExternalList() {
        return this.returnableItemExternalList;
    }

    public int hashCode() {
        String str = this.locationId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.locationName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<ReturnableItemExternal> list = this.returnableItemExternalList;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        String str = this.locationId;
        String str2 = this.locationName;
        return D$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("ReturnLocation(locationId=", str, ", locationName=", str2, ", returnableItemExternalList="), this.returnableItemExternalList, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
