package com.amazon.driversafety.telematics.debug;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BroadcastSensorDataRequest.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\r\u001a\u00020\u000eH\u0096\u0080\u0004J\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u001e\u0010\u0010\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001¢\u0006\u0002\u0010\u0011J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0019\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/amazon/driversafety/telematics/debug/BroadcastSensorDataRequest;", "", "sequence", "", "Lcom/amazon/driversafety/telematics/debug/BroadcastSensorDataSequenceEntry;", "<init>", "([Lcom/amazon/driversafety/telematics/debug/BroadcastSensorDataSequenceEntry;)V", "getSequence", "()[Lcom/amazon/driversafety/telematics/debug/BroadcastSensorDataSequenceEntry;", "[Lcom/amazon/driversafety/telematics/debug/BroadcastSensorDataSequenceEntry;", "equals", "", "other", "hashCode", "", "component1", "copy", "([Lcom/amazon/driversafety/telematics/debug/BroadcastSensorDataSequenceEntry;)Lcom/amazon/driversafety/telematics/debug/BroadcastSensorDataRequest;", "toString", "", "DriverSafetyTelemetryAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BroadcastSensorDataRequest {
    private final BroadcastSensorDataSequenceEntry[] sequence;

    public BroadcastSensorDataRequest(BroadcastSensorDataSequenceEntry[] sequence) {
        Intrinsics.checkNotNullParameter(sequence, "sequence");
        this.sequence = sequence;
    }

    public static /* synthetic */ BroadcastSensorDataRequest copy$default(BroadcastSensorDataRequest broadcastSensorDataRequest, BroadcastSensorDataSequenceEntry[] broadcastSensorDataSequenceEntryArr, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            broadcastSensorDataSequenceEntryArr = broadcastSensorDataRequest.sequence;
        }
        return broadcastSensorDataRequest.copy(broadcastSensorDataSequenceEntryArr);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BroadcastSensorDataSequenceEntry[] getSequence() {
        return this.sequence;
    }

    public final BroadcastSensorDataRequest copy(BroadcastSensorDataSequenceEntry[] sequence) {
        Intrinsics.checkNotNullParameter(sequence, "sequence");
        return new BroadcastSensorDataRequest(sequence);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(BroadcastSensorDataRequest.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.driversafety.telematics.debug.BroadcastSensorDataRequest");
        return Arrays.equals(this.sequence, ((BroadcastSensorDataRequest) other).sequence);
    }

    public final BroadcastSensorDataSequenceEntry[] getSequence() {
        return this.sequence;
    }

    public int hashCode() {
        return Arrays.hashCode(this.sequence);
    }

    public String toString() {
        return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("BroadcastSensorDataRequest(sequence=", Arrays.toString(this.sequence), CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
