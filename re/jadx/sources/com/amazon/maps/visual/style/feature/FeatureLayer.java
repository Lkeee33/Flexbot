package com.amazon.maps.visual.style.feature;

import a.B$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline0;
import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.DrawableRes;
import androidx.camera.video.internal.config.AudioConfigUtil$$ExternalSyntheticOutline1;
import androidx.collection.LruCache;
import com.amazon.ion.IonBufferConfiguration$Builder$$ExternalSyntheticLambda4;
import com.amazon.maps.visual.style.layer.StyleLayer;
import com.amazon.maps.visual.style.source.StyleSource;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeatureLayer.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0002/0Bu\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012Be\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0013J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\n0\u0007HÆ\u0003J\u0011\u0010$\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007HÆ\u0003J\u0011\u0010%\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0007HÆ\u0003J\u0011\u0010&\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0007HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u007f\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00072\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00072\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00072\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÆ\u0001J\u0014\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010,\u001a\u00020-HÖ\u0081\u0004J\n\u0010.\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0019\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0019\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u00061"}, d2 = {"Lcom/amazon/maps/visual/style/feature/FeatureLayer;", "", "id", "", "configuration", "Lcom/amazon/maps/visual/style/feature/FeatureLayerConfiguration;", "sources", "", "Lcom/amazon/maps/visual/style/source/StyleSource;", "layers", "Lcom/amazon/maps/visual/style/layer/StyleLayer;", "darkLayers", "images", "Lcom/amazon/maps/visual/style/feature/FeatureLayer$StyleImage;", "darkImages", "layerImageGenerator", "Lcom/amazon/maps/visual/style/feature/FeatureLayer$FeatureImageGenerator;", "<init>", "(Ljava/lang/String;Lcom/amazon/maps/visual/style/feature/FeatureLayerConfiguration;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/amazon/maps/visual/style/feature/FeatureLayer$FeatureImageGenerator;)V", "(Ljava/lang/String;Lcom/amazon/maps/visual/style/feature/FeatureLayerConfiguration;Lcom/amazon/maps/visual/style/source/StyleSource;Lcom/amazon/maps/visual/style/layer/StyleLayer;Lcom/amazon/maps/visual/style/layer/StyleLayer;Ljava/util/List;Ljava/util/List;Lcom/amazon/maps/visual/style/feature/FeatureLayer$FeatureImageGenerator;)V", "getId", "()Ljava/lang/String;", "getConfiguration", "()Lcom/amazon/maps/visual/style/feature/FeatureLayerConfiguration;", "getSources", "()Ljava/util/List;", "getLayers", "getDarkLayers", "getImages", "getDarkImages", "getLayerImageGenerator", "()Lcom/amazon/maps/visual/style/feature/FeatureLayer$FeatureImageGenerator;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "FeatureImageGenerator", "StyleImage", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class FeatureLayer {
    private final FeatureLayerConfiguration configuration;
    private final List<StyleImage> darkImages;
    private final List<StyleLayer> darkLayers;
    private final String id;
    private final List<StyleImage> images;
    private final FeatureImageGenerator layerImageGenerator;
    private final List<StyleLayer> layers;
    private final List<StyleSource> sources;

    /* JADX INFO: compiled from: FeatureLayer.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J8\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u000bH&J\b\u0010\f\u001a\u00020\rH&¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/amazon/maps/visual/style/feature/FeatureLayer$FeatureImageGenerator;", "", "generateImages", "", "", "Landroid/graphics/Bitmap;", "context", "Landroid/content/Context;", "isDark", "", "imageCache", "Landroidx/collection/LruCache;", "removeImages", "", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface FeatureImageGenerator {
        Map<String, Bitmap> generateImages(Context context, boolean isDark, LruCache<String, Bitmap> imageCache);

        void removeImages();
    }

    /* JADX INFO: compiled from: FeatureLayer.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u0017\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007HÆ\u0003J5\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001f\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/amazon/maps/visual/style/feature/FeatureLayer$StyleImage;", "", "imageId", "", "resourceId", "", "sizeXY", "Lkotlin/Pair;", "<init>", "(Ljava/lang/String;ILkotlin/Pair;)V", "getImageId", "()Ljava/lang/String;", "getResourceId", "()I", "getSizeXY", "()Lkotlin/Pair;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class StyleImage {
        private final String imageId;
        private final int resourceId;
        private final Pair<Integer, Integer> sizeXY;

        public StyleImage(String imageId, @DrawableRes int i2, Pair<Integer, Integer> pair) {
            Intrinsics.checkNotNullParameter(imageId, "imageId");
            this.imageId = imageId;
            this.resourceId = i2;
            this.sizeXY = pair;
        }

        public /* synthetic */ StyleImage(String str, int i2, Pair pair, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i2, (i3 & 4) != 0 ? null : pair);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ StyleImage copy$default(StyleImage styleImage, String str, int i2, Pair pair, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = styleImage.imageId;
            }
            if ((i3 & 2) != 0) {
                i2 = styleImage.resourceId;
            }
            if ((i3 & 4) != 0) {
                pair = styleImage.sizeXY;
            }
            return styleImage.copy(str, i2, pair);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getImageId() {
            return this.imageId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getResourceId() {
            return this.resourceId;
        }

        public final Pair<Integer, Integer> component3() {
            return this.sizeXY;
        }

        public final StyleImage copy(String imageId, @DrawableRes int resourceId, Pair<Integer, Integer> sizeXY) {
            Intrinsics.checkNotNullParameter(imageId, "imageId");
            return new StyleImage(imageId, resourceId, sizeXY);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StyleImage)) {
                return false;
            }
            StyleImage styleImage = (StyleImage) other;
            return Intrinsics.areEqual(this.imageId, styleImage.imageId) && this.resourceId == styleImage.resourceId && Intrinsics.areEqual(this.sizeXY, styleImage.sizeXY);
        }

        public final String getImageId() {
            return this.imageId;
        }

        public final int getResourceId() {
            return this.resourceId;
        }

        public final Pair<Integer, Integer> getSizeXY() {
            return this.sizeXY;
        }

        public int hashCode() {
            int iM = F$$ExternalSyntheticOutline0.m(this.resourceId, this.imageId.hashCode() * 31, 31);
            Pair<Integer, Integer> pair = this.sizeXY;
            return iM + (pair == null ? 0 : pair.hashCode());
        }

        public String toString() {
            String str = this.imageId;
            int i2 = this.resourceId;
            Pair<Integer, Integer> pair = this.sizeXY;
            StringBuilder sbM = AudioConfigUtil$$ExternalSyntheticOutline1.m(i2, "StyleImage(imageId=", str, ", resourceId=", ", sizeXY=");
            sbM.append(pair);
            sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
            return sbM.toString();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FeatureLayer(String id, FeatureLayerConfiguration configuration, StyleSource sources, StyleLayer layers, StyleLayer styleLayer, List<StyleImage> list, List<StyleImage> list2, FeatureImageGenerator featureImageGenerator) {
        this(id, configuration, (List<? extends StyleSource>) CollectionsKt__CollectionsJVMKt.listOf(sources), (List<? extends StyleLayer>) CollectionsKt__CollectionsJVMKt.listOf(layers), (List<? extends StyleLayer>) (styleLayer != null ? CollectionsKt__CollectionsJVMKt.listOf(styleLayer) : null), list, list2, featureImageGenerator);
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(sources, "sources");
        Intrinsics.checkNotNullParameter(layers, "layers");
    }

    public /* synthetic */ FeatureLayer(String str, FeatureLayerConfiguration featureLayerConfiguration, StyleSource styleSource, StyleLayer styleLayer, StyleLayer styleLayer2, List list, List list2, FeatureImageGenerator featureImageGenerator, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, featureLayerConfiguration, styleSource, styleLayer, (i2 & 16) != 0 ? null : styleLayer2, (List<StyleImage>) ((i2 & 32) != 0 ? null : list), (List<StyleImage>) ((i2 & 64) != 0 ? null : list2), (i2 & 128) != 0 ? null : featureImageGenerator);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FeatureLayer(String id, FeatureLayerConfiguration configuration, List<? extends StyleSource> sources, List<? extends StyleLayer> layers, List<? extends StyleLayer> list, List<StyleImage> list2, List<StyleImage> list3, FeatureImageGenerator featureImageGenerator) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(sources, "sources");
        Intrinsics.checkNotNullParameter(layers, "layers");
        this.id = id;
        this.configuration = configuration;
        this.sources = sources;
        this.layers = layers;
        this.darkLayers = list;
        this.images = list2;
        this.darkImages = list3;
        this.layerImageGenerator = featureImageGenerator;
    }

    public /* synthetic */ FeatureLayer(String str, FeatureLayerConfiguration featureLayerConfiguration, List list, List list2, List list3, List list4, List list5, FeatureImageGenerator featureImageGenerator, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, featureLayerConfiguration, (List<? extends StyleSource>) list, (List<? extends StyleLayer>) list2, (List<? extends StyleLayer>) ((i2 & 16) != 0 ? null : list3), (List<StyleImage>) ((i2 & 32) != 0 ? null : list4), (List<StyleImage>) ((i2 & 64) != 0 ? null : list5), (i2 & 128) != 0 ? null : featureImageGenerator);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FeatureLayer copy$default(FeatureLayer featureLayer, String str, FeatureLayerConfiguration featureLayerConfiguration, List list, List list2, List list3, List list4, List list5, FeatureImageGenerator featureImageGenerator, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = featureLayer.id;
        }
        if ((i2 & 2) != 0) {
            featureLayerConfiguration = featureLayer.configuration;
        }
        if ((i2 & 4) != 0) {
            list = featureLayer.sources;
        }
        if ((i2 & 8) != 0) {
            list2 = featureLayer.layers;
        }
        if ((i2 & 16) != 0) {
            list3 = featureLayer.darkLayers;
        }
        if ((i2 & 32) != 0) {
            list4 = featureLayer.images;
        }
        if ((i2 & 64) != 0) {
            list5 = featureLayer.darkImages;
        }
        if ((i2 & 128) != 0) {
            featureImageGenerator = featureLayer.layerImageGenerator;
        }
        List list6 = list5;
        FeatureImageGenerator featureImageGenerator2 = featureImageGenerator;
        List list7 = list3;
        List list8 = list4;
        return featureLayer.copy(str, featureLayerConfiguration, list, list2, list7, list8, list6, featureImageGenerator2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final FeatureLayerConfiguration getConfiguration() {
        return this.configuration;
    }

    public final List<StyleSource> component3() {
        return this.sources;
    }

    public final List<StyleLayer> component4() {
        return this.layers;
    }

    public final List<StyleLayer> component5() {
        return this.darkLayers;
    }

    public final List<StyleImage> component6() {
        return this.images;
    }

    public final List<StyleImage> component7() {
        return this.darkImages;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final FeatureImageGenerator getLayerImageGenerator() {
        return this.layerImageGenerator;
    }

    public final FeatureLayer copy(String id, FeatureLayerConfiguration configuration, List<? extends StyleSource> sources, List<? extends StyleLayer> layers, List<? extends StyleLayer> darkLayers, List<StyleImage> images, List<StyleImage> darkImages, FeatureImageGenerator layerImageGenerator) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(sources, "sources");
        Intrinsics.checkNotNullParameter(layers, "layers");
        return new FeatureLayer(id, configuration, sources, layers, darkLayers, images, darkImages, layerImageGenerator);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeatureLayer)) {
            return false;
        }
        FeatureLayer featureLayer = (FeatureLayer) other;
        return Intrinsics.areEqual(this.id, featureLayer.id) && Intrinsics.areEqual(this.configuration, featureLayer.configuration) && Intrinsics.areEqual(this.sources, featureLayer.sources) && Intrinsics.areEqual(this.layers, featureLayer.layers) && Intrinsics.areEqual(this.darkLayers, featureLayer.darkLayers) && Intrinsics.areEqual(this.images, featureLayer.images) && Intrinsics.areEqual(this.darkImages, featureLayer.darkImages) && Intrinsics.areEqual(this.layerImageGenerator, featureLayer.layerImageGenerator);
    }

    public final FeatureLayerConfiguration getConfiguration() {
        return this.configuration;
    }

    public final List<StyleImage> getDarkImages() {
        return this.darkImages;
    }

    public final List<StyleLayer> getDarkLayers() {
        return this.darkLayers;
    }

    public final String getId() {
        return this.id;
    }

    public final List<StyleImage> getImages() {
        return this.images;
    }

    public final FeatureImageGenerator getLayerImageGenerator() {
        return this.layerImageGenerator;
    }

    public final List<StyleLayer> getLayers() {
        return this.layers;
    }

    public final List<StyleSource> getSources() {
        return this.sources;
    }

    public int hashCode() {
        int iM = B$$ExternalSyntheticOutline0.m(B$$ExternalSyntheticOutline0.m((this.configuration.hashCode() + (this.id.hashCode() * 31)) * 31, 31, this.sources), 31, this.layers);
        List<StyleLayer> list = this.darkLayers;
        int iHashCode = (iM + (list == null ? 0 : list.hashCode())) * 31;
        List<StyleImage> list2 = this.images;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<StyleImage> list3 = this.darkImages;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        FeatureImageGenerator featureImageGenerator = this.layerImageGenerator;
        return iHashCode3 + (featureImageGenerator != null ? featureImageGenerator.hashCode() : 0);
    }

    public String toString() {
        String str = this.id;
        FeatureLayerConfiguration featureLayerConfiguration = this.configuration;
        List<StyleSource> list = this.sources;
        List<StyleLayer> list2 = this.layers;
        List<StyleLayer> list3 = this.darkLayers;
        List<StyleImage> list4 = this.images;
        List<StyleImage> list5 = this.darkImages;
        FeatureImageGenerator featureImageGenerator = this.layerImageGenerator;
        StringBuilder sb = new StringBuilder("FeatureLayer(id=");
        sb.append(str);
        sb.append(", configuration=");
        sb.append(featureLayerConfiguration);
        sb.append(", sources=");
        IonBufferConfiguration$Builder$$ExternalSyntheticLambda4.m(sb, list, ", layers=", list2, ", darkLayers=");
        IonBufferConfiguration$Builder$$ExternalSyntheticLambda4.m(sb, list3, ", images=", list4, ", darkImages=");
        sb.append(list5);
        sb.append(", layerImageGenerator=");
        sb.append(featureImageGenerator);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
