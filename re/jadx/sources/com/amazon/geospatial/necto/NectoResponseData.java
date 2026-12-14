package com.amazon.geospatial.necto;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NectoResponseData.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/geospatial/necto/NectoResponseData;", "", "data", "Lcom/amazon/geospatial/necto/NectoGeospatialEntitiesList;", "<init>", "(Lcom/amazon/geospatial/necto/NectoGeospatialEntitiesList;)V", "getData", "()Lcom/amazon/geospatial/necto/NectoGeospatialEntitiesList;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class NectoResponseData {
    private final NectoGeospatialEntitiesList data;

    public NectoResponseData(NectoGeospatialEntitiesList nectoGeospatialEntitiesList) {
        this.data = nectoGeospatialEntitiesList;
    }

    public static /* synthetic */ NectoResponseData copy$default(NectoResponseData nectoResponseData, NectoGeospatialEntitiesList nectoGeospatialEntitiesList, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            nectoGeospatialEntitiesList = nectoResponseData.data;
        }
        return nectoResponseData.copy(nectoGeospatialEntitiesList);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final NectoGeospatialEntitiesList getData() {
        return this.data;
    }

    public final NectoResponseData copy(NectoGeospatialEntitiesList data) {
        return new NectoResponseData(data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof NectoResponseData) && Intrinsics.areEqual(this.data, ((NectoResponseData) other).data);
    }

    public final NectoGeospatialEntitiesList getData() {
        return this.data;
    }

    public int hashCode() {
        NectoGeospatialEntitiesList nectoGeospatialEntitiesList = this.data;
        if (nectoGeospatialEntitiesList == null) {
            return 0;
        }
        return nectoGeospatialEntitiesList.hashCode();
    }

    public String toString() {
        return "NectoResponseData(data=" + this.data + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
