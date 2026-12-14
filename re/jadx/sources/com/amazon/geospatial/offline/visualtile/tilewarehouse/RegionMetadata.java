package com.amazon.geospatial.offline.visualtile.tilewarehouse;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VisualTileWarehouseImpl.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0006\n\u0002\b\r\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0016\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/amazon/geospatial/offline/visualtile/tilewarehouse/RegionMetadata;", "", "styleUrl", "", "minZoom", "", "maxZoom", "pixelRatio", "includeIdeographs", "", "bounds", "", "", "<init>", "(Ljava/lang/String;FFFZLjava/util/List;)V", "getStyleUrl", "()Ljava/lang/String;", "getMinZoom", "()F", "getMaxZoom", "getPixelRatio", "getIncludeIdeographs", "()Z", "getBounds", "()Ljava/util/List;", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RegionMetadata {

    @SerializedName("bounds")
    private final List<Double> bounds;

    @SerializedName("include_ideographs")
    private final boolean includeIdeographs;

    @SerializedName("max_zoom")
    private final float maxZoom;

    @SerializedName("min_zoom")
    private final float minZoom;

    @SerializedName("pixel_ratio")
    private final float pixelRatio;

    @SerializedName("style_url")
    private final String styleUrl;

    public RegionMetadata(String styleUrl, float f2, float f3, float f4, boolean z2, List<Double> bounds) {
        Intrinsics.checkNotNullParameter(styleUrl, "styleUrl");
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        this.styleUrl = styleUrl;
        this.minZoom = f2;
        this.maxZoom = f3;
        this.pixelRatio = f4;
        this.includeIdeographs = z2;
        this.bounds = bounds;
    }

    public final List<Double> getBounds() {
        return this.bounds;
    }

    public final boolean getIncludeIdeographs() {
        return this.includeIdeographs;
    }

    public final float getMaxZoom() {
        return this.maxZoom;
    }

    public final float getMinZoom() {
        return this.minZoom;
    }

    public final float getPixelRatio() {
        return this.pixelRatio;
    }

    public final String getStyleUrl() {
        return this.styleUrl;
    }
}
