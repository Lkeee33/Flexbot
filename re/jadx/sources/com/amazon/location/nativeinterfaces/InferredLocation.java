package com.amazon.location.nativeinterfaces;

import com.amazon.location.model.Location;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.ULong;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InferredLocation.kt */
/* JADX INFO: loaded from: classes25.dex */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0016B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/location/nativeinterfaces/InferredLocation;", "", "location", "Lcom/amazon/location/model/Location;", "metadata", "Lcom/amazon/location/nativeinterfaces/InferredLocation$Metadata;", "<init>", "(Lcom/amazon/location/model/Location;Lcom/amazon/location/nativeinterfaces/InferredLocation$Metadata;)V", "getLocation", "()Lcom/amazon/location/model/Location;", "getMetadata", "()Lcom/amazon/location/nativeinterfaces/InferredLocation$Metadata;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Metadata", "LocationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class InferredLocation {
    private final Location location;
    private final Metadata metadata;

    /* JADX INFO: compiled from: InferredLocation.kt */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\b\rJ\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J$\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\b\u0010J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0005HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/location/nativeinterfaces/InferredLocation$Metadata;", "", "roadSegmentId", "Lkotlin/ULong;", "datasetId", "", "<init>", "(Lkotlin/ULong;Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getRoadSegmentId-6VbMDqA", "()Lkotlin/ULong;", "getDatasetId", "()Ljava/lang/String;", "component1", "component1-6VbMDqA", "component2", "copy", "copy-S8_Dj7E", "equals", "", "other", "hashCode", "", "toString", "LocationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Metadata {
        private final String datasetId;
        private final ULong roadSegmentId;

        private Metadata(ULong uLong, String datasetId) {
            Intrinsics.checkNotNullParameter(datasetId, "datasetId");
            this.roadSegmentId = uLong;
            this.datasetId = datasetId;
        }

        public /* synthetic */ Metadata(ULong uLong, String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(uLong, str);
        }

        /* JADX INFO: renamed from: copy-S8_Dj7E$default, reason: not valid java name */
        public static /* synthetic */ Metadata m13911copyS8_Dj7E$default(Metadata metadata, ULong uLong, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                uLong = metadata.roadSegmentId;
            }
            if ((i2 & 2) != 0) {
                str = metadata.datasetId;
            }
            return metadata.m13913copyS8_Dj7E(uLong, str);
        }

        /* JADX INFO: renamed from: component1-6VbMDqA, reason: not valid java name and from getter */
        public final ULong getRoadSegmentId() {
            return this.roadSegmentId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDatasetId() {
            return this.datasetId;
        }

        /* JADX INFO: renamed from: copy-S8_Dj7E, reason: not valid java name */
        public final Metadata m13913copyS8_Dj7E(ULong roadSegmentId, String datasetId) {
            Intrinsics.checkNotNullParameter(datasetId, "datasetId");
            return new Metadata(roadSegmentId, datasetId, null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Metadata)) {
                return false;
            }
            Metadata metadata = (Metadata) other;
            return Intrinsics.areEqual(this.roadSegmentId, metadata.roadSegmentId) && Intrinsics.areEqual(this.datasetId, metadata.datasetId);
        }

        public final String getDatasetId() {
            return this.datasetId;
        }

        /* JADX INFO: renamed from: getRoadSegmentId-6VbMDqA, reason: not valid java name */
        public final ULong m13914getRoadSegmentId6VbMDqA() {
            return this.roadSegmentId;
        }

        public int hashCode() {
            ULong uLong = this.roadSegmentId;
            return this.datasetId.hashCode() + ((uLong == null ? 0 : ULong.m21708hashCodeimpl(uLong.data)) * 31);
        }

        public String toString() {
            return "Metadata(roadSegmentId=" + this.roadSegmentId + ", datasetId=" + this.datasetId + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    public InferredLocation(Location location, Metadata metadata) {
        Intrinsics.checkNotNullParameter(location, "location");
        this.location = location;
        this.metadata = metadata;
    }

    public static /* synthetic */ InferredLocation copy$default(InferredLocation inferredLocation, Location location, Metadata metadata, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            location = inferredLocation.location;
        }
        if ((i2 & 2) != 0) {
            metadata = inferredLocation.metadata;
        }
        return inferredLocation.copy(location, metadata);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Location getLocation() {
        return this.location;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Metadata getMetadata() {
        return this.metadata;
    }

    public final InferredLocation copy(Location location, Metadata metadata) {
        Intrinsics.checkNotNullParameter(location, "location");
        return new InferredLocation(location, metadata);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InferredLocation)) {
            return false;
        }
        InferredLocation inferredLocation = (InferredLocation) other;
        return Intrinsics.areEqual(this.location, inferredLocation.location) && Intrinsics.areEqual(this.metadata, inferredLocation.metadata);
    }

    public final Location getLocation() {
        return this.location;
    }

    public final Metadata getMetadata() {
        return this.metadata;
    }

    public int hashCode() {
        int iHashCode = this.location.hashCode() * 31;
        Metadata metadata = this.metadata;
        return iHashCode + (metadata == null ? 0 : metadata.hashCode());
    }

    public String toString() {
        return "InferredLocation(location=" + this.location + ", metadata=" + this.metadata + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
