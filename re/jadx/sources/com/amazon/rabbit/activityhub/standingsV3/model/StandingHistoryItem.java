package com.amazon.rabbit.activityhub.standingsV3.model;

import a.G$$ExternalSyntheticOutline0;
import androidx.camera.video.internal.config.AudioConfigUtil$$ExternalSyntheticOutline1;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.lapin.utils.DateUtils;
import com.withpersona.sdk2.inquiry.network.dto.InquiryField;
import java.time.ZonedDateTime;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StandingHistoryItem.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0017\u001a\u00020\u0005H\u0096\u0080\u0004J\t\u0010\u0018\u001a\u00020\u0003HÂ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003¢\u0006\u0002\u0010\u000eJ2\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001¢\u0006\u0002\u0010\u001cJ\n\u0010\u001d\u001a\u00020\u0003HÖ\u0081\u0004R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001e"}, d2 = {"Lcom/amazon/rabbit/activityhub/standingsV3/model/StandingHistoryItem;", "", InquiryField.DateField.TYPE, "", "standingPosition", "", "keyMoment", "", "Lcom/amazon/rabbit/activityhub/standingsV3/model/StandingHistoryKeyMoment;", "<init>", "(Ljava/lang/String;I[Lcom/amazon/rabbit/activityhub/standingsV3/model/StandingHistoryKeyMoment;)V", "getStandingPosition", "()I", "getKeyMoment", "()[Lcom/amazon/rabbit/activityhub/standingsV3/model/StandingHistoryKeyMoment;", "[Lcom/amazon/rabbit/activityhub/standingsV3/model/StandingHistoryKeyMoment;", "dateTime", "Ljava/time/ZonedDateTime;", "getDateTime", "()Ljava/time/ZonedDateTime;", "equals", "", "other", "hashCode", "component1", "component2", "component3", "copy", "(Ljava/lang/String;I[Lcom/amazon/rabbit/activityhub/standingsV3/model/StandingHistoryKeyMoment;)Lcom/amazon/rabbit/activityhub/standingsV3/model/StandingHistoryItem;", "toString", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StandingHistoryItem {
    public static final int $stable = 8;
    private final String date;
    private final StandingHistoryKeyMoment[] keyMoment;
    private final int standingPosition;

    public StandingHistoryItem(String date, int i2, StandingHistoryKeyMoment[] keyMoment) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(keyMoment, "keyMoment");
        this.date = date;
        this.standingPosition = i2;
        this.keyMoment = keyMoment;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final String getDate() {
        return this.date;
    }

    public static /* synthetic */ StandingHistoryItem copy$default(StandingHistoryItem standingHistoryItem, String str, int i2, StandingHistoryKeyMoment[] standingHistoryKeyMomentArr, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = standingHistoryItem.date;
        }
        if ((i3 & 2) != 0) {
            i2 = standingHistoryItem.standingPosition;
        }
        if ((i3 & 4) != 0) {
            standingHistoryKeyMomentArr = standingHistoryItem.keyMoment;
        }
        return standingHistoryItem.copy(str, i2, standingHistoryKeyMomentArr);
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getStandingPosition() {
        return this.standingPosition;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final StandingHistoryKeyMoment[] getKeyMoment() {
        return this.keyMoment;
    }

    public final StandingHistoryItem copy(String date, int standingPosition, StandingHistoryKeyMoment[] keyMoment) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(keyMoment, "keyMoment");
        return new StandingHistoryItem(date, standingPosition, keyMoment);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(StandingHistoryItem.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.activityhub.standingsV3.model.StandingHistoryItem");
        StandingHistoryItem standingHistoryItem = (StandingHistoryItem) other;
        return Intrinsics.areEqual(this.date, standingHistoryItem.date) && this.standingPosition == standingHistoryItem.standingPosition && Arrays.equals(this.keyMoment, standingHistoryItem.keyMoment);
    }

    public final ZonedDateTime getDateTime() {
        return DateUtils.INSTANCE.parsedDateWithUTCTimeZoneAsLocalTimeZone(this.date);
    }

    public final StandingHistoryKeyMoment[] getKeyMoment() {
        return this.keyMoment;
    }

    public final int getStandingPosition() {
        return this.standingPosition;
    }

    public int hashCode() {
        return Arrays.hashCode(this.keyMoment) + (((this.date.hashCode() * 31) + this.standingPosition) * 31);
    }

    public String toString() {
        String str = this.date;
        int i2 = this.standingPosition;
        return G$$ExternalSyntheticOutline0.m(AudioConfigUtil$$ExternalSyntheticOutline1.m(i2, "StandingHistoryItem(date=", str, ", standingPosition=", ", keyMoment="), Arrays.toString(this.keyMoment), CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
