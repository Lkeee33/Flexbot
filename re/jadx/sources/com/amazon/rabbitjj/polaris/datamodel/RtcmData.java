package com.amazon.rabbitjj.polaris.datamodel;

import coil3.EventListener$Factory$$ExternalSyntheticLambda0;
import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import com.amazon.rabbitjj.common.datamodel.GeoLocation;
import com.google.firebase.FirebaseCommonRegistrar$$ExternalSyntheticLambda0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RtcmData.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\n\u0010\u0010\u001a\u00020\u0011H\u0096\u0080\u0004J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J'\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbitjj/polaris/datamodel/RtcmData;", "", ExecutionEventDaoConstants.COLUMN_SEQUENCE_ID, "", "data", "", "location", "Lcom/amazon/rabbitjj/common/datamodel/GeoLocation;", "<init>", "(I[BLcom/amazon/rabbitjj/common/datamodel/GeoLocation;)V", "getSequenceId", "()I", "getData", "()[B", "getLocation", "()Lcom/amazon/rabbitjj/common/datamodel/GeoLocation;", "toString", "", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RtcmData {
    private final byte[] data;
    private final GeoLocation location;
    private final int sequenceId;

    public RtcmData(int i2, byte[] data, GeoLocation location) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(location, "location");
        this.sequenceId = i2;
        this.data = data;
        this.location = location;
    }

    public static /* synthetic */ RtcmData copy$default(RtcmData rtcmData, int i2, byte[] bArr, GeoLocation geoLocation, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = rtcmData.sequenceId;
        }
        if ((i3 & 2) != 0) {
            bArr = rtcmData.data;
        }
        if ((i3 & 4) != 0) {
            geoLocation = rtcmData.location;
        }
        return rtcmData.copy(i2, bArr, geoLocation);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getSequenceId() {
        return this.sequenceId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final byte[] getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final GeoLocation getLocation() {
        return this.location;
    }

    public final RtcmData copy(int sequenceId, byte[] data, GeoLocation location) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(location, "location");
        return new RtcmData(sequenceId, data, location);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RtcmData)) {
            return false;
        }
        RtcmData rtcmData = (RtcmData) other;
        return this.sequenceId == rtcmData.sequenceId && Intrinsics.areEqual(this.data, rtcmData.data) && Intrinsics.areEqual(this.location, rtcmData.location);
    }

    public final byte[] getData() {
        return this.data;
    }

    public final GeoLocation getLocation() {
        return this.location;
    }

    public final int getSequenceId() {
        return this.sequenceId;
    }

    public int hashCode() {
        return this.location.hashCode() + FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m(Integer.hashCode(this.sequenceId) * 31, 31, this.data);
    }

    public String toString() {
        return EventListener$Factory$$ExternalSyntheticLambda0.m(this.sequenceId, this.data.length, "sequenceId: ", " - size: ");
    }
}
