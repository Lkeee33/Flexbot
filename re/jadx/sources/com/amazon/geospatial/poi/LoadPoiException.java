package com.amazon.geospatial.poi;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: LoadPoiException.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00060\u0001j\u0002`\u0002:\t\t\n\u000b\f\r\u000e\u000f\u0010\u0011B\u001d\b\u0004\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\b\u0082\u0001\u000b\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c¨\u0006\u001d"}, d2 = {"Lcom/amazon/geospatial/poi/LoadPoiException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "throwable", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "FuelStationUnknownFailureException", "FuelStationBoundingBoxException", "FuelStationNoResultsException", "FuelStationUnrecognizedVinException", "FuelStationBadRequestException", "FuelStationVinMissingException", "EvStationUnknownFailureException", "EvStationNoResultsException", "EvStationBadRequestException", "Lcom/amazon/geospatial/poi/LoadPoiException$EvStationBadRequestException;", "Lcom/amazon/geospatial/poi/LoadPoiException$EvStationNoResultsException;", "Lcom/amazon/geospatial/poi/LoadPoiException$EvStationUnknownFailureException;", "Lcom/amazon/geospatial/poi/LoadPoiException$FuelStationBadRequestException;", "Lcom/amazon/geospatial/poi/LoadPoiException$FuelStationBoundingBoxException;", "Lcom/amazon/geospatial/poi/LoadPoiException$FuelStationNoResultsException;", "Lcom/amazon/geospatial/poi/LoadPoiException$FuelStationUnknownFailureException;", "Lcom/amazon/geospatial/poi/LoadPoiException$FuelStationUnrecognizedVinException;", "Lcom/amazon/geospatial/poi/LoadPoiException$FuelStationVinMissingException;", "Lcom/amazon/geospatial/poi/UnlockFuelCardException$BadRequestException;", "Lcom/amazon/geospatial/poi/UnlockFuelCardException$UnknownFailureException;", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class LoadPoiException extends Exception {

    /* JADX INFO: compiled from: LoadPoiException.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/geospatial/poi/LoadPoiException$EvStationBadRequestException;", "Lcom/amazon/geospatial/poi/LoadPoiException;", "message", "", "throwable", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class EvStationBadRequestException extends LoadPoiException {
        /* JADX WARN: Multi-variable type inference failed */
        public EvStationBadRequestException() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public EvStationBadRequestException(String str, Throwable th) {
            super(str, th, null);
        }

        public /* synthetic */ EvStationBadRequestException(String str, Throwable th, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : th);
        }
    }

    /* JADX INFO: compiled from: LoadPoiException.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/geospatial/poi/LoadPoiException$EvStationNoResultsException;", "Lcom/amazon/geospatial/poi/LoadPoiException;", "message", "", "throwable", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class EvStationNoResultsException extends LoadPoiException {
        /* JADX WARN: Multi-variable type inference failed */
        public EvStationNoResultsException() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public EvStationNoResultsException(String str, Throwable th) {
            super(str, th, null);
        }

        public /* synthetic */ EvStationNoResultsException(String str, Throwable th, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : th);
        }
    }

    /* JADX INFO: compiled from: LoadPoiException.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/geospatial/poi/LoadPoiException$EvStationUnknownFailureException;", "Lcom/amazon/geospatial/poi/LoadPoiException;", "message", "", "throwable", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class EvStationUnknownFailureException extends LoadPoiException {
        /* JADX WARN: Multi-variable type inference failed */
        public EvStationUnknownFailureException() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public EvStationUnknownFailureException(String str, Throwable th) {
            super(str, th, null);
        }

        public /* synthetic */ EvStationUnknownFailureException(String str, Throwable th, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : th);
        }
    }

    /* JADX INFO: compiled from: LoadPoiException.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/geospatial/poi/LoadPoiException$FuelStationBadRequestException;", "Lcom/amazon/geospatial/poi/LoadPoiException;", "message", "", "throwable", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class FuelStationBadRequestException extends LoadPoiException {
        /* JADX WARN: Multi-variable type inference failed */
        public FuelStationBadRequestException() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public FuelStationBadRequestException(String str, Throwable th) {
            super(str, th, null);
        }

        public /* synthetic */ FuelStationBadRequestException(String str, Throwable th, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : th);
        }
    }

    /* JADX INFO: compiled from: LoadPoiException.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/geospatial/poi/LoadPoiException$FuelStationBoundingBoxException;", "Lcom/amazon/geospatial/poi/LoadPoiException;", "message", "", "throwable", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class FuelStationBoundingBoxException extends LoadPoiException {
        /* JADX WARN: Multi-variable type inference failed */
        public FuelStationBoundingBoxException() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public FuelStationBoundingBoxException(String str, Throwable th) {
            super(str, th, null);
        }

        public /* synthetic */ FuelStationBoundingBoxException(String str, Throwable th, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : th);
        }
    }

    /* JADX INFO: compiled from: LoadPoiException.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/geospatial/poi/LoadPoiException$FuelStationNoResultsException;", "Lcom/amazon/geospatial/poi/LoadPoiException;", "message", "", "throwable", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class FuelStationNoResultsException extends LoadPoiException {
        /* JADX WARN: Multi-variable type inference failed */
        public FuelStationNoResultsException() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public FuelStationNoResultsException(String str, Throwable th) {
            super(str, th, null);
        }

        public /* synthetic */ FuelStationNoResultsException(String str, Throwable th, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : th);
        }
    }

    /* JADX INFO: compiled from: LoadPoiException.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/geospatial/poi/LoadPoiException$FuelStationUnknownFailureException;", "Lcom/amazon/geospatial/poi/LoadPoiException;", "message", "", "throwable", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class FuelStationUnknownFailureException extends LoadPoiException {
        /* JADX WARN: Multi-variable type inference failed */
        public FuelStationUnknownFailureException() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public FuelStationUnknownFailureException(String str, Throwable th) {
            super(str, th, null);
        }

        public /* synthetic */ FuelStationUnknownFailureException(String str, Throwable th, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : th);
        }
    }

    /* JADX INFO: compiled from: LoadPoiException.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/geospatial/poi/LoadPoiException$FuelStationUnrecognizedVinException;", "Lcom/amazon/geospatial/poi/LoadPoiException;", "message", "", "throwable", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class FuelStationUnrecognizedVinException extends LoadPoiException {
        /* JADX WARN: Multi-variable type inference failed */
        public FuelStationUnrecognizedVinException() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public FuelStationUnrecognizedVinException(String str, Throwable th) {
            super(str, th, null);
        }

        public /* synthetic */ FuelStationUnrecognizedVinException(String str, Throwable th, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : th);
        }
    }

    /* JADX INFO: compiled from: LoadPoiException.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/geospatial/poi/LoadPoiException$FuelStationVinMissingException;", "Lcom/amazon/geospatial/poi/LoadPoiException;", "message", "", "throwable", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class FuelStationVinMissingException extends LoadPoiException {
        /* JADX WARN: Multi-variable type inference failed */
        public FuelStationVinMissingException() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public FuelStationVinMissingException(String str, Throwable th) {
            super(str, th, null);
        }

        public /* synthetic */ FuelStationVinMissingException(String str, Throwable th, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : th);
        }
    }

    private LoadPoiException(String str, Throwable th) {
        super(str, th);
    }

    public /* synthetic */ LoadPoiException(String str, Throwable th, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, th);
    }
}
