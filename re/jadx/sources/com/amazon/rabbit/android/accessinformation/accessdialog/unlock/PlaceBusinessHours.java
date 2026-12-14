package com.amazon.rabbit.android.accessinformation.accessdialog.unlock;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.lastmile.itinerary.models.Day;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BusinessHoursSchedule.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u001a\u0010\u0004\u001a\u0016\u0012\b\u0012\u00060\u0006j\u0002`\u0007\u0012\u0004\u0012\u00020\b0\u0005j\u0002`\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0011\u001a\u0016\u0012\b\u0012\u00060\u0006j\u0002`\u0007\u0012\u0004\u0012\u00020\b0\u0005j\u0002`\tHÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u001c\b\u0002\u0010\u0004\u001a\u0016\u0012\b\u0012\u00060\u0006j\u0002`\u0007\u0012\u0004\u0012\u00020\b0\u0005j\u0002`\tHÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR%\u0010\u0004\u001a\u0016\u0012\b\u0012\u00060\u0006j\u0002`\u0007\u0012\u0004\u0012\u00020\b0\u0005j\u0002`\t¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/accessdialog/unlock/PlaceBusinessHours;", "", PlaceEnrichmentDaoImpl.COL_PLACE_ID, "", "schedule", "", "Lcom/amazon/lastmile/itinerary/models/Day;", "Lcom/amazon/rabbit/android/itinerary/models/bundles/Day;", "Lcom/amazon/rabbit/android/accessinformation/accessdialog/unlock/BusinessDaySchedule;", "Lcom/amazon/rabbit/android/accessinformation/accessdialog/unlock/BusinessHoursSchedule;", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "getPlaceId", "()Ljava/lang/String;", "getSchedule", "()Ljava/util/Map;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PlaceBusinessHours {
    public static final int $stable = 8;
    private final String placeId;
    private final Map<Day, BusinessDaySchedule> schedule;

    /* JADX WARN: Multi-variable type inference failed */
    public PlaceBusinessHours(String placeId, Map<Day, ? extends BusinessDaySchedule> schedule) {
        Intrinsics.checkNotNullParameter(placeId, "placeId");
        Intrinsics.checkNotNullParameter(schedule, "schedule");
        this.placeId = placeId;
        this.schedule = schedule;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlaceBusinessHours copy$default(PlaceBusinessHours placeBusinessHours, String str, Map map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = placeBusinessHours.placeId;
        }
        if ((i2 & 2) != 0) {
            map = placeBusinessHours.schedule;
        }
        return placeBusinessHours.copy(str, map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPlaceId() {
        return this.placeId;
    }

    public final Map<Day, BusinessDaySchedule> component2() {
        return this.schedule;
    }

    public final PlaceBusinessHours copy(String placeId, Map<Day, ? extends BusinessDaySchedule> schedule) {
        Intrinsics.checkNotNullParameter(placeId, "placeId");
        Intrinsics.checkNotNullParameter(schedule, "schedule");
        return new PlaceBusinessHours(placeId, schedule);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlaceBusinessHours)) {
            return false;
        }
        PlaceBusinessHours placeBusinessHours = (PlaceBusinessHours) other;
        return Intrinsics.areEqual(this.placeId, placeBusinessHours.placeId) && Intrinsics.areEqual(this.schedule, placeBusinessHours.schedule);
    }

    public final String getPlaceId() {
        return this.placeId;
    }

    public final Map<Day, BusinessDaySchedule> getSchedule() {
        return this.schedule;
    }

    public int hashCode() {
        return this.schedule.hashCode() + (this.placeId.hashCode() * 31);
    }

    public String toString() {
        return "PlaceBusinessHours(placeId=" + this.placeId + ", schedule=" + this.schedule + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
