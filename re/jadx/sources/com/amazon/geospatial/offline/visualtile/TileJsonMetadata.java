package com.amazon.geospatial.offline.visualtile;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StylesheetResourceManager.kt */
/* JADX INFO: loaded from: classes24.dex */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/geospatial/offline/visualtile/TileJsonMetadata;", "", "vector", "Lcom/amazon/geospatial/offline/visualtile/Vector;", "<init>", "(Lcom/amazon/geospatial/offline/visualtile/Vector;)V", "getVector", "()Lcom/amazon/geospatial/offline/visualtile/Vector;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TileJsonMetadata {

    @SerializedName("AmznVector")
    private final Vector vector;

    public TileJsonMetadata(Vector vector) {
        Intrinsics.checkNotNullParameter(vector, "vector");
        this.vector = vector;
    }

    public static /* synthetic */ TileJsonMetadata copy$default(TileJsonMetadata tileJsonMetadata, Vector vector, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            vector = tileJsonMetadata.vector;
        }
        return tileJsonMetadata.copy(vector);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Vector getVector() {
        return this.vector;
    }

    public final TileJsonMetadata copy(Vector vector) {
        Intrinsics.checkNotNullParameter(vector, "vector");
        return new TileJsonMetadata(vector);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof TileJsonMetadata) && Intrinsics.areEqual(this.vector, ((TileJsonMetadata) other).vector);
    }

    public final Vector getVector() {
        return this.vector;
    }

    public int hashCode() {
        return this.vector.hashCode();
    }

    public String toString() {
        return "TileJsonMetadata(vector=" + this.vector + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
