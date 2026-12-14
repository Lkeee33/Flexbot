package org.maplibre.android.tile;

/* JADX INFO: loaded from: classes21.dex */
public enum TileOperation {
    RequestedFromCache,
    RequestedFromNetwork,
    LoadFromNetwork,
    LoadFromCache,
    StartParse,
    EndParse,
    Error,
    Cancelled,
    NullOp
}
