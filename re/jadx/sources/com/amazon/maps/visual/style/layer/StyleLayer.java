package com.amazon.maps.visual.style.layer;

import com.amazon.maps.visual.style.expression.StyleExpressionParameter;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: StyleLayer.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0001\u0017R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0012\u0010\b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u0004\u0018\u00010\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u0004\u0018\u00010\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000fR\u001a\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016\u0082\u0001\u0007\u0018\u0019\u001a\u001b\u001c\u001d\u001e¨\u0006\u001fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/maps/visual/style/layer/StyleLayer;", "", "layerId", "", "getLayerId", "()Ljava/lang/String;", "sourceId", "getSourceId", "type", "Lcom/amazon/maps/visual/style/layer/StyleLayer$Type;", "getType", "()Lcom/amazon/maps/visual/style/layer/StyleLayer$Type;", "minZoom", "", "getMinZoom", "()Ljava/lang/Float;", "maxZoom", "getMaxZoom", "visibility", "Lcom/amazon/maps/visual/style/expression/StyleExpressionParameter;", "Lcom/amazon/maps/visual/style/layer/StyleLayerParameter$Visibility;", "getVisibility", "()Lcom/amazon/maps/visual/style/expression/StyleExpressionParameter;", "Type", "Lcom/amazon/maps/visual/style/layer/BackgroundStyleLayer;", "Lcom/amazon/maps/visual/style/layer/CircleStyleLayer;", "Lcom/amazon/maps/visual/style/layer/FillStyleLayer;", "Lcom/amazon/maps/visual/style/layer/HeatmapStyleLayer;", "Lcom/amazon/maps/visual/style/layer/LineStyleLayer;", "Lcom/amazon/maps/visual/style/layer/RasterStyleLayer;", "Lcom/amazon/maps/visual/style/layer/SymbolStyleLayer;", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface StyleLayer {

    /* JADX INFO: compiled from: StyleLayer.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/maps/visual/style/layer/StyleLayer$Type;", "", "<init>", "(Ljava/lang/String;I)V", "SYMBOL", "FILL", "LINE", "CIRCLE", "RASTER", "BACKGROUND", "HEATMAP", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Type {
        SYMBOL,
        FILL,
        LINE,
        CIRCLE,
        RASTER,
        BACKGROUND,
        HEATMAP;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }
    }

    String getLayerId();

    Float getMaxZoom();

    Float getMinZoom();

    String getSourceId();

    Type getType();

    StyleExpressionParameter<StyleLayerParameter.Visibility> getVisibility();
}
