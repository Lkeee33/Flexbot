package com.amazon.nav.maneuver;

import a.F$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline3;
import a.J$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.annotation.DrawableRes;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.location.model.Distance;
import com.amazon.location.model.geofence.LatLng;
import com.amazon.nav.navigation.Road;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbitkirchhoff.locationcadence.LocationCadenceMessageParser;
import com.google.protobuf.MessageSchema$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Maneuver.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b%\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\n\u0012\u0006\u0010\u0010\u001a\u00020\u0005\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\b\b\u0001\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\t\u0010)\u001a\u00020\u0007HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\nHÆ\u0003J\t\u0010,\u001a\u00020\fHÆ\u0003J\t\u0010-\u001a\u00020\u000eHÆ\u0003J\t\u0010.\u001a\u00020\nHÆ\u0003J\t\u0010/\u001a\u00020\u0005HÆ\u0003J\t\u00100\u001a\u00020\u0012HÆ\u0003J\t\u00101\u001a\u00020\u0012HÆ\u0003Jw\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\n2\b\b\u0002\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0003\u0010\u0013\u001a\u00020\u0012HÆ\u0001J\u0014\u00103\u001a\u00020\n2\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00105\u001a\u00020\u0012HÖ\u0081\u0004J\n\u00106\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u001dR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u000f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001dR\u0011\u0010\u0010\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0019R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u0013\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b&\u0010%¨\u00067"}, d2 = {"Lcom/amazon/nav/maneuver/Maneuver;", "", "maneuverCode", "Lcom/amazon/nav/maneuver/ManeuverCode;", LocationCadenceMessageParser.KEY_COMMAND, "", "distance", "Lcom/amazon/location/model/Distance;", "exitName", "isDestination", "", "point", "Lcom/amazon/location/model/geofence/LatLng;", "road", "Lcom/amazon/nav/navigation/Road;", "stackAdvise", "instruction", "roundaboutExitNumber", "", "imageId", "<init>", "(Lcom/amazon/nav/maneuver/ManeuverCode;Ljava/lang/String;Lcom/amazon/location/model/Distance;Ljava/lang/String;ZLcom/amazon/location/model/geofence/LatLng;Lcom/amazon/nav/navigation/Road;ZLjava/lang/String;II)V", "getManeuverCode", "()Lcom/amazon/nav/maneuver/ManeuverCode;", "getCommand", "()Ljava/lang/String;", "getDistance", "()Lcom/amazon/location/model/Distance;", "getExitName", "()Z", "getPoint", "()Lcom/amazon/location/model/geofence/LatLng;", "getRoad", "()Lcom/amazon/nav/navigation/Road;", "getStackAdvise", "getInstruction", "getRoundaboutExitNumber", "()I", "getImageId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "hashCode", "toString", "NavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Maneuver {
    private final String command;
    private final Distance distance;
    private final String exitName;
    private final int imageId;
    private final String instruction;
    private final boolean isDestination;
    private final ManeuverCode maneuverCode;
    private final LatLng point;
    private final Road road;
    private final int roundaboutExitNumber;
    private final boolean stackAdvise;

    public Maneuver(ManeuverCode maneuverCode, String command, Distance distance, String exitName, boolean z2, LatLng point, Road road, boolean z3, String instruction, int i2, @DrawableRes int i3) {
        Intrinsics.checkNotNullParameter(maneuverCode, "maneuverCode");
        Intrinsics.checkNotNullParameter(command, "command");
        Intrinsics.checkNotNullParameter(distance, "distance");
        Intrinsics.checkNotNullParameter(exitName, "exitName");
        Intrinsics.checkNotNullParameter(point, "point");
        Intrinsics.checkNotNullParameter(road, "road");
        Intrinsics.checkNotNullParameter(instruction, "instruction");
        this.maneuverCode = maneuverCode;
        this.command = command;
        this.distance = distance;
        this.exitName = exitName;
        this.isDestination = z2;
        this.point = point;
        this.road = road;
        this.stackAdvise = z3;
        this.instruction = instruction;
        this.roundaboutExitNumber = i2;
        this.imageId = i3;
    }

    public static /* synthetic */ Maneuver copy$default(Maneuver maneuver, ManeuverCode maneuverCode, String str, Distance distance, String str2, boolean z2, LatLng latLng, Road road, boolean z3, String str3, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            maneuverCode = maneuver.maneuverCode;
        }
        if ((i4 & 2) != 0) {
            str = maneuver.command;
        }
        if ((i4 & 4) != 0) {
            distance = maneuver.distance;
        }
        if ((i4 & 8) != 0) {
            str2 = maneuver.exitName;
        }
        if ((i4 & 16) != 0) {
            z2 = maneuver.isDestination;
        }
        if ((i4 & 32) != 0) {
            latLng = maneuver.point;
        }
        if ((i4 & 64) != 0) {
            road = maneuver.road;
        }
        if ((i4 & 128) != 0) {
            z3 = maneuver.stackAdvise;
        }
        if ((i4 & 256) != 0) {
            str3 = maneuver.instruction;
        }
        if ((i4 & 512) != 0) {
            i2 = maneuver.roundaboutExitNumber;
        }
        if ((i4 & 1024) != 0) {
            i3 = maneuver.imageId;
        }
        int i5 = i2;
        int i6 = i3;
        boolean z4 = z3;
        String str4 = str3;
        LatLng latLng2 = latLng;
        Road road2 = road;
        boolean z5 = z2;
        Distance distance2 = distance;
        return maneuver.copy(maneuverCode, str, distance2, str2, z5, latLng2, road2, z4, str4, i5, i6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ManeuverCode getManeuverCode() {
        return this.maneuverCode;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getRoundaboutExitNumber() {
        return this.roundaboutExitNumber;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getImageId() {
        return this.imageId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCommand() {
        return this.command;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Distance getDistance() {
        return this.distance;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getExitName() {
        return this.exitName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsDestination() {
        return this.isDestination;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final LatLng getPoint() {
        return this.point;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Road getRoad() {
        return this.road;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getStackAdvise() {
        return this.stackAdvise;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getInstruction() {
        return this.instruction;
    }

    public final Maneuver copy(ManeuverCode maneuverCode, String command, Distance distance, String exitName, boolean isDestination, LatLng point, Road road, boolean stackAdvise, String instruction, int roundaboutExitNumber, @DrawableRes int imageId) {
        Intrinsics.checkNotNullParameter(maneuverCode, "maneuverCode");
        Intrinsics.checkNotNullParameter(command, "command");
        Intrinsics.checkNotNullParameter(distance, "distance");
        Intrinsics.checkNotNullParameter(exitName, "exitName");
        Intrinsics.checkNotNullParameter(point, "point");
        Intrinsics.checkNotNullParameter(road, "road");
        Intrinsics.checkNotNullParameter(instruction, "instruction");
        return new Maneuver(maneuverCode, command, distance, exitName, isDestination, point, road, stackAdvise, instruction, roundaboutExitNumber, imageId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Maneuver)) {
            return false;
        }
        Maneuver maneuver = (Maneuver) other;
        return this.maneuverCode == maneuver.maneuverCode && Intrinsics.areEqual(this.command, maneuver.command) && Intrinsics.areEqual(this.distance, maneuver.distance) && Intrinsics.areEqual(this.exitName, maneuver.exitName) && this.isDestination == maneuver.isDestination && Intrinsics.areEqual(this.point, maneuver.point) && Intrinsics.areEqual(this.road, maneuver.road) && this.stackAdvise == maneuver.stackAdvise && Intrinsics.areEqual(this.instruction, maneuver.instruction) && this.roundaboutExitNumber == maneuver.roundaboutExitNumber && this.imageId == maneuver.imageId;
    }

    public final String getCommand() {
        return this.command;
    }

    public final Distance getDistance() {
        return this.distance;
    }

    public final String getExitName() {
        return this.exitName;
    }

    public final int getImageId() {
        return this.imageId;
    }

    public final String getInstruction() {
        return this.instruction;
    }

    public final ManeuverCode getManeuverCode() {
        return this.maneuverCode;
    }

    public final LatLng getPoint() {
        return this.point;
    }

    public final Road getRoad() {
        return this.road;
    }

    public final int getRoundaboutExitNumber() {
        return this.roundaboutExitNumber;
    }

    public final boolean getStackAdvise() {
        return this.stackAdvise;
    }

    public int hashCode() {
        return Integer.hashCode(this.imageId) + F$$ExternalSyntheticOutline0.m(this.roundaboutExitNumber, c$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m((this.road.hashCode() + MessageSchema$$ExternalSyntheticOutline0.m(this.point, J$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m((this.distance.hashCode() + c$$ExternalSyntheticOutline0.m(this.maneuverCode.hashCode() * 31, 31, this.command)) * 31, 31, this.exitName), 31, this.isDestination), 31)) * 31, 31, this.stackAdvise), 31, this.instruction), 31);
    }

    public final boolean isDestination() {
        return this.isDestination;
    }

    public String toString() {
        ManeuverCode maneuverCode = this.maneuverCode;
        String str = this.command;
        Distance distance = this.distance;
        String str2 = this.exitName;
        boolean z2 = this.isDestination;
        LatLng latLng = this.point;
        Road road = this.road;
        boolean z3 = this.stackAdvise;
        String str3 = this.instruction;
        int i2 = this.roundaboutExitNumber;
        int i3 = this.imageId;
        StringBuilder sb = new StringBuilder("Maneuver(maneuverCode=");
        sb.append(maneuverCode);
        sb.append(", command=");
        sb.append(str);
        sb.append(", distance=");
        sb.append(distance);
        sb.append(", exitName=");
        sb.append(str2);
        sb.append(", isDestination=");
        sb.append(z2);
        sb.append(", point=");
        sb.append(latLng);
        sb.append(", road=");
        sb.append(road);
        sb.append(", stackAdvise=");
        sb.append(z3);
        sb.append(", instruction=");
        F$$ExternalSyntheticOutline3.m(i2, str3, ", roundaboutExitNumber=", ", imageId=", sb);
        return ExifInterface$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, i3, sb);
    }
}
