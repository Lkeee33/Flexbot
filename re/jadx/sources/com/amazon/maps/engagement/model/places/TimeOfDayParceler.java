package com.amazon.maps.engagement.model.places;

import android.os.Parcel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parceler;

/* JADX INFO: compiled from: BusinessHours.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001c\u0010\b\u001a\u00020\t*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"}, d2 = {"Lcom/amazon/maps/engagement/model/places/TimeOfDayParceler;", "Lkotlinx/parcelize/Parceler;", "Lcom/amazon/maps/engagement/model/places/TimeOfDay;", "<init>", "()V", "create", "parcel", "Landroid/os/Parcel;", "write", "", "flags", "", "MapsEngagementAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TimeOfDayParceler implements Parceler<TimeOfDay> {
    public static final TimeOfDayParceler INSTANCE = new TimeOfDayParceler();

    private TimeOfDayParceler() {
    }

    /* JADX INFO: renamed from: create, reason: merged with bridge method [inline-methods] */
    public TimeOfDay m13991create(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        return new TimeOfDay(parcel.readInt(), parcel.readInt());
    }

    /* JADX INFO: renamed from: newArray, reason: merged with bridge method [inline-methods] */
    public /* bridge */ TimeOfDay[] m13992newArray(int i2) {
        return (TimeOfDay[]) Parceler.DefaultImpls.newArray(this, i2);
    }

    public void write(TimeOfDay timeOfDay, Parcel parcel, int i2) {
        Intrinsics.checkNotNullParameter(timeOfDay, "<this>");
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeInt(timeOfDay.getHours());
        parcel.writeInt(timeOfDay.getMinutes());
    }
}
