package com.amazon.rabbit.android.accesspoints.data.partnerlocker.handshake;

import a.D$$ExternalSyntheticOutline0;
import androidx.compose.runtime.CompositionImpl$$ExternalSyntheticOutline0;
import com.amazon.ion.IonBufferConfiguration$Builder$$ExternalSyntheticLambda4;
import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PartnerLockerQRCodeOutput.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\"\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bw\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\u001aJ\u0016\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\u001cJ\u0016\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\u001eJ\u0016\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b J\u0016\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\"J\u0016\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b$J\u0016\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b&J\u0087\u0001\u0010'\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010+\u001a\u00020,HÖ\u0081\u0004J\n\u0010-\u001a\u00020\u0004HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u001c\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u001c\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u001c\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u001c\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u001c\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u00168@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006."}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/data/partnerlocker/handshake/Deliveries;", "", "delivered", "", "", "missing", "damaged", "technicalError", "noLockerAvailable", "lockerSpaceInsufficient", "notFound", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getDelivered$RabbitAndroidAccessPoints_release", "()Ljava/util/List;", "getMissing$RabbitAndroidAccessPoints_release", "getDamaged$RabbitAndroidAccessPoints_release", "getTechnicalError$RabbitAndroidAccessPoints_release", "getNoLockerAvailable$RabbitAndroidAccessPoints_release", "getLockerSpaceInsufficient$RabbitAndroidAccessPoints_release", "getNotFound$RabbitAndroidAccessPoints_release", ExecutionEventDaoConstants.COLUMN_RELEVANT_SCANNABLE_IDS, "", "getScannableIds$RabbitAndroidAccessPoints_release", "()Ljava/util/Set;", "component1", "component1$RabbitAndroidAccessPoints_release", "component2", "component2$RabbitAndroidAccessPoints_release", "component3", "component3$RabbitAndroidAccessPoints_release", "component4", "component4$RabbitAndroidAccessPoints_release", "component5", "component5$RabbitAndroidAccessPoints_release", "component6", "component6$RabbitAndroidAccessPoints_release", "component7", "component7$RabbitAndroidAccessPoints_release", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Deliveries {
    private final List<String> damaged;
    private final List<String> delivered;
    private final List<String> lockerSpaceInsufficient;
    private final List<String> missing;
    private final List<String> noLockerAvailable;
    private final List<String> notFound;
    private final List<String> technicalError;

    public Deliveries(List<String> list, List<String> list2, List<String> list3, List<String> list4, List<String> list5, List<String> list6, List<String> list7) {
        this.delivered = list;
        this.missing = list2;
        this.damaged = list3;
        this.technicalError = list4;
        this.noLockerAvailable = list5;
        this.lockerSpaceInsufficient = list6;
        this.notFound = list7;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Deliveries copy$default(Deliveries deliveries, List list, List list2, List list3, List list4, List list5, List list6, List list7, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = deliveries.delivered;
        }
        if ((i2 & 2) != 0) {
            list2 = deliveries.missing;
        }
        if ((i2 & 4) != 0) {
            list3 = deliveries.damaged;
        }
        if ((i2 & 8) != 0) {
            list4 = deliveries.technicalError;
        }
        if ((i2 & 16) != 0) {
            list5 = deliveries.noLockerAvailable;
        }
        if ((i2 & 32) != 0) {
            list6 = deliveries.lockerSpaceInsufficient;
        }
        if ((i2 & 64) != 0) {
            list7 = deliveries.notFound;
        }
        List list8 = list6;
        List list9 = list7;
        List list10 = list5;
        List list11 = list3;
        return deliveries.copy(list, list2, list11, list4, list10, list8, list9);
    }

    public final List<String> component1$RabbitAndroidAccessPoints_release() {
        return this.delivered;
    }

    public final List<String> component2$RabbitAndroidAccessPoints_release() {
        return this.missing;
    }

    public final List<String> component3$RabbitAndroidAccessPoints_release() {
        return this.damaged;
    }

    public final List<String> component4$RabbitAndroidAccessPoints_release() {
        return this.technicalError;
    }

    public final List<String> component5$RabbitAndroidAccessPoints_release() {
        return this.noLockerAvailable;
    }

    public final List<String> component6$RabbitAndroidAccessPoints_release() {
        return this.lockerSpaceInsufficient;
    }

    public final List<String> component7$RabbitAndroidAccessPoints_release() {
        return this.notFound;
    }

    public final Deliveries copy(List<String> delivered, List<String> missing, List<String> damaged, List<String> technicalError, List<String> noLockerAvailable, List<String> lockerSpaceInsufficient, List<String> notFound) {
        return new Deliveries(delivered, missing, damaged, technicalError, noLockerAvailable, lockerSpaceInsufficient, notFound);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Deliveries)) {
            return false;
        }
        Deliveries deliveries = (Deliveries) other;
        return Intrinsics.areEqual(this.delivered, deliveries.delivered) && Intrinsics.areEqual(this.missing, deliveries.missing) && Intrinsics.areEqual(this.damaged, deliveries.damaged) && Intrinsics.areEqual(this.technicalError, deliveries.technicalError) && Intrinsics.areEqual(this.noLockerAvailable, deliveries.noLockerAvailable) && Intrinsics.areEqual(this.lockerSpaceInsufficient, deliveries.lockerSpaceInsufficient) && Intrinsics.areEqual(this.notFound, deliveries.notFound);
    }

    public final List<String> getDamaged$RabbitAndroidAccessPoints_release() {
        return this.damaged;
    }

    public final List<String> getDelivered$RabbitAndroidAccessPoints_release() {
        return this.delivered;
    }

    public final List<String> getLockerSpaceInsufficient$RabbitAndroidAccessPoints_release() {
        return this.lockerSpaceInsufficient;
    }

    public final List<String> getMissing$RabbitAndroidAccessPoints_release() {
        return this.missing;
    }

    public final List<String> getNoLockerAvailable$RabbitAndroidAccessPoints_release() {
        return this.noLockerAvailable;
    }

    public final List<String> getNotFound$RabbitAndroidAccessPoints_release() {
        return this.notFound;
    }

    public final Set<String> getScannableIds$RabbitAndroidAccessPoints_release() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        List<String> list = this.delivered;
        if (list != null) {
            linkedHashSet.addAll(list);
        }
        List<String> list2 = this.missing;
        if (list2 != null) {
            linkedHashSet.addAll(list2);
        }
        List<String> list3 = this.damaged;
        if (list3 != null) {
            linkedHashSet.addAll(list3);
        }
        List<String> list4 = this.technicalError;
        if (list4 != null) {
            linkedHashSet.addAll(list4);
        }
        List<String> list5 = this.noLockerAvailable;
        if (list5 != null) {
            linkedHashSet.addAll(list5);
        }
        List<String> list6 = this.lockerSpaceInsufficient;
        if (list6 != null) {
            linkedHashSet.addAll(list6);
        }
        List<String> list7 = this.notFound;
        if (list7 != null) {
            linkedHashSet.addAll(list7);
        }
        return CollectionsKt___CollectionsKt.toSet(linkedHashSet);
    }

    public final List<String> getTechnicalError$RabbitAndroidAccessPoints_release() {
        return this.technicalError;
    }

    public int hashCode() {
        List<String> list = this.delivered;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.missing;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.damaged;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<String> list4 = this.technicalError;
        int iHashCode4 = (iHashCode3 + (list4 == null ? 0 : list4.hashCode())) * 31;
        List<String> list5 = this.noLockerAvailable;
        int iHashCode5 = (iHashCode4 + (list5 == null ? 0 : list5.hashCode())) * 31;
        List<String> list6 = this.lockerSpaceInsufficient;
        int iHashCode6 = (iHashCode5 + (list6 == null ? 0 : list6.hashCode())) * 31;
        List<String> list7 = this.notFound;
        return iHashCode6 + (list7 != null ? list7.hashCode() : 0);
    }

    public String toString() {
        List<String> list = this.delivered;
        List<String> list2 = this.missing;
        List<String> list3 = this.damaged;
        List<String> list4 = this.technicalError;
        List<String> list5 = this.noLockerAvailable;
        List<String> list6 = this.lockerSpaceInsufficient;
        List<String> list7 = this.notFound;
        StringBuilder sbM = CompositionImpl$$ExternalSyntheticOutline0.m("Deliveries(delivered=", ", missing=", ", damaged=", list, list2);
        IonBufferConfiguration$Builder$$ExternalSyntheticLambda4.m(sbM, list3, ", technicalError=", list4, ", noLockerAvailable=");
        IonBufferConfiguration$Builder$$ExternalSyntheticLambda4.m(sbM, list5, ", lockerSpaceInsufficient=", list6, ", notFound=");
        return D$$ExternalSyntheticOutline0.m(sbM, list7, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
