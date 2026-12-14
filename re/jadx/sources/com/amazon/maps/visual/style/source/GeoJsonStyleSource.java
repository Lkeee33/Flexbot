package com.amazon.maps.visual.style.source;

import a.c$$ExternalSyntheticOutline0;
import com.amazon.maps.visual.geojson.GeoJsonFeature;
import com.amazon.maps.visual.geojson.GeoJsonFeatureCollection;
import com.amazon.maps.visual.geojson.GeoJsonGeometry;
import com.amazon.maps.visual.style.expression.StyleExpression;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.android.datatransport.runtime.TransportImpl$$ExternalSyntheticLambda0;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.net.URI;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GeoJsonStyleSource.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0001LBÃ\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\"\b\u0002\u0010\t\u001a\u001c\u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000b\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00108\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u00109\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010!J\u0010\u0010:\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u001eJ#\u0010;\u001a\u001c\u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000b\u0018\u00010\nHÆ\u0003J\u0010\u0010<\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u000b\u0010=\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u0010\u0010>\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010!J\u0010\u0010?\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010!J\u0010\u0010@\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u0010A\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u001eJ\t\u0010B\u001a\u00020\u0003HÆ\u0003J\u0010\u0010C\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0002\u0010/J\u000b\u0010D\u001a\u0004\u0018\u00010\u0018HÆ\u0003JÌ\u0001\u0010E\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\"\b\u0002\u0010\t\u001a\u001c\u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000b\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÆ\u0001¢\u0006\u0002\u0010FJ\u0014\u0010G\u001a\u00020\u00072\b\u0010H\u001a\u0004\u0018\u00010IHÖ\u0083\u0004J\n\u0010J\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010K\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001eR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b \u0010!R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b#\u0010\u001eR+\u0010\t\u001a\u001c\u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000b\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0015\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b&\u0010\u001eR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b)\u0010!R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b*\u0010!R\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b+\u0010\u001eR\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b,\u0010\u001eR\u0014\u0010\u0014\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001cR\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\n\n\u0002\u00100\u001a\u0004\b.\u0010/R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0014\u00103\u001a\u000204X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b5\u00106¨\u0006M"}, d2 = {"Lcom/amazon/maps/visual/style/source/GeoJsonStyleSource;", "Lcom/amazon/maps/visual/style/source/StyleSource;", "attribution", "", "buffer", "", "cluster", "", "clusterMaxZoom", "clusterProperties", "", "Lkotlin/Pair;", "Lcom/amazon/maps/visual/style/expression/StyleExpression;", "clusterRadius", "data", "Lcom/amazon/maps/visual/style/source/GeoJsonStyleSource$GeoJsonData;", "generateId", "lineMetrics", "maxZoom", "prefetchZoomDelta", "sourceId", "tolerance", "", "uri", "Ljava/net/URI;", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/util/Map;Ljava/lang/Integer;Lcom/amazon/maps/visual/style/source/GeoJsonStyleSource$GeoJsonData;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Double;Ljava/net/URI;)V", "getAttribution", "()Ljava/lang/String;", "getBuffer", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCluster", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getClusterMaxZoom", "getClusterProperties", "()Ljava/util/Map;", "getClusterRadius", "getData", "()Lcom/amazon/maps/visual/style/source/GeoJsonStyleSource$GeoJsonData;", "getGenerateId", "getLineMetrics", "getMaxZoom", "getPrefetchZoomDelta", "getSourceId", "getTolerance", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getUri", "()Ljava/net/URI;", "type", "Lcom/amazon/maps/visual/style/source/StyleSource$Type;", "getType", "()Lcom/amazon/maps/visual/style/source/StyleSource$Type;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/util/Map;Ljava/lang/Integer;Lcom/amazon/maps/visual/style/source/GeoJsonStyleSource$GeoJsonData;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Double;Ljava/net/URI;)Lcom/amazon/maps/visual/style/source/GeoJsonStyleSource;", "equals", "other", "", "hashCode", "toString", "GeoJsonData", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GeoJsonStyleSource implements StyleSource {
    private final String attribution;
    private final Integer buffer;
    private final Boolean cluster;
    private final Integer clusterMaxZoom;
    private final Map<String, Pair<StyleExpression, StyleExpression>> clusterProperties;
    private final Integer clusterRadius;
    private final GeoJsonData data;
    private final Boolean generateId;
    private final Boolean lineMetrics;
    private final Integer maxZoom;
    private final Integer prefetchZoomDelta;
    private final String sourceId;
    private final Double tolerance;
    private final StyleSource.Type type;
    private final URI uri;

    /* JADX INFO: compiled from: GeoJsonStyleSource.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/maps/visual/style/source/GeoJsonStyleSource$GeoJsonData;", "", "<init>", "()V", "FeatureCollectionData", "FeatureData", "GeometryData", "GeoJsonString", "Lcom/amazon/maps/visual/style/source/GeoJsonStyleSource$GeoJsonData$FeatureCollectionData;", "Lcom/amazon/maps/visual/style/source/GeoJsonStyleSource$GeoJsonData$FeatureData;", "Lcom/amazon/maps/visual/style/source/GeoJsonStyleSource$GeoJsonData$GeoJsonString;", "Lcom/amazon/maps/visual/style/source/GeoJsonStyleSource$GeoJsonData$GeometryData;", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static abstract class GeoJsonData {

        /* JADX INFO: compiled from: GeoJsonStyleSource.kt */
        @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0017\b\u0016\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\u0004\u0010\tJ\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/maps/visual/style/source/GeoJsonStyleSource$GeoJsonData$FeatureCollectionData;", "Lcom/amazon/maps/visual/style/source/GeoJsonStyleSource$GeoJsonData;", "featureCollection", "Lcom/amazon/maps/visual/geojson/GeoJsonFeatureCollection;", "<init>", "(Lcom/amazon/maps/visual/geojson/GeoJsonFeatureCollection;)V", "features", "", "Lcom/amazon/maps/visual/geojson/GeoJsonFeature;", "(Ljava/util/List;)V", "getFeatureCollection", "()Lcom/amazon/maps/visual/geojson/GeoJsonFeatureCollection;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class FeatureCollectionData extends GeoJsonData {
            private final GeoJsonFeatureCollection featureCollection;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public FeatureCollectionData(GeoJsonFeatureCollection featureCollection) {
                super(null);
                Intrinsics.checkNotNullParameter(featureCollection, "featureCollection");
                this.featureCollection = featureCollection;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public FeatureCollectionData(List<GeoJsonFeature> features) {
                this(new GeoJsonFeatureCollection(features));
                Intrinsics.checkNotNullParameter(features, "features");
            }

            public static /* synthetic */ FeatureCollectionData copy$default(FeatureCollectionData featureCollectionData, GeoJsonFeatureCollection geoJsonFeatureCollection, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    geoJsonFeatureCollection = featureCollectionData.featureCollection;
                }
                return featureCollectionData.copy(geoJsonFeatureCollection);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final GeoJsonFeatureCollection getFeatureCollection() {
                return this.featureCollection;
            }

            public final FeatureCollectionData copy(GeoJsonFeatureCollection featureCollection) {
                Intrinsics.checkNotNullParameter(featureCollection, "featureCollection");
                return new FeatureCollectionData(featureCollection);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof FeatureCollectionData) && Intrinsics.areEqual(this.featureCollection, ((FeatureCollectionData) other).featureCollection);
            }

            public final GeoJsonFeatureCollection getFeatureCollection() {
                return this.featureCollection;
            }

            public int hashCode() {
                return this.featureCollection.hashCode();
            }

            public String toString() {
                return "FeatureCollectionData(featureCollection=" + this.featureCollection + CrashDetailKeys.CLOSED_PARENTHESIS;
            }
        }

        /* JADX INFO: compiled from: GeoJsonStyleSource.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/maps/visual/style/source/GeoJsonStyleSource$GeoJsonData$FeatureData;", "Lcom/amazon/maps/visual/style/source/GeoJsonStyleSource$GeoJsonData;", "feature", "Lcom/amazon/maps/visual/geojson/GeoJsonFeature;", "<init>", "(Lcom/amazon/maps/visual/geojson/GeoJsonFeature;)V", "getFeature", "()Lcom/amazon/maps/visual/geojson/GeoJsonFeature;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class FeatureData extends GeoJsonData {
            private final GeoJsonFeature feature;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public FeatureData(GeoJsonFeature feature) {
                super(null);
                Intrinsics.checkNotNullParameter(feature, "feature");
                this.feature = feature;
            }

            public static /* synthetic */ FeatureData copy$default(FeatureData featureData, GeoJsonFeature geoJsonFeature, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    geoJsonFeature = featureData.feature;
                }
                return featureData.copy(geoJsonFeature);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final GeoJsonFeature getFeature() {
                return this.feature;
            }

            public final FeatureData copy(GeoJsonFeature feature) {
                Intrinsics.checkNotNullParameter(feature, "feature");
                return new FeatureData(feature);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof FeatureData) && Intrinsics.areEqual(this.feature, ((FeatureData) other).feature);
            }

            public final GeoJsonFeature getFeature() {
                return this.feature;
            }

            public int hashCode() {
                return this.feature.hashCode();
            }

            public String toString() {
                return "FeatureData(feature=" + this.feature + CrashDetailKeys.CLOSED_PARENTHESIS;
            }
        }

        /* JADX INFO: compiled from: GeoJsonStyleSource.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/maps/visual/style/source/GeoJsonStyleSource$GeoJsonData$GeoJsonString;", "Lcom/amazon/maps/visual/style/source/GeoJsonStyleSource$GeoJsonData;", "geoJson", "", "<init>", "(Ljava/lang/String;)V", "getGeoJson", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class GeoJsonString extends GeoJsonData {
            private final String geoJson;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public GeoJsonString(String geoJson) {
                super(null);
                Intrinsics.checkNotNullParameter(geoJson, "geoJson");
                this.geoJson = geoJson;
            }

            public static /* synthetic */ GeoJsonString copy$default(GeoJsonString geoJsonString, String str, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = geoJsonString.geoJson;
                }
                return geoJsonString.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getGeoJson() {
                return this.geoJson;
            }

            public final GeoJsonString copy(String geoJson) {
                Intrinsics.checkNotNullParameter(geoJson, "geoJson");
                return new GeoJsonString(geoJson);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof GeoJsonString) && Intrinsics.areEqual(this.geoJson, ((GeoJsonString) other).geoJson);
            }

            public final String getGeoJson() {
                return this.geoJson;
            }

            public int hashCode() {
                return this.geoJson.hashCode();
            }

            public String toString() {
                return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("GeoJsonString(geoJson=", this.geoJson, CrashDetailKeys.CLOSED_PARENTHESIS);
            }
        }

        /* JADX INFO: compiled from: GeoJsonStyleSource.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/maps/visual/style/source/GeoJsonStyleSource$GeoJsonData$GeometryData;", "Lcom/amazon/maps/visual/style/source/GeoJsonStyleSource$GeoJsonData;", "geometry", "Lcom/amazon/maps/visual/geojson/GeoJsonGeometry;", "<init>", "(Lcom/amazon/maps/visual/geojson/GeoJsonGeometry;)V", "getGeometry", "()Lcom/amazon/maps/visual/geojson/GeoJsonGeometry;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class GeometryData extends GeoJsonData {
            private final GeoJsonGeometry geometry;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public GeometryData(GeoJsonGeometry geometry) {
                super(null);
                Intrinsics.checkNotNullParameter(geometry, "geometry");
                this.geometry = geometry;
            }

            public static /* synthetic */ GeometryData copy$default(GeometryData geometryData, GeoJsonGeometry geoJsonGeometry, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    geoJsonGeometry = geometryData.geometry;
                }
                return geometryData.copy(geoJsonGeometry);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final GeoJsonGeometry getGeometry() {
                return this.geometry;
            }

            public final GeometryData copy(GeoJsonGeometry geometry) {
                Intrinsics.checkNotNullParameter(geometry, "geometry");
                return new GeometryData(geometry);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof GeometryData) && Intrinsics.areEqual(this.geometry, ((GeometryData) other).geometry);
            }

            public final GeoJsonGeometry getGeometry() {
                return this.geometry;
            }

            public int hashCode() {
                return this.geometry.hashCode();
            }

            public String toString() {
                return "GeometryData(geometry=" + this.geometry + CrashDetailKeys.CLOSED_PARENTHESIS;
            }
        }

        private GeoJsonData() {
        }

        public /* synthetic */ GeoJsonData(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GeoJsonStyleSource(String str, Integer num, Boolean bool, Integer num2, Map<String, ? extends Pair<? extends StyleExpression, ? extends StyleExpression>> map, Integer num3, GeoJsonData geoJsonData, Boolean bool2, Boolean bool3, Integer num4, Integer num5, String sourceId, Double d2, URI uri) {
        Intrinsics.checkNotNullParameter(sourceId, "sourceId");
        this.attribution = str;
        this.buffer = num;
        this.cluster = bool;
        this.clusterMaxZoom = num2;
        this.clusterProperties = map;
        this.clusterRadius = num3;
        this.data = geoJsonData;
        this.generateId = bool2;
        this.lineMetrics = bool3;
        this.maxZoom = num4;
        this.prefetchZoomDelta = num5;
        this.sourceId = sourceId;
        this.tolerance = d2;
        this.uri = uri;
        this.type = StyleSource.Type.GEOJSON;
    }

    public /* synthetic */ GeoJsonStyleSource(String str, Integer num, Boolean bool, Integer num2, Map map, Integer num3, GeoJsonData geoJsonData, Boolean bool2, Boolean bool3, Integer num4, Integer num5, String str2, Double d2, URI uri, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : num, (i2 & 4) != 0 ? null : bool, (i2 & 8) != 0 ? null : num2, (i2 & 16) != 0 ? null : map, (i2 & 32) != 0 ? null : num3, (i2 & 64) != 0 ? null : geoJsonData, (i2 & 128) != 0 ? null : bool2, (i2 & 256) != 0 ? null : bool3, (i2 & 512) != 0 ? null : num4, (i2 & 1024) != 0 ? null : num5, str2, (i2 & 4096) != 0 ? null : d2, (i2 & 8192) != 0 ? null : uri);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAttribution() {
        return this.attribution;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Integer getMaxZoom() {
        return this.maxZoom;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Integer getPrefetchZoomDelta() {
        return this.prefetchZoomDelta;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getSourceId() {
        return this.sourceId;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Double getTolerance() {
        return this.tolerance;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final URI getUri() {
        return this.uri;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getBuffer() {
        return this.buffer;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getCluster() {
        return this.cluster;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getClusterMaxZoom() {
        return this.clusterMaxZoom;
    }

    public final Map<String, Pair<StyleExpression, StyleExpression>> component5() {
        return this.clusterProperties;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getClusterRadius() {
        return this.clusterRadius;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final GeoJsonData getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Boolean getGenerateId() {
        return this.generateId;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Boolean getLineMetrics() {
        return this.lineMetrics;
    }

    public final GeoJsonStyleSource copy(String attribution, Integer buffer, Boolean cluster, Integer clusterMaxZoom, Map<String, ? extends Pair<? extends StyleExpression, ? extends StyleExpression>> clusterProperties, Integer clusterRadius, GeoJsonData data, Boolean generateId, Boolean lineMetrics, Integer maxZoom, Integer prefetchZoomDelta, String sourceId, Double tolerance, URI uri) {
        Intrinsics.checkNotNullParameter(sourceId, "sourceId");
        return new GeoJsonStyleSource(attribution, buffer, cluster, clusterMaxZoom, clusterProperties, clusterRadius, data, generateId, lineMetrics, maxZoom, prefetchZoomDelta, sourceId, tolerance, uri);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GeoJsonStyleSource)) {
            return false;
        }
        GeoJsonStyleSource geoJsonStyleSource = (GeoJsonStyleSource) other;
        return Intrinsics.areEqual(this.attribution, geoJsonStyleSource.attribution) && Intrinsics.areEqual(this.buffer, geoJsonStyleSource.buffer) && Intrinsics.areEqual(this.cluster, geoJsonStyleSource.cluster) && Intrinsics.areEqual(this.clusterMaxZoom, geoJsonStyleSource.clusterMaxZoom) && Intrinsics.areEqual(this.clusterProperties, geoJsonStyleSource.clusterProperties) && Intrinsics.areEqual(this.clusterRadius, geoJsonStyleSource.clusterRadius) && Intrinsics.areEqual(this.data, geoJsonStyleSource.data) && Intrinsics.areEqual(this.generateId, geoJsonStyleSource.generateId) && Intrinsics.areEqual(this.lineMetrics, geoJsonStyleSource.lineMetrics) && Intrinsics.areEqual(this.maxZoom, geoJsonStyleSource.maxZoom) && Intrinsics.areEqual(this.prefetchZoomDelta, geoJsonStyleSource.prefetchZoomDelta) && Intrinsics.areEqual(this.sourceId, geoJsonStyleSource.sourceId) && Intrinsics.areEqual((Object) this.tolerance, (Object) geoJsonStyleSource.tolerance) && Intrinsics.areEqual(this.uri, geoJsonStyleSource.uri);
    }

    public final String getAttribution() {
        return this.attribution;
    }

    public final Integer getBuffer() {
        return this.buffer;
    }

    public final Boolean getCluster() {
        return this.cluster;
    }

    public final Integer getClusterMaxZoom() {
        return this.clusterMaxZoom;
    }

    public final Map<String, Pair<StyleExpression, StyleExpression>> getClusterProperties() {
        return this.clusterProperties;
    }

    public final Integer getClusterRadius() {
        return this.clusterRadius;
    }

    public final GeoJsonData getData() {
        return this.data;
    }

    public final Boolean getGenerateId() {
        return this.generateId;
    }

    public final Boolean getLineMetrics() {
        return this.lineMetrics;
    }

    public final Integer getMaxZoom() {
        return this.maxZoom;
    }

    public final Integer getPrefetchZoomDelta() {
        return this.prefetchZoomDelta;
    }

    @Override // com.amazon.maps.visual.style.source.StyleSource
    public String getSourceId() {
        return this.sourceId;
    }

    public final Double getTolerance() {
        return this.tolerance;
    }

    @Override // com.amazon.maps.visual.style.source.StyleSource
    public StyleSource.Type getType() {
        return this.type;
    }

    public final URI getUri() {
        return this.uri;
    }

    public int hashCode() {
        String str = this.attribution;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.buffer;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.cluster;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num2 = this.clusterMaxZoom;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Map<String, Pair<StyleExpression, StyleExpression>> map = this.clusterProperties;
        int iHashCode5 = (iHashCode4 + (map == null ? 0 : map.hashCode())) * 31;
        Integer num3 = this.clusterRadius;
        int iHashCode6 = (iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
        GeoJsonData geoJsonData = this.data;
        int iHashCode7 = (iHashCode6 + (geoJsonData == null ? 0 : geoJsonData.hashCode())) * 31;
        Boolean bool2 = this.generateId;
        int iHashCode8 = (iHashCode7 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.lineMetrics;
        int iHashCode9 = (iHashCode8 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Integer num4 = this.maxZoom;
        int iHashCode10 = (iHashCode9 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.prefetchZoomDelta;
        int iM = c$$ExternalSyntheticOutline0.m((iHashCode10 + (num5 == null ? 0 : num5.hashCode())) * 31, 31, this.sourceId);
        Double d2 = this.tolerance;
        int iHashCode11 = (iM + (d2 == null ? 0 : d2.hashCode())) * 31;
        URI uri = this.uri;
        return iHashCode11 + (uri != null ? uri.hashCode() : 0);
    }

    public String toString() {
        String str = this.attribution;
        Integer num = this.buffer;
        Boolean bool = this.cluster;
        Integer num2 = this.clusterMaxZoom;
        Map<String, Pair<StyleExpression, StyleExpression>> map = this.clusterProperties;
        Integer num3 = this.clusterRadius;
        GeoJsonData geoJsonData = this.data;
        Boolean bool2 = this.generateId;
        Boolean bool3 = this.lineMetrics;
        Integer num4 = this.maxZoom;
        Integer num5 = this.prefetchZoomDelta;
        String str2 = this.sourceId;
        Double d2 = this.tolerance;
        URI uri = this.uri;
        StringBuilder sb = new StringBuilder("GeoJsonStyleSource(attribution=");
        sb.append(str);
        sb.append(", buffer=");
        sb.append(num);
        sb.append(", cluster=");
        sb.append(bool);
        sb.append(", clusterMaxZoom=");
        sb.append(num2);
        sb.append(", clusterProperties=");
        sb.append(map);
        sb.append(", clusterRadius=");
        sb.append(num3);
        sb.append(", data=");
        sb.append(geoJsonData);
        sb.append(", generateId=");
        sb.append(bool2);
        sb.append(", lineMetrics=");
        sb.append(bool3);
        sb.append(", maxZoom=");
        sb.append(num4);
        sb.append(", prefetchZoomDelta=");
        TransportImpl$$ExternalSyntheticLambda0.m(num5, ", sourceId=", str2, ", tolerance=", sb);
        sb.append(d2);
        sb.append(", uri=");
        sb.append(uri);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
