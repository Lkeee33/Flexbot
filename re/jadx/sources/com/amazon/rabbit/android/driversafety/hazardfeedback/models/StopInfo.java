package com.amazon.rabbit.android.driversafety.hazardfeedback.models;

import a.D$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.autofill.HintConstants;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import com.amazon.rabbit.android.data.stops.MagicStopsDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.joda.time.Interval;

/* JADX INFO: compiled from: StopInfo.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B;\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00000\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00000\tHÆ\u0003JE\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00000\tHÆ\u0001J\u0014\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020 HÖ\u0081\u0004J\n\u0010!\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00000\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/amazon/rabbit/android/driversafety/hazardfeedback/models/StopInfo;", "", PlaceEnrichmentDaoImpl.COL_PLACE_ID, "", "addressId", HintConstants.AUTOFILL_HINT_POSTAL_ADDRESS_STREET_ADDRESS, "completionInterval", "Lorg/joda/time/Interval;", MagicStopsDaoConstants.TABLE_SUBSTOPS, "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lorg/joda/time/Interval;Ljava/util/List;)V", "getPlaceId", "()Ljava/lang/String;", "getAddressId", "getStreetAddress", "getCompletionInterval", "()Lorg/joda/time/Interval;", "getSubstops", "()Ljava/util/List;", "setSubstops", "(Ljava/util/List;)V", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitHazardFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StopInfo {
    private final String addressId;
    private final transient Interval completionInterval;
    private final String placeId;
    private final transient String streetAddress;
    private transient List<StopInfo> substops;

    public StopInfo(String str, String addressId, String streetAddress, Interval interval, List<StopInfo> substops) {
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(streetAddress, "streetAddress");
        Intrinsics.checkNotNullParameter(substops, "substops");
        this.placeId = str;
        this.addressId = addressId;
        this.streetAddress = streetAddress;
        this.completionInterval = interval;
        this.substops = substops;
    }

    public /* synthetic */ StopInfo(String str, String str2, String str3, Interval interval, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, interval, (i2 & 16) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StopInfo copy$default(StopInfo stopInfo, String str, String str2, String str3, Interval interval, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = stopInfo.placeId;
        }
        if ((i2 & 2) != 0) {
            str2 = stopInfo.addressId;
        }
        if ((i2 & 4) != 0) {
            str3 = stopInfo.streetAddress;
        }
        if ((i2 & 8) != 0) {
            interval = stopInfo.completionInterval;
        }
        if ((i2 & 16) != 0) {
            list = stopInfo.substops;
        }
        List list2 = list;
        String str4 = str3;
        return stopInfo.copy(str, str2, str4, interval, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPlaceId() {
        return this.placeId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAddressId() {
        return this.addressId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStreetAddress() {
        return this.streetAddress;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Interval getCompletionInterval() {
        return this.completionInterval;
    }

    public final List<StopInfo> component5() {
        return this.substops;
    }

    public final StopInfo copy(String placeId, String addressId, String streetAddress, Interval completionInterval, List<StopInfo> substops) {
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(streetAddress, "streetAddress");
        Intrinsics.checkNotNullParameter(substops, "substops");
        return new StopInfo(placeId, addressId, streetAddress, completionInterval, substops);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StopInfo)) {
            return false;
        }
        StopInfo stopInfo = (StopInfo) other;
        return Intrinsics.areEqual(this.placeId, stopInfo.placeId) && Intrinsics.areEqual(this.addressId, stopInfo.addressId) && Intrinsics.areEqual(this.streetAddress, stopInfo.streetAddress) && Intrinsics.areEqual(this.completionInterval, stopInfo.completionInterval) && Intrinsics.areEqual(this.substops, stopInfo.substops);
    }

    public final String getAddressId() {
        return this.addressId;
    }

    public final Interval getCompletionInterval() {
        return this.completionInterval;
    }

    public final String getPlaceId() {
        return this.placeId;
    }

    public final String getStreetAddress() {
        return this.streetAddress;
    }

    public final List<StopInfo> getSubstops() {
        return this.substops;
    }

    public int hashCode() {
        String str = this.placeId;
        int iM = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m((str == null ? 0 : str.hashCode()) * 31, 31, this.addressId), 31, this.streetAddress);
        Interval interval = this.completionInterval;
        return this.substops.hashCode() + ((iM + (interval != null ? interval.hashCode() : 0)) * 31);
    }

    public final void setSubstops(List<StopInfo> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.substops = list;
    }

    public String toString() {
        String str = this.placeId;
        String str2 = this.addressId;
        String str3 = this.streetAddress;
        Interval interval = this.completionInterval;
        List<StopInfo> list = this.substops;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("StopInfo(placeId=", str, ", addressId=", str2, ", streetAddress=");
        sbM.append(str3);
        sbM.append(", completionInterval=");
        sbM.append(interval);
        sbM.append(", substops=");
        return D$$ExternalSyntheticOutline0.m(sbM, list, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
