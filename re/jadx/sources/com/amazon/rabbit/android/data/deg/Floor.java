package com.amazon.rabbit.android.data.deg;

import a.F$$ExternalSyntheticOutline0;
import a.G$$ExternalSyntheticOutline0;
import androidx.camera.video.internal.config.AudioConfigUtil$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;

/* JADX INFO: compiled from: Floor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/data/deg/Floor;", "", "floorId", "", EnrichmentsDaoConstants.COL_FLOOR_INDEX, "", "floorDisplay", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getFloorId", "()Ljava/lang/String;", "getFloorIndex", "()I", "getFloorDisplay", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class Floor {
    private final String floorDisplay;
    private final String floorId;
    private final int floorIndex;

    public Floor(String floorId, int i2, String floorDisplay) {
        Intrinsics.checkNotNullParameter(floorId, "floorId");
        Intrinsics.checkNotNullParameter(floorDisplay, "floorDisplay");
        this.floorId = floorId;
        this.floorIndex = i2;
        this.floorDisplay = floorDisplay;
    }

    public static /* synthetic */ Floor copy$default(Floor floor, String str, int i2, String str2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = floor.floorId;
        }
        if ((i3 & 2) != 0) {
            i2 = floor.floorIndex;
        }
        if ((i3 & 4) != 0) {
            str2 = floor.floorDisplay;
        }
        return floor.copy(str, i2, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFloorId() {
        return this.floorId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getFloorIndex() {
        return this.floorIndex;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFloorDisplay() {
        return this.floorDisplay;
    }

    public final Floor copy(String floorId, int floorIndex, String floorDisplay) {
        Intrinsics.checkNotNullParameter(floorId, "floorId");
        Intrinsics.checkNotNullParameter(floorDisplay, "floorDisplay");
        return new Floor(floorId, floorIndex, floorDisplay);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Floor)) {
            return false;
        }
        Floor floor = (Floor) other;
        return Intrinsics.areEqual(this.floorId, floor.floorId) && this.floorIndex == floor.floorIndex && Intrinsics.areEqual(this.floorDisplay, floor.floorDisplay);
    }

    public final String getFloorDisplay() {
        return this.floorDisplay;
    }

    public final String getFloorId() {
        return this.floorId;
    }

    public final int getFloorIndex() {
        return this.floorIndex;
    }

    public int hashCode() {
        return this.floorDisplay.hashCode() + F$$ExternalSyntheticOutline0.m(this.floorIndex, this.floorId.hashCode() * 31, 31);
    }

    public String toString() {
        String str = this.floorId;
        int i2 = this.floorIndex;
        return G$$ExternalSyntheticOutline0.m(AudioConfigUtil$$ExternalSyntheticOutline1.m(i2, "Floor(floorId=", str, ", floorIndex=", ", floorDisplay="), this.floorDisplay, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
