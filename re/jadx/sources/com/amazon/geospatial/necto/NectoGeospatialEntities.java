package com.amazon.geospatial.necto;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NectoResponseData.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\n\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/amazon/geospatial/necto/NectoGeospatialEntities;", "", "geospatialEntities", "", "Lcom/amazon/geospatial/necto/NectoGeospatialEntity;", "<init>", "(Ljava/util/List;)V", "getGeospatialEntities", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class NectoGeospatialEntities {
    private final List<NectoGeospatialEntity> geospatialEntities;

    public NectoGeospatialEntities(List<NectoGeospatialEntity> list) {
        this.geospatialEntities = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NectoGeospatialEntities copy$default(NectoGeospatialEntities nectoGeospatialEntities, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = nectoGeospatialEntities.geospatialEntities;
        }
        return nectoGeospatialEntities.copy(list);
    }

    public final List<NectoGeospatialEntity> component1() {
        return this.geospatialEntities;
    }

    public final NectoGeospatialEntities copy(List<NectoGeospatialEntity> geospatialEntities) {
        return new NectoGeospatialEntities(geospatialEntities);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof NectoGeospatialEntities) && Intrinsics.areEqual(this.geospatialEntities, ((NectoGeospatialEntities) other).geospatialEntities);
    }

    public final List<NectoGeospatialEntity> getGeospatialEntities() {
        return this.geospatialEntities;
    }

    public int hashCode() {
        List<NectoGeospatialEntity> list = this.geospatialEntities;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        return j$a$$ExternalSyntheticOutline1.m("NectoGeospatialEntities(geospatialEntities=", CrashDetailKeys.CLOSED_PARENTHESIS, this.geospatialEntities);
    }
}
