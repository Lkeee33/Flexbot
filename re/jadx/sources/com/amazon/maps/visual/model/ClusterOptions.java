package com.amazon.maps.visual.model;

import kotlin.Metadata;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ClusterOptions.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0003J\u001a\u0010\u000b\u001a\u00020\u00002\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00030\tJ\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\nJ\u000e\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\nR\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR6\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00030\t2\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00030\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001e\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\n@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\n@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/amazon/maps/visual/model/ClusterOptions;", "", "symbolOptions", "Lcom/amazon/maps/visual/model/SymbolOptions;", "<init>", "(Lcom/amazon/maps/visual/model/SymbolOptions;)V", "value", "getSymbolOptions", "()Lcom/amazon/maps/visual/model/SymbolOptions;", "", "", "symbolForThreshold", "getSymbolForThreshold", "()Ljava/util/Map;", "clusterRadius", "getClusterRadius", "()I", "maxZoomLevel", "getMaxZoomLevel", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ClusterOptions {
    private int clusterRadius;
    private int maxZoomLevel;
    private java.util.Map<Integer, SymbolOptions> symbolForThreshold;
    private SymbolOptions symbolOptions;

    public ClusterOptions(SymbolOptions symbolOptions) {
        Intrinsics.checkNotNullParameter(symbolOptions, "symbolOptions");
        this.symbolForThreshold = MapsKt__MapsKt.emptyMap();
        this.clusterRadius = 50;
        this.maxZoomLevel = 13;
        this.symbolOptions = symbolOptions;
    }

    public final ClusterOptions clusterRadius(int clusterRadius) {
        this.clusterRadius = clusterRadius;
        return this;
    }

    public final int getClusterRadius() {
        return this.clusterRadius;
    }

    public final int getMaxZoomLevel() {
        return this.maxZoomLevel;
    }

    public final java.util.Map<Integer, SymbolOptions> getSymbolForThreshold() {
        return this.symbolForThreshold;
    }

    public final SymbolOptions getSymbolOptions() {
        return this.symbolOptions;
    }

    public final ClusterOptions maxZoomLevel(int maxZoomLevel) {
        this.maxZoomLevel = maxZoomLevel;
        return this;
    }

    public final ClusterOptions symbolForThreshold(java.util.Map<Integer, SymbolOptions> symbolForThreshold) {
        Intrinsics.checkNotNullParameter(symbolForThreshold, "symbolForThreshold");
        this.symbolForThreshold = symbolForThreshold;
        return this;
    }

    public final ClusterOptions symbolOptions(SymbolOptions symbolOptions) {
        Intrinsics.checkNotNullParameter(symbolOptions, "symbolOptions");
        this.symbolOptions = symbolOptions;
        return this;
    }
}
