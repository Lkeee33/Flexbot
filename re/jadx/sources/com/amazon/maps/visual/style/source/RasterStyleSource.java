package com.amazon.maps.visual.style.source;

import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.net.URI;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RasterStyleSource.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J)\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001e"}, d2 = {"Lcom/amazon/maps/visual/style/source/RasterStyleSource;", "Lcom/amazon/maps/visual/style/source/StyleSource;", "sourceId", "", "uri", "Ljava/net/URI;", "tileSize", "", "<init>", "(Ljava/lang/String;Ljava/net/URI;I)V", "getSourceId", "()Ljava/lang/String;", "getUri", "()Ljava/net/URI;", "getTileSize", "()I", "type", "Lcom/amazon/maps/visual/style/source/StyleSource$Type;", "getType", "()Lcom/amazon/maps/visual/style/source/StyleSource$Type;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RasterStyleSource implements StyleSource {
    private final String sourceId;
    private final int tileSize;
    private final StyleSource.Type type;
    private final URI uri;

    public RasterStyleSource(String sourceId, URI uri, int i2) {
        Intrinsics.checkNotNullParameter(sourceId, "sourceId");
        this.sourceId = sourceId;
        this.uri = uri;
        this.tileSize = i2;
        this.type = StyleSource.Type.RASTER;
    }

    public /* synthetic */ RasterStyleSource(String str, URI uri, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i3 & 2) != 0 ? null : uri, (i3 & 4) != 0 ? 512 : i2);
    }

    public static /* synthetic */ RasterStyleSource copy$default(RasterStyleSource rasterStyleSource, String str, URI uri, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = rasterStyleSource.sourceId;
        }
        if ((i3 & 2) != 0) {
            uri = rasterStyleSource.uri;
        }
        if ((i3 & 4) != 0) {
            i2 = rasterStyleSource.tileSize;
        }
        return rasterStyleSource.copy(str, uri, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSourceId() {
        return this.sourceId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final URI getUri() {
        return this.uri;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getTileSize() {
        return this.tileSize;
    }

    public final RasterStyleSource copy(String sourceId, URI uri, int tileSize) {
        Intrinsics.checkNotNullParameter(sourceId, "sourceId");
        return new RasterStyleSource(sourceId, uri, tileSize);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RasterStyleSource)) {
            return false;
        }
        RasterStyleSource rasterStyleSource = (RasterStyleSource) other;
        return Intrinsics.areEqual(this.sourceId, rasterStyleSource.sourceId) && Intrinsics.areEqual(this.uri, rasterStyleSource.uri) && this.tileSize == rasterStyleSource.tileSize;
    }

    @Override // com.amazon.maps.visual.style.source.StyleSource
    public String getSourceId() {
        return this.sourceId;
    }

    public final int getTileSize() {
        return this.tileSize;
    }

    @Override // com.amazon.maps.visual.style.source.StyleSource
    public StyleSource.Type getType() {
        return this.type;
    }

    public final URI getUri() {
        return this.uri;
    }

    public int hashCode() {
        int iHashCode = this.sourceId.hashCode() * 31;
        URI uri = this.uri;
        return Integer.hashCode(this.tileSize) + ((iHashCode + (uri == null ? 0 : uri.hashCode())) * 31);
    }

    public String toString() {
        String str = this.sourceId;
        URI uri = this.uri;
        int i2 = this.tileSize;
        StringBuilder sb = new StringBuilder("RasterStyleSource(sourceId=");
        sb.append(str);
        sb.append(", uri=");
        sb.append(uri);
        sb.append(", tileSize=");
        return ExifInterface$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, i2, sb);
    }
}
