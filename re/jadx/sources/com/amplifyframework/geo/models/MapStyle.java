package com.amplifyframework.geo.models;

import a.G$$ExternalSyntheticOutline0;
import androidx.annotation.NonNull;
import androidx.core.util.ObjectsCompat;
import java.util.Objects;

/* JADX INFO: loaded from: classes18.dex */
public final class MapStyle {
    private final String mapName;
    private final String style;

    public MapStyle(@NonNull String str, @NonNull String str2) {
        Objects.requireNonNull(str);
        this.mapName = str;
        Objects.requireNonNull(str2);
        this.style = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && MapStyle.class == obj.getClass()) {
            MapStyle mapStyle = (MapStyle) obj;
            if (ObjectsCompat.equals(this.mapName, mapStyle.mapName) && ObjectsCompat.equals(this.style, mapStyle.style)) {
                return true;
            }
        }
        return false;
    }

    @NonNull
    public String getMapName() {
        return this.mapName;
    }

    @NonNull
    public String getStyle() {
        return this.style;
    }

    public int hashCode() {
        return ObjectsCompat.hash(this.mapName, this.style);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("MapStyle{mapName='");
        sb.append(this.mapName);
        sb.append("', style='");
        return G$$ExternalSyntheticOutline0.m(sb, this.style, "'}");
    }
}
