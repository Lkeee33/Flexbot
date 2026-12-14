package com.amazon.lastmile.rabbit.routeassignment.models;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RouteOffer.kt */
/* JADX INFO: loaded from: classes25.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/lastmile/rabbit/routeassignment/models/StagingLocation;", "", "name", "", "type", "Lcom/amazon/lastmile/rabbit/routeassignment/models/StagingLocationType;", "<init>", "(Ljava/lang/String;Lcom/amazon/lastmile/rabbit/routeassignment/models/StagingLocationType;)V", "getName", "()Ljava/lang/String;", "getType", "()Lcom/amazon/lastmile/rabbit/routeassignment/models/StagingLocationType;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "route-assignment-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StagingLocation {
    public static final int $stable = 0;
    private final String name;
    private final StagingLocationType type;

    public StagingLocation(String name, StagingLocationType type) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        this.name = name;
        this.type = type;
    }

    public static /* synthetic */ StagingLocation copy$default(StagingLocation stagingLocation, String str, StagingLocationType stagingLocationType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = stagingLocation.name;
        }
        if ((i2 & 2) != 0) {
            stagingLocationType = stagingLocation.type;
        }
        return stagingLocation.copy(str, stagingLocationType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final StagingLocationType getType() {
        return this.type;
    }

    public final StagingLocation copy(String name, StagingLocationType type) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        return new StagingLocation(name, type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StagingLocation)) {
            return false;
        }
        StagingLocation stagingLocation = (StagingLocation) other;
        return Intrinsics.areEqual(this.name, stagingLocation.name) && this.type == stagingLocation.type;
    }

    public final String getName() {
        return this.name;
    }

    public final StagingLocationType getType() {
        return this.type;
    }

    public int hashCode() {
        return this.type.hashCode() + (this.name.hashCode() * 31);
    }

    public String toString() {
        return "StagingLocation(name=" + this.name + ", type=" + this.type + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
