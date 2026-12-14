package org.maplibre.android.style.sources;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TileSet.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class TileSet {
    public Float maxZoom;
    public Float minZoom;
    public final String[] tiles;

    public TileSet(String tilejson, String... tiles) {
        Intrinsics.checkNotNullParameter(tilejson, "tilejson");
        Intrinsics.checkNotNullParameter(tiles, "tiles");
        this.tiles = (String[]) Arrays.copyOf(tiles, tiles.length);
    }
}
