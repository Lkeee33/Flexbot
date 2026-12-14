package com.amazon.geostudiogam.model;

import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline1;
import com.amazon.geo.mapsv2.internal.ActionJournalCrashListener;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GeoPoint.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u0006\n\u0002\b\t\u0018\u0000 A2\u00020\u0001:\u0002ABB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0013\u001a\u00020\u00002\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00110\u0010H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\bR\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001e\u0010\bR\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b \u0010\bR\u0019\u0010!\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\u001b\u001a\u0004\b\"\u0010\bR\u0019\u0010$\u001a\u0004\u0018\u00010#8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010(\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b(\u0010\u001b\u001a\u0004\b)\u0010\bR\u0019\u0010*\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b*\u0010\u001b\u001a\u0004\b+\u0010\bR\u0019\u0010,\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b,\u0010\u001b\u001a\u0004\b-\u0010\bR\u0019\u0010.\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b.\u0010\u001b\u001a\u0004\b/\u0010\bR\u0019\u00100\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0019\u00104\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b4\u00101\u001a\u0004\b5\u00103R\u0019\u00106\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b6\u0010\u001b\u001a\u0004\b7\u0010\bR\u0019\u00108\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b8\u0010\u001b\u001a\u0004\b9\u0010\bR\u0019\u0010;\u001a\u0004\u0018\u00010:8\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u0019\u0010?\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b?\u0010\u001b\u001a\u0004\b@\u0010\b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006C"}, d2 = {"Lcom/amazon/geostudiogam/model/GeoPoint;", "", "Lcom/amazon/geostudiogam/model/GeoPoint$Builder;", "builder", "<init>", "(Lcom/amazon/geostudiogam/model/GeoPoint$Builder;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkotlin/Function1;", "", "block", "copy", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/GeoPoint;", "Lcom/amazon/geostudiogam/model/Address;", PlaceEnrichmentDaoImpl.COL_PLACE_ADDRESS, "Lcom/amazon/geostudiogam/model/Address;", "getAddress", "()Lcom/amazon/geostudiogam/model/Address;", "addressId", "Ljava/lang/String;", "getAddressId", "boundingBox", "getBoundingBox", "calculationMethod", "getCalculationMethod", "confidence", "getConfidence", "Lcom/amazon/geostudiogam/model/Coordinates;", "coordinates", "Lcom/amazon/geostudiogam/model/Coordinates;", "getCoordinates", "()Lcom/amazon/geostudiogam/model/Coordinates;", "externalId", "getExternalId", "matchCode", "getMatchCode", "polygonalGeofence", "getPolygonalGeofence", "quality", "getQuality", "rank", "Ljava/lang/Integer;", "getRank", "()Ljava/lang/Integer;", "scope", "getScope", "source", "getSource", ActionJournalCrashListener.ACTION_JOURNAL_LOG_TIME, "getTime", "", "tolerance", "Ljava/lang/Double;", "getTolerance", "()Ljava/lang/Double;", "type", "getType", "Companion", "Builder", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GeoPoint {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Address address;
    private final String addressId;
    private final String boundingBox;
    private final String calculationMethod;
    private final String confidence;
    private final Coordinates coordinates;
    private final String externalId;
    private final String matchCode;
    private final String polygonalGeofence;
    private final String quality;
    private final Integer rank;
    private final Integer scope;
    private final String source;
    private final String time;
    private final Double tolerance;
    private final String type;

    /* JADX INFO: compiled from: GeoPoint.kt */
    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u0006\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0011\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\r\u001a\u00020\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0010\u001a\u00020\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0004\b\u0010\u0010\u000eJ\u000f\u0010\u0013\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0011\u0010\u0012R$\u0010\r\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010!\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\u001c\u001a\u0004\b\"\u0010\u001e\"\u0004\b#\u0010 R$\u0010$\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001c\u001a\u0004\b%\u0010\u001e\"\u0004\b&\u0010 R$\u0010'\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010\u001c\u001a\u0004\b(\u0010\u001e\"\u0004\b)\u0010 R$\u0010\u0010\u001a\u0004\u0018\u00010*8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R$\u00100\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010\u001c\u001a\u0004\b1\u0010\u001e\"\u0004\b2\u0010 R$\u00103\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u0010\u001c\u001a\u0004\b4\u0010\u001e\"\u0004\b5\u0010 R$\u00106\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u0010\u001c\u001a\u0004\b7\u0010\u001e\"\u0004\b8\u0010 R$\u00109\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010\u001c\u001a\u0004\b:\u0010\u001e\"\u0004\b;\u0010 R$\u0010=\u001a\u0004\u0018\u00010<8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR$\u0010C\u001a\u0004\u0018\u00010<8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010>\u001a\u0004\bD\u0010@\"\u0004\bE\u0010BR$\u0010F\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010\u001c\u001a\u0004\bG\u0010\u001e\"\u0004\bH\u0010 R$\u0010I\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010\u001c\u001a\u0004\bJ\u0010\u001e\"\u0004\bK\u0010 R$\u0010M\u001a\u0004\u0018\u00010L8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR$\u0010S\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bS\u0010\u001c\u001a\u0004\bT\u0010\u001e\"\u0004\bU\u0010 ¨\u0006V"}, d2 = {"Lcom/amazon/geostudiogam/model/GeoPoint$Builder;", "", "<init>", "()V", "Lcom/amazon/geostudiogam/model/GeoPoint;", "x", "(Lcom/amazon/geostudiogam/model/GeoPoint;)V", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "()Lcom/amazon/geostudiogam/model/GeoPoint;", "Lkotlin/Function1;", "Lcom/amazon/geostudiogam/model/Address$Builder;", "", "block", PlaceEnrichmentDaoImpl.COL_PLACE_ADDRESS, "(Lkotlin/jvm/functions/Function1;)V", "Lcom/amazon/geostudiogam/model/Coordinates$Builder;", "coordinates", "correctErrors$GeoStudioGAMKotlinClient", "()Lcom/amazon/geostudiogam/model/GeoPoint$Builder;", "correctErrors", "Lcom/amazon/geostudiogam/model/Address;", "Lcom/amazon/geostudiogam/model/Address;", "getAddress", "()Lcom/amazon/geostudiogam/model/Address;", "setAddress", "(Lcom/amazon/geostudiogam/model/Address;)V", "", "addressId", "Ljava/lang/String;", "getAddressId", "()Ljava/lang/String;", "setAddressId", "(Ljava/lang/String;)V", "boundingBox", "getBoundingBox", "setBoundingBox", "calculationMethod", "getCalculationMethod", "setCalculationMethod", "confidence", "getConfidence", "setConfidence", "Lcom/amazon/geostudiogam/model/Coordinates;", "Lcom/amazon/geostudiogam/model/Coordinates;", "getCoordinates", "()Lcom/amazon/geostudiogam/model/Coordinates;", "setCoordinates", "(Lcom/amazon/geostudiogam/model/Coordinates;)V", "externalId", "getExternalId", "setExternalId", "matchCode", "getMatchCode", "setMatchCode", "polygonalGeofence", "getPolygonalGeofence", "setPolygonalGeofence", "quality", "getQuality", "setQuality", "", "rank", "Ljava/lang/Integer;", "getRank", "()Ljava/lang/Integer;", "setRank", "(Ljava/lang/Integer;)V", "scope", "getScope", "setScope", "source", "getSource", "setSource", ActionJournalCrashListener.ACTION_JOURNAL_LOG_TIME, "getTime", "setTime", "", "tolerance", "Ljava/lang/Double;", "getTolerance", "()Ljava/lang/Double;", "setTolerance", "(Ljava/lang/Double;)V", "type", "getType", "setType", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private Address address;
        private String addressId;
        private String boundingBox;
        private String calculationMethod;
        private String confidence;
        private Coordinates coordinates;
        private String externalId;
        private String matchCode;
        private String polygonalGeofence;
        private String quality;
        private Integer rank;
        private Integer scope;
        private String source;
        private String time;
        private Double tolerance;
        private String type;

        public Builder() {
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(GeoPoint x2) {
            this();
            Intrinsics.checkNotNullParameter(x2, "x");
            this.address = x2.getAddress();
            this.addressId = x2.getAddressId();
            this.boundingBox = x2.getBoundingBox();
            this.calculationMethod = x2.getCalculationMethod();
            this.confidence = x2.getConfidence();
            this.coordinates = x2.getCoordinates();
            this.externalId = x2.getExternalId();
            this.matchCode = x2.getMatchCode();
            this.polygonalGeofence = x2.getPolygonalGeofence();
            this.quality = x2.getQuality();
            this.rank = x2.getRank();
            this.scope = x2.getScope();
            this.source = x2.getSource();
            this.time = x2.getTime();
            this.tolerance = x2.getTolerance();
            this.type = x2.getType();
        }

        public final void address(Function1<? super Address.Builder, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            this.address = GeoPointKt.comAmazonGeostudiogamModelAddressDslBuilderRef.invoke(block);
        }

        public final GeoPoint build() {
            return new GeoPoint(this, null);
        }

        public final void coordinates(Function1<? super Coordinates.Builder, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            this.coordinates = GeoPointKt.comAmazonGeostudiogamModelCoordinatesDslBuilderRef.invoke(block);
        }

        public final Builder correctErrors$GeoStudioGAMKotlinClient() {
            return this;
        }

        public final Address getAddress() {
            return this.address;
        }

        public final String getAddressId() {
            return this.addressId;
        }

        public final String getBoundingBox() {
            return this.boundingBox;
        }

        public final String getCalculationMethod() {
            return this.calculationMethod;
        }

        public final String getConfidence() {
            return this.confidence;
        }

        public final Coordinates getCoordinates() {
            return this.coordinates;
        }

        public final String getExternalId() {
            return this.externalId;
        }

        public final String getMatchCode() {
            return this.matchCode;
        }

        public final String getPolygonalGeofence() {
            return this.polygonalGeofence;
        }

        public final String getQuality() {
            return this.quality;
        }

        public final Integer getRank() {
            return this.rank;
        }

        public final Integer getScope() {
            return this.scope;
        }

        public final String getSource() {
            return this.source;
        }

        public final String getTime() {
            return this.time;
        }

        public final Double getTolerance() {
            return this.tolerance;
        }

        public final String getType() {
            return this.type;
        }

        public final void setAddress(Address address) {
            this.address = address;
        }

        public final void setAddressId(String str) {
            this.addressId = str;
        }

        public final void setBoundingBox(String str) {
            this.boundingBox = str;
        }

        public final void setCalculationMethod(String str) {
            this.calculationMethod = str;
        }

        public final void setConfidence(String str) {
            this.confidence = str;
        }

        public final void setCoordinates(Coordinates coordinates) {
            this.coordinates = coordinates;
        }

        public final void setExternalId(String str) {
            this.externalId = str;
        }

        public final void setMatchCode(String str) {
            this.matchCode = str;
        }

        public final void setPolygonalGeofence(String str) {
            this.polygonalGeofence = str;
        }

        public final void setQuality(String str) {
            this.quality = str;
        }

        public final void setRank(Integer num) {
            this.rank = num;
        }

        public final void setScope(Integer num) {
            this.scope = num;
        }

        public final void setSource(String str) {
            this.source = str;
        }

        public final void setTime(String str) {
            this.time = str;
        }

        public final void setTolerance(Double d2) {
            this.tolerance = d2;
        }

        public final void setType(String str) {
            this.type = str;
        }
    }

    /* JADX INFO: compiled from: GeoPoint.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\t\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0086\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/geostudiogam/model/GeoPoint$Companion;", "", "<init>", "()V", "Lkotlin/Function1;", "Lcom/amazon/geostudiogam/model/GeoPoint$Builder;", "", "block", "Lcom/amazon/geostudiogam/model/GeoPoint;", "invoke", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/GeoPoint;", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final GeoPoint invoke(Function1<? super Builder, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            Builder builder = new Builder();
            block.invoke(builder);
            return builder.build();
        }
    }

    private GeoPoint(Builder builder) {
        this.address = builder.getAddress();
        this.addressId = builder.getAddressId();
        this.boundingBox = builder.getBoundingBox();
        this.calculationMethod = builder.getCalculationMethod();
        this.confidence = builder.getConfidence();
        this.coordinates = builder.getCoordinates();
        this.externalId = builder.getExternalId();
        this.matchCode = builder.getMatchCode();
        this.polygonalGeofence = builder.getPolygonalGeofence();
        this.quality = builder.getQuality();
        this.rank = builder.getRank();
        this.scope = builder.getScope();
        this.source = builder.getSource();
        this.time = builder.getTime();
        this.tolerance = builder.getTolerance();
        this.type = builder.getType();
    }

    public /* synthetic */ GeoPoint(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public static /* synthetic */ GeoPoint copy$default(GeoPoint geoPoint, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: com.amazon.geostudiogam.model.GeoPoint.copy.1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Builder builder) {
                    invoke2(builder);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Builder builder = new Builder(geoPoint);
        block.invoke(builder);
        return builder.build();
    }

    public final GeoPoint copy(Function1<? super Builder, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Builder builder = new Builder(this);
        block.invoke(builder);
        return builder.build();
    }

    public boolean equals(Object other) {
        boolean zEquals;
        if (this == other) {
            return true;
        }
        if (other == null || GeoPoint.class != other.getClass()) {
            return false;
        }
        GeoPoint geoPoint = (GeoPoint) other;
        if (!Intrinsics.areEqual(this.address, geoPoint.address) || !Intrinsics.areEqual(this.addressId, geoPoint.addressId) || !Intrinsics.areEqual(this.boundingBox, geoPoint.boundingBox) || !Intrinsics.areEqual(this.calculationMethod, geoPoint.calculationMethod) || !Intrinsics.areEqual(this.confidence, geoPoint.confidence) || !Intrinsics.areEqual(this.coordinates, geoPoint.coordinates) || !Intrinsics.areEqual(this.externalId, geoPoint.externalId) || !Intrinsics.areEqual(this.matchCode, geoPoint.matchCode) || !Intrinsics.areEqual(this.polygonalGeofence, geoPoint.polygonalGeofence) || !Intrinsics.areEqual(this.quality, geoPoint.quality) || !Intrinsics.areEqual(this.rank, geoPoint.rank) || !Intrinsics.areEqual(this.scope, geoPoint.scope) || !Intrinsics.areEqual(this.source, geoPoint.source) || !Intrinsics.areEqual(this.time, geoPoint.time)) {
            return false;
        }
        Double d2 = this.tolerance;
        if (d2 != null) {
            zEquals = d2.equals(geoPoint.tolerance);
        } else {
            zEquals = geoPoint.tolerance == null;
        }
        return zEquals && Intrinsics.areEqual(this.type, geoPoint.type);
    }

    public final Address getAddress() {
        return this.address;
    }

    public final String getAddressId() {
        return this.addressId;
    }

    public final String getBoundingBox() {
        return this.boundingBox;
    }

    public final String getCalculationMethod() {
        return this.calculationMethod;
    }

    public final String getConfidence() {
        return this.confidence;
    }

    public final Coordinates getCoordinates() {
        return this.coordinates;
    }

    public final String getExternalId() {
        return this.externalId;
    }

    public final String getMatchCode() {
        return this.matchCode;
    }

    public final String getPolygonalGeofence() {
        return this.polygonalGeofence;
    }

    public final String getQuality() {
        return this.quality;
    }

    public final Integer getRank() {
        return this.rank;
    }

    public final Integer getScope() {
        return this.scope;
    }

    public final String getSource() {
        return this.source;
    }

    public final String getTime() {
        return this.time;
    }

    public final Double getTolerance() {
        return this.tolerance;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        Address address = this.address;
        int iHashCode = (address != null ? address.hashCode() : 0) * 31;
        String str = this.addressId;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.boundingBox;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.calculationMethod;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.confidence;
        int iHashCode5 = (iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
        Coordinates coordinates = this.coordinates;
        int iHashCode6 = (iHashCode5 + (coordinates != null ? coordinates.hashCode() : 0)) * 31;
        String str5 = this.externalId;
        int iHashCode7 = (iHashCode6 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.matchCode;
        int iHashCode8 = (iHashCode7 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.polygonalGeofence;
        int iHashCode9 = (iHashCode8 + (str7 != null ? str7.hashCode() : 0)) * 31;
        String str8 = this.quality;
        int iHashCode10 = (iHashCode9 + (str8 != null ? str8.hashCode() : 0)) * 31;
        Integer num = this.rank;
        int iIntValue = (iHashCode10 + (num != null ? num.intValue() : 0)) * 31;
        Integer num2 = this.scope;
        int iIntValue2 = (iIntValue + (num2 != null ? num2.intValue() : 0)) * 31;
        String str9 = this.source;
        int iHashCode11 = (iIntValue2 + (str9 != null ? str9.hashCode() : 0)) * 31;
        String str10 = this.time;
        int iHashCode12 = (iHashCode11 + (str10 != null ? str10.hashCode() : 0)) * 31;
        Double d2 = this.tolerance;
        int iHashCode13 = (iHashCode12 + (d2 != null ? Double.hashCode(d2.doubleValue()) : 0)) * 31;
        String str11 = this.type;
        return iHashCode13 + (str11 != null ? str11.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GeoPoint(");
        sb.append("address=" + this.address + ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "addressId=", this.addressId, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "boundingBox=", this.boundingBox, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "calculationMethod=", this.calculationMethod, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "confidence=", this.confidence, ",");
        sb.append("coordinates=" + this.coordinates + ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "externalId=", this.externalId, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "matchCode=", this.matchCode, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "polygonalGeofence=", this.polygonalGeofence, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "quality=", this.quality, ",");
        AddressSuggestion$$ExternalSyntheticOutline1.m("rank=", this.rank, ",", sb);
        AddressSuggestion$$ExternalSyntheticOutline1.m("scope=", this.scope, ",", sb);
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "source=", this.source, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "time=", this.time, ",");
        sb.append("tolerance=" + this.tolerance + ",");
        return AccessAttributeData$$ExternalSyntheticOutline0.m(sb, "type=", this.type, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
