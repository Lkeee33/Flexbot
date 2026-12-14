package com.amazon.location.nativeinterfaces;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.location.model.Location;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbitkirchhoff.locationcadence.LocationCadenceMessageParser;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InferredLocationResult.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0010J2\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001¢\u0006\u0002\u0010\u0017J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001f"}, d2 = {"Lcom/amazon/location/nativeinterfaces/InferredLocationResult;", "", "inputLocation", "Lcom/amazon/location/model/Location;", LocationCadenceMessageParser.KEY_STREAM, "Lcom/amazon/location/nativeinterfaces/InferredLocationStreamType;", "inferredLocation", "Lkotlin/Result;", "Lcom/amazon/location/nativeinterfaces/InferredLocation;", "<init>", "(Lcom/amazon/location/model/Location;Lcom/amazon/location/nativeinterfaces/InferredLocationStreamType;Ljava/lang/Object;)V", "getInputLocation", "()Lcom/amazon/location/model/Location;", "getStream", "()Lcom/amazon/location/nativeinterfaces/InferredLocationStreamType;", "getInferredLocation-d1pmJ48", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "component2", "component3", "component3-d1pmJ48", "copy", "(Lcom/amazon/location/model/Location;Lcom/amazon/location/nativeinterfaces/InferredLocationStreamType;Ljava/lang/Object;)Lcom/amazon/location/nativeinterfaces/InferredLocationResult;", "equals", "", "other", "hashCode", "", "toString", "", "LocationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class InferredLocationResult {
    private final Object inferredLocation;
    private final Location inputLocation;
    private final InferredLocationStreamType stream;

    public InferredLocationResult(Location inputLocation, InferredLocationStreamType stream, Object obj) {
        Intrinsics.checkNotNullParameter(inputLocation, "inputLocation");
        Intrinsics.checkNotNullParameter(stream, "stream");
        this.inputLocation = inputLocation;
        this.stream = stream;
        this.inferredLocation = obj;
    }

    public static /* synthetic */ InferredLocationResult copy$default(InferredLocationResult inferredLocationResult, Location location, InferredLocationStreamType inferredLocationStreamType, Result result, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            location = inferredLocationResult.inputLocation;
        }
        if ((i2 & 2) != 0) {
            inferredLocationStreamType = inferredLocationResult.stream;
        }
        if ((i2 & 4) != 0) {
            result = Result.m21537boximpl(inferredLocationResult.inferredLocation);
        }
        return inferredLocationResult.copy(location, inferredLocationStreamType, result.value);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Location getInputLocation() {
        return this.inputLocation;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final InferredLocationStreamType getStream() {
        return this.stream;
    }

    /* JADX INFO: renamed from: component3-d1pmJ48, reason: not valid java name and from getter */
    public final Object getInferredLocation() {
        return this.inferredLocation;
    }

    public final InferredLocationResult copy(Location inputLocation, InferredLocationStreamType stream, Object inferredLocation) {
        Intrinsics.checkNotNullParameter(inputLocation, "inputLocation");
        Intrinsics.checkNotNullParameter(stream, "stream");
        return new InferredLocationResult(inputLocation, stream, inferredLocation);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InferredLocationResult)) {
            return false;
        }
        InferredLocationResult inferredLocationResult = (InferredLocationResult) other;
        return Intrinsics.areEqual(this.inputLocation, inferredLocationResult.inputLocation) && this.stream == inferredLocationResult.stream && Result.m21540equalsimpl0(this.inferredLocation, inferredLocationResult.inferredLocation);
    }

    /* JADX INFO: renamed from: getInferredLocation-d1pmJ48, reason: not valid java name */
    public final Object m13916getInferredLocationd1pmJ48() {
        return this.inferredLocation;
    }

    public final Location getInputLocation() {
        return this.inputLocation;
    }

    public final InferredLocationStreamType getStream() {
        return this.stream;
    }

    public int hashCode() {
        return Result.m21543hashCodeimpl(this.inferredLocation) + ((this.stream.hashCode() + (this.inputLocation.hashCode() * 31)) * 31);
    }

    public String toString() {
        Location location = this.inputLocation;
        InferredLocationStreamType inferredLocationStreamType = this.stream;
        String strM21546toStringimpl = Result.m21546toStringimpl(this.inferredLocation);
        StringBuilder sb = new StringBuilder("InferredLocationResult(inputLocation=");
        sb.append(location);
        sb.append(", stream=");
        sb.append(inferredLocationStreamType);
        sb.append(", inferredLocation=");
        return G$$ExternalSyntheticOutline0.m(sb, strM21546toStringimpl, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
