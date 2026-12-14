package com.amazon.driversafety.safetyenforcement.enforcement;

import a.D$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline1;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.video.internal.config.AudioConfigUtil$$ExternalSyntheticOutline1;
import androidx.collection.FloatFloatMap$$ExternalSyntheticOutline1;
import com.amazon.driversafety.enforcement.models.EnforcementSummary$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.ees.gateway.EesSyncManager$$ExternalSyntheticLambda0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.core.Extras;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DriverSafetyEnforcementSummary.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003JA\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0001J\u0006\u0010#\u001a\u00020\u0005J\u0014\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0083\u0004J\n\u0010(\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010)\u001a\u00020\u0003HÖ\u0081\u0004J\u0016\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u0005R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006/"}, d2 = {"Lcom/amazon/driversafety/safetyenforcement/enforcement/DriverSafetyEnforcementSummary;", "Landroid/os/Parcelable;", "uuid", "", "totalPoints", "", Extras.INSTANT_OFFER_START_TIME, "", "endTime", "enforcements", "", "Lcom/amazon/driversafety/safetyenforcement/enforcement/DriverSafetyEnforcement;", "<init>", "(Ljava/lang/String;IJJLjava/util/List;)V", "getUuid", "()Ljava/lang/String;", "setUuid", "(Ljava/lang/String;)V", "getTotalPoints", "()I", "setTotalPoints", "(I)V", "getStartTime", "()J", "getEndTime", "getEnforcements", "()Ljava/util/List;", "setEnforcements", "(Ljava/util/List;)V", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "DriverSafetyEnforcement-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DriverSafetyEnforcementSummary implements Parcelable {
    public static final Parcelable.Creator<DriverSafetyEnforcementSummary> CREATOR = new Creator();
    private final long endTime;
    private List<DriverSafetyEnforcement> enforcements;
    private final long startTime;
    private int totalPoints;
    private String uuid;

    /* JADX INFO: compiled from: DriverSafetyEnforcementSummary.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<DriverSafetyEnforcementSummary> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DriverSafetyEnforcementSummary createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            int i2 = parcel.readInt();
            long j2 = parcel.readLong();
            long j3 = parcel.readLong();
            int i3 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i3);
            int iM = 0;
            while (iM != i3) {
                iM = EesSyncManager$$ExternalSyntheticLambda0.m(DriverSafetyEnforcement.CREATOR, parcel, arrayList, iM, 1);
            }
            return new DriverSafetyEnforcementSummary(string, i2, j2, j3, arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DriverSafetyEnforcementSummary[] newArray(int i2) {
            return new DriverSafetyEnforcementSummary[i2];
        }
    }

    public DriverSafetyEnforcementSummary(String uuid, int i2, long j2, long j3, List<DriverSafetyEnforcement> enforcements) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(enforcements, "enforcements");
        this.uuid = uuid;
        this.totalPoints = i2;
        this.startTime = j2;
        this.endTime = j3;
        this.enforcements = enforcements;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DriverSafetyEnforcementSummary copy$default(DriverSafetyEnforcementSummary driverSafetyEnforcementSummary, String str, int i2, long j2, long j3, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = driverSafetyEnforcementSummary.uuid;
        }
        if ((i3 & 2) != 0) {
            i2 = driverSafetyEnforcementSummary.totalPoints;
        }
        if ((i3 & 4) != 0) {
            j2 = driverSafetyEnforcementSummary.startTime;
        }
        if ((i3 & 8) != 0) {
            j3 = driverSafetyEnforcementSummary.endTime;
        }
        if ((i3 & 16) != 0) {
            list = driverSafetyEnforcementSummary.enforcements;
        }
        List list2 = list;
        long j4 = j3;
        return driverSafetyEnforcementSummary.copy(str, i2, j2, j4, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUuid() {
        return this.uuid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTotalPoints() {
        return this.totalPoints;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getStartTime() {
        return this.startTime;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getEndTime() {
        return this.endTime;
    }

    public final List<DriverSafetyEnforcement> component5() {
        return this.enforcements;
    }

    public final DriverSafetyEnforcementSummary copy(String uuid, int totalPoints, long startTime, long endTime, List<DriverSafetyEnforcement> enforcements) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(enforcements, "enforcements");
        return new DriverSafetyEnforcementSummary(uuid, totalPoints, startTime, endTime, enforcements);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DriverSafetyEnforcementSummary)) {
            return false;
        }
        DriverSafetyEnforcementSummary driverSafetyEnforcementSummary = (DriverSafetyEnforcementSummary) other;
        return Intrinsics.areEqual(this.uuid, driverSafetyEnforcementSummary.uuid) && this.totalPoints == driverSafetyEnforcementSummary.totalPoints && this.startTime == driverSafetyEnforcementSummary.startTime && this.endTime == driverSafetyEnforcementSummary.endTime && Intrinsics.areEqual(this.enforcements, driverSafetyEnforcementSummary.enforcements);
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final List<DriverSafetyEnforcement> getEnforcements() {
        return this.enforcements;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public final int getTotalPoints() {
        return this.totalPoints;
    }

    public final String getUuid() {
        return this.uuid;
    }

    public int hashCode() {
        return this.enforcements.hashCode() + F$$ExternalSyntheticOutline1.m(F$$ExternalSyntheticOutline1.m(F$$ExternalSyntheticOutline0.m(this.totalPoints, this.uuid.hashCode() * 31, 31), 31, this.startTime), 31, this.endTime);
    }

    public final void setEnforcements(List<DriverSafetyEnforcement> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.enforcements = list;
    }

    public final void setTotalPoints(int i2) {
        this.totalPoints = i2;
    }

    public final void setUuid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.uuid = str;
    }

    public String toString() {
        String str = this.uuid;
        int i2 = this.totalPoints;
        long j2 = this.startTime;
        long j3 = this.endTime;
        List<DriverSafetyEnforcement> list = this.enforcements;
        StringBuilder sbM = AudioConfigUtil$$ExternalSyntheticOutline1.m(i2, "DriverSafetyEnforcementSummary(uuid=", str, ", totalPoints=", ", startTime=");
        sbM.append(j2);
        FloatFloatMap$$ExternalSyntheticOutline1.m(j3, ", endTime=", ", enforcements=", sbM);
        return D$$ExternalSyntheticOutline0.m(sbM, list, CrashDetailKeys.CLOSED_PARENTHESIS);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.uuid);
        dest.writeInt(this.totalPoints);
        dest.writeLong(this.startTime);
        dest.writeLong(this.endTime);
        Iterator itM = EnforcementSummary$$ExternalSyntheticOutline0.m(this.enforcements, dest);
        while (itM.hasNext()) {
            ((DriverSafetyEnforcement) itM.next()).writeToParcel(dest, flags);
        }
    }
}
