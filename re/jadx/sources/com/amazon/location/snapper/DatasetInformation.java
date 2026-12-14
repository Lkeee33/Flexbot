package com.amazon.location.snapper;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DatasetInformation.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\u0005\u0010\tJ\r\u0010\r\u001a\u00020\bH\u0000¢\u0006\u0002\b\u000eJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/amazon/location/snapper/DatasetInformation;", "", "datasetId", "", "datasetVersion", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "dataset", "Lcom/amazon/geo/client/navigation/DatasetInformation;", "(Lcom/amazon/geo/client/navigation/DatasetInformation;)V", "getDatasetId", "()Ljava/lang/String;", "getDatasetVersion", "toECDatasetInformation", "toECDatasetInformation$LocationAndroidSDK_release", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "LocationAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DatasetInformation {
    private final String datasetId;
    private final String datasetVersion;

    /* JADX WARN: Illegal instructions before constructor call */
    public DatasetInformation(com.amazon.geo.client.navigation.DatasetInformation dataset) {
        Intrinsics.checkNotNullParameter(dataset, "dataset");
        String datasetId = dataset.getDatasetId();
        Intrinsics.checkNotNullExpressionValue(datasetId, "getDatasetId(...)");
        String datasetVersion = dataset.getDatasetVersion();
        Intrinsics.checkNotNullExpressionValue(datasetVersion, "getDatasetVersion(...)");
        this(datasetId, datasetVersion);
    }

    public DatasetInformation(String datasetId, String datasetVersion) {
        Intrinsics.checkNotNullParameter(datasetId, "datasetId");
        Intrinsics.checkNotNullParameter(datasetVersion, "datasetVersion");
        this.datasetId = datasetId;
        this.datasetVersion = datasetVersion;
    }

    public static /* synthetic */ DatasetInformation copy$default(DatasetInformation datasetInformation, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = datasetInformation.datasetId;
        }
        if ((i2 & 2) != 0) {
            str2 = datasetInformation.datasetVersion;
        }
        return datasetInformation.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDatasetId() {
        return this.datasetId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDatasetVersion() {
        return this.datasetVersion;
    }

    public final DatasetInformation copy(String datasetId, String datasetVersion) {
        Intrinsics.checkNotNullParameter(datasetId, "datasetId");
        Intrinsics.checkNotNullParameter(datasetVersion, "datasetVersion");
        return new DatasetInformation(datasetId, datasetVersion);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DatasetInformation)) {
            return false;
        }
        DatasetInformation datasetInformation = (DatasetInformation) other;
        return Intrinsics.areEqual(this.datasetId, datasetInformation.datasetId) && Intrinsics.areEqual(this.datasetVersion, datasetInformation.datasetVersion);
    }

    public final String getDatasetId() {
        return this.datasetId;
    }

    public final String getDatasetVersion() {
        return this.datasetVersion;
    }

    public int hashCode() {
        return this.datasetVersion.hashCode() + (this.datasetId.hashCode() * 31);
    }

    public final com.amazon.geo.client.navigation.DatasetInformation toECDatasetInformation$LocationAndroidSDK_release() {
        return new com.amazon.geo.client.navigation.DatasetInformation(this.datasetId, this.datasetVersion);
    }

    public String toString() {
        return Q$$ExternalSyntheticOutline0.m("DatasetInformation(datasetId=", this.datasetId, ", datasetVersion=", this.datasetVersion, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
