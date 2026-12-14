package com.amazon.maps.engagement.model.places;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.view.menu.CascadingMenuPopup$$ExternalSyntheticOutline0;
import com.amazon.driversafety.enforcement.models.EnforcementSummary$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.pqc.asn1.GMSSPrivateKey$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: BusinessHours.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0001$B'\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000f\u001a\u00020\u0010J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000f\u001a\u00020\u0010J\u0014\u0010\u0012\u001a\u00020\u00002\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÂ\u0003J+\u0010\u0016\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\u0017\u001a\u00020\u0018J\u0014\u0010\u0019\u001a\u00020\u000b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004J\u0016\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0018R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006%"}, d2 = {"Lcom/amazon/maps/engagement/model/places/BusinessHoursSet;", "Landroid/os/Parcelable;", "businessHours", "", "Lcom/amazon/maps/engagement/model/places/BusinessHours;", "originalBusinessHours", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getBusinessHours", "()Ljava/util/List;", "hasEdits", "", "getHasEdits", "()Z", "originalHours", "dayOfWeek", "Lcom/amazon/maps/engagement/model/places/DayOfWeek;", "currentHours", "withEdits", "editedHours", "component1", "component2", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "MapsEngagementAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BusinessHoursSet implements Parcelable {
    private static final int DEFAULT_CLOSING_HOUR = 17;
    private static final int DEFAULT_MINUTES = 0;
    private static final int DEFAULT_OPENING_HOUR = 9;
    private final List<BusinessHours> businessHours;
    private final List<BusinessHours> originalBusinessHours;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<BusinessHoursSet> CREATOR = new Creator();

    /* JADX INFO: compiled from: BusinessHours.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\b\u001a\u00020\tJ\u001a\u0010\n\u001a\u00020\t2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/amazon/maps/engagement/model/places/BusinessHoursSet$Companion;", "", "<init>", "()V", "DEFAULT_OPENING_HOUR", "", "DEFAULT_CLOSING_HOUR", "DEFAULT_MINUTES", "defaultBusinessHours", "Lcom/amazon/maps/engagement/model/places/BusinessHoursSet;", "fromServiceResponse", "response", "", "", "Lcom/amazon/maps/engagement/model/places/ServiceBusinessHours;", "MapsEngagementAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: BusinessHours.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[DayOfWeek.values().length];
                try {
                    iArr[DayOfWeek.SAT.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[DayOfWeek.SUN.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final BusinessHoursSet defaultBusinessHours() {
            List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new DayOfWeek[]{DayOfWeek.SUN, DayOfWeek.MON, DayOfWeek.TUE, DayOfWeek.WED, DayOfWeek.THU, DayOfWeek.FRI, DayOfWeek.SAT});
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10));
            Iterator it = listListOf.iterator();
            while (true) {
                int i2 = 2;
                List list = null;
                Object[] objArr = 0;
                if (!it.hasNext()) {
                    return new BusinessHoursSet(arrayList, list, i2, objArr == true ? 1 : 0);
                }
                DayOfWeek dayOfWeek = (DayOfWeek) it.next();
                int i3 = WhenMappings.$EnumSwitchMapping$0[dayOfWeek.ordinal()];
                arrayList.add((i3 == 1 || i3 == 2) ? new BusinessHours(dayOfWeek, null, null, BusinessHoursStatus.CLOSED) : new BusinessHours(dayOfWeek, new TimeOfDay(9, 0), new TimeOfDay(17, 0), BusinessHoursStatus.OPEN));
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final BusinessHoursSet fromServiceResponse(Map<String, ServiceBusinessHours> response) {
            Intrinsics.checkNotNullParameter(response, "response");
            ArrayList arrayList = new ArrayList();
            ServiceBusinessHours serviceBusinessHours = response.get("WEEKDAYS");
            Iterator it = CollectionsKt__CollectionsKt.listOf((Object[]) new DayOfWeek[]{DayOfWeek.SUN, DayOfWeek.MON, DayOfWeek.TUE, DayOfWeek.WED, DayOfWeek.THU, DayOfWeek.FRI, DayOfWeek.SAT}).iterator();
            while (true) {
                List list = null;
                Object[] objArr = 0;
                if (!it.hasNext()) {
                    return new BusinessHoursSet(arrayList, list, 2, objArr == true ? 1 : 0);
                }
                DayOfWeek dayOfWeek = (DayOfWeek) it.next();
                ServiceBusinessHours serviceBusinessHours2 = response.get(dayOfWeek.name());
                if (serviceBusinessHours2 != null) {
                    BusinessHoursStatus businessHoursStatus = serviceBusinessHours2.getOpen() ? BusinessHoursStatus.OPEN : BusinessHoursStatus.CLOSED;
                    TimeOfDay.Companion companion = TimeOfDay.INSTANCE;
                    arrayList.add(new BusinessHours(dayOfWeek, companion.fromMinutes(serviceBusinessHours2.getOpenHoursAsInt()), companion.fromMinutes(serviceBusinessHours2.getCloseHoursAsInt()), businessHoursStatus));
                } else if (!dayOfWeek.isWeekday() || serviceBusinessHours == null) {
                    arrayList.add(new BusinessHours(dayOfWeek, null, null, BusinessHoursStatus.UNKNOWN));
                } else {
                    BusinessHoursStatus businessHoursStatus2 = serviceBusinessHours.getOpen() ? BusinessHoursStatus.OPEN : BusinessHoursStatus.CLOSED;
                    TimeOfDay.Companion companion2 = TimeOfDay.INSTANCE;
                    arrayList.add(new BusinessHours(dayOfWeek, companion2.fromMinutes(serviceBusinessHours.getOpenHoursAsInt()), companion2.fromMinutes(serviceBusinessHours.getCloseHoursAsInt()), businessHoursStatus2));
                }
            }
        }
    }

    /* JADX INFO: compiled from: BusinessHours.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<BusinessHoursSet> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BusinessHoursSet createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i2 = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(i2);
            for (int i3 = 0; i3 != i2; i3++) {
                arrayList2.add(BusinessHoursParceler.INSTANCE.m13989create(parcel));
            }
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i4 = parcel.readInt();
                ArrayList arrayList3 = new ArrayList(i4);
                for (int i5 = 0; i5 != i4; i5++) {
                    arrayList3.add(BusinessHoursParceler.INSTANCE.m13989create(parcel));
                }
                arrayList = arrayList3;
            }
            return new BusinessHoursSet(arrayList2, arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BusinessHoursSet[] newArray(int i2) {
            return new BusinessHoursSet[i2];
        }
    }

    public BusinessHoursSet(List<BusinessHours> businessHours, List<BusinessHours> list) {
        Intrinsics.checkNotNullParameter(businessHours, "businessHours");
        this.businessHours = businessHours;
        this.originalBusinessHours = list;
    }

    public /* synthetic */ BusinessHoursSet(List list, List list2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i2 & 2) != 0 ? null : list2);
    }

    private final List<BusinessHours> component2() {
        return this.originalBusinessHours;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BusinessHoursSet copy$default(BusinessHoursSet businessHoursSet, List list, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = businessHoursSet.businessHours;
        }
        if ((i2 & 2) != 0) {
            list2 = businessHoursSet.originalBusinessHours;
        }
        return businessHoursSet.copy(list, list2);
    }

    public final List<BusinessHours> component1() {
        return this.businessHours;
    }

    public final BusinessHoursSet copy(List<BusinessHours> businessHours, List<BusinessHours> originalBusinessHours) {
        Intrinsics.checkNotNullParameter(businessHours, "businessHours");
        return new BusinessHoursSet(businessHours, originalBusinessHours);
    }

    public final BusinessHours currentHours(DayOfWeek dayOfWeek) {
        Object next;
        Intrinsics.checkNotNullParameter(dayOfWeek, "dayOfWeek");
        Iterator<T> it = this.businessHours.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((BusinessHours) next).getDayOfWeek() == dayOfWeek) {
                return (BusinessHours) next;
            }
        }
        next = null;
        return (BusinessHours) next;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BusinessHoursSet)) {
            return false;
        }
        BusinessHoursSet businessHoursSet = (BusinessHoursSet) other;
        return Intrinsics.areEqual(this.businessHours, businessHoursSet.businessHours) && Intrinsics.areEqual(this.originalBusinessHours, businessHoursSet.originalBusinessHours);
    }

    public final List<BusinessHours> getBusinessHours() {
        return this.businessHours;
    }

    public final boolean getHasEdits() {
        List<BusinessHours> list = this.originalBusinessHours;
        return (list == null || Intrinsics.areEqual(this.businessHours, list)) ? false : true;
    }

    public int hashCode() {
        int iHashCode = this.businessHours.hashCode() * 31;
        List<BusinessHours> list = this.originalBusinessHours;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public final BusinessHours originalHours(DayOfWeek dayOfWeek) {
        Intrinsics.checkNotNullParameter(dayOfWeek, "dayOfWeek");
        List<BusinessHours> list = this.originalBusinessHours;
        Object obj = null;
        if (list == null) {
            return null;
        }
        for (Object obj2 : list) {
            if (((BusinessHours) obj2).getDayOfWeek() == dayOfWeek) {
                obj = obj2;
                break;
            }
        }
        return (BusinessHours) obj;
    }

    public String toString() {
        return CascadingMenuPopup$$ExternalSyntheticOutline0.m("BusinessHoursSet(businessHours=", ", originalBusinessHours=", CrashDetailKeys.CLOSED_PARENTHESIS, this.businessHours, this.originalBusinessHours);
    }

    public final BusinessHoursSet withEdits(List<BusinessHours> editedHours) {
        Intrinsics.checkNotNullParameter(editedHours, "editedHours");
        List<BusinessHours> list = this.originalBusinessHours;
        if (list == null) {
            list = this.businessHours;
        }
        return new BusinessHoursSet(editedHours, list);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Iterator itM = EnforcementSummary$$ExternalSyntheticOutline0.m(this.businessHours, dest);
        while (itM.hasNext()) {
            BusinessHoursParceler.INSTANCE.write((BusinessHours) itM.next(), dest, flags);
        }
        List<BusinessHours> list = this.originalBusinessHours;
        if (list == null) {
            dest.writeInt(0);
            return;
        }
        Iterator itM2 = GMSSPrivateKey$$ExternalSyntheticOutline0.m(dest, list, 1);
        while (itM2.hasNext()) {
            BusinessHoursParceler.INSTANCE.write((BusinessHours) itM2.next(), dest, flags);
        }
    }
}
