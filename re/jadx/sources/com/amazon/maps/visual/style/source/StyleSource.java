package com.amazon.maps.visual.style.source;

import com.amazon.rabbit.android.guidance.MediaType;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: StyleSource.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0001\nR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t\u0082\u0001\u0005\u000b\f\r\u000e\u000f¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/amazon/maps/visual/style/source/StyleSource;", "", "sourceId", "", "getSourceId", "()Ljava/lang/String;", "type", "Lcom/amazon/maps/visual/style/source/StyleSource$Type;", "getType", "()Lcom/amazon/maps/visual/style/source/StyleSource$Type;", "Type", "Lcom/amazon/maps/visual/style/source/GeoJsonStyleSource;", "Lcom/amazon/maps/visual/style/source/ImageStyleSource;", "Lcom/amazon/maps/visual/style/source/RasterDemStyleSource;", "Lcom/amazon/maps/visual/style/source/RasterStyleSource;", "Lcom/amazon/maps/visual/style/source/VectorStyleSource;", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface StyleSource {

    /* JADX INFO: compiled from: StyleSource.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/maps/visual/style/source/StyleSource$Type;", "", "<init>", "(Ljava/lang/String;I)V", "GEOJSON", MediaType.IMAGE, "RASTER", "RASTER_DEM", "VECTOR", "UNKNOWN", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Type {
        GEOJSON,
        IMAGE,
        RASTER,
        RASTER_DEM,
        VECTOR,
        UNKNOWN;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }
    }

    String getSourceId();

    Type getType();
}
