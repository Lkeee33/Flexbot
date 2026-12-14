package com.amazon.rabbit.android.onroad.presentation.wayfinding.substoppin;

import a.F$$ExternalSyntheticOutline0;
import androidx.media3.muxer.ByteBufferAllocator$$ExternalSyntheticLambda0;
import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SubstopPinFactory.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\nHÆ\u0003J;\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0014\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020\bHÖ\u0081\u0004J\n\u0010 \u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006!"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/wayfinding/substoppin/SubstopPin;", "", "substopId", "", "latitude", "", "longitude", "index", "", "state", "Lcom/amazon/rabbit/android/onroad/presentation/wayfinding/substoppin/SubstopPinState;", "<init>", "(Ljava/lang/String;DDILcom/amazon/rabbit/android/onroad/presentation/wayfinding/substoppin/SubstopPinState;)V", "getSubstopId", "()Ljava/lang/String;", "getLatitude", "()D", "getLongitude", "getIndex", "()I", "getState", "()Lcom/amazon/rabbit/android/onroad/presentation/wayfinding/substoppin/SubstopPinState;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SubstopPin {
    private final int index;
    private final double latitude;
    private final double longitude;
    private final SubstopPinState state;
    private final String substopId;

    public SubstopPin(String substopId, double d2, double d3, int i2, SubstopPinState state) {
        Intrinsics.checkNotNullParameter(substopId, "substopId");
        Intrinsics.checkNotNullParameter(state, "state");
        this.substopId = substopId;
        this.latitude = d2;
        this.longitude = d3;
        this.index = i2;
        this.state = state;
    }

    public /* synthetic */ SubstopPin(String str, double d2, double d3, int i2, SubstopPinState substopPinState, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, d2, d3, i2, (i3 & 16) != 0 ? SubstopPinState.CURRENT_PENDING : substopPinState);
    }

    public static /* synthetic */ SubstopPin copy$default(SubstopPin substopPin, String str, double d2, double d3, int i2, SubstopPinState substopPinState, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = substopPin.substopId;
        }
        if ((i3 & 2) != 0) {
            d2 = substopPin.latitude;
        }
        if ((i3 & 4) != 0) {
            d3 = substopPin.longitude;
        }
        if ((i3 & 8) != 0) {
            i2 = substopPin.index;
        }
        if ((i3 & 16) != 0) {
            substopPinState = substopPin.state;
        }
        double d4 = d3;
        return substopPin.copy(str, d2, d4, i2, substopPinState);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSubstopId() {
        return this.substopId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getLatitude() {
        return this.latitude;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getLongitude() {
        return this.longitude;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getIndex() {
        return this.index;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final SubstopPinState getState() {
        return this.state;
    }

    public final SubstopPin copy(String substopId, double latitude, double longitude, int index, SubstopPinState state) {
        Intrinsics.checkNotNullParameter(substopId, "substopId");
        Intrinsics.checkNotNullParameter(state, "state");
        return new SubstopPin(substopId, latitude, longitude, index, state);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubstopPin)) {
            return false;
        }
        SubstopPin substopPin = (SubstopPin) other;
        return Intrinsics.areEqual(this.substopId, substopPin.substopId) && Double.compare(this.latitude, substopPin.latitude) == 0 && Double.compare(this.longitude, substopPin.longitude) == 0 && this.index == substopPin.index && this.state == substopPin.state;
    }

    public final int getIndex() {
        return this.index;
    }

    public final double getLatitude() {
        return this.latitude;
    }

    public final double getLongitude() {
        return this.longitude;
    }

    public final SubstopPinState getState() {
        return this.state;
    }

    public final String getSubstopId() {
        return this.substopId;
    }

    public int hashCode() {
        return this.state.hashCode() + F$$ExternalSyntheticOutline0.m(this.index, ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.longitude, ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.latitude, this.substopId.hashCode() * 31, 31), 31), 31);
    }

    public String toString() {
        String str = this.substopId;
        double d2 = this.latitude;
        double d3 = this.longitude;
        int i2 = this.index;
        SubstopPinState substopPinState = this.state;
        StringBuilder sb = new StringBuilder("SubstopPin(substopId=");
        sb.append(str);
        sb.append(", latitude=");
        sb.append(d2);
        FtsTableInfo$$ExternalSyntheticOutline0.m(d3, ", longitude=", ", index=", sb);
        sb.append(i2);
        sb.append(", state=");
        sb.append(substopPinState);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
