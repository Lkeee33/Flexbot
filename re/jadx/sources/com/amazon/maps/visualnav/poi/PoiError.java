package com.amazon.maps.visualnav.poi;

import com.amazon.maps.visualnav.model.R;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PoiError.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\t\n\u000b\f\r\u000eB\u0013\b\u0004\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0006\u000f\u0010\u0011\u0012\u0013\u0014¨\u0006\u0015"}, d2 = {"Lcom/amazon/maps/visualnav/poi/PoiError;", "", "messageResId", "", "<init>", "(Ljava/lang/Integer;)V", "getMessageResId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "NetworkConnectivity", "Unknown", "BadRequest", "LoadFuelStationError", "LoadEvStationError", "UnlockFuelCardError", "Lcom/amazon/maps/visualnav/poi/PoiError$BadRequest;", "Lcom/amazon/maps/visualnav/poi/PoiError$LoadEvStationError;", "Lcom/amazon/maps/visualnav/poi/PoiError$LoadFuelStationError;", "Lcom/amazon/maps/visualnav/poi/PoiError$NetworkConnectivity;", "Lcom/amazon/maps/visualnav/poi/PoiError$Unknown;", "Lcom/amazon/maps/visualnav/poi/PoiError$UnlockFuelCardError;", "VisualNavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class PoiError {
    private final Integer messageResId;

    /* JADX INFO: compiled from: PoiError.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J\u001a\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000bJ\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/amazon/maps/visualnav/poi/PoiError$BadRequest;", "Lcom/amazon/maps/visualnav/poi/PoiError;", "messageResId", "", "<init>", "(Ljava/lang/Integer;)V", "getMessageResId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "copy", "(Ljava/lang/Integer;)Lcom/amazon/maps/visualnav/poi/PoiError$BadRequest;", "equals", "", "other", "", "hashCode", "toString", "", "VisualNavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class BadRequest extends PoiError {
        private final Integer messageResId;

        public BadRequest(Integer num) {
            super(num, null);
            this.messageResId = num;
        }

        public static /* synthetic */ BadRequest copy$default(BadRequest badRequest, Integer num, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                num = badRequest.messageResId;
            }
            return badRequest.copy(num);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Integer getMessageResId() {
            return this.messageResId;
        }

        public final BadRequest copy(Integer messageResId) {
            return new BadRequest(messageResId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof BadRequest) && Intrinsics.areEqual(this.messageResId, ((BadRequest) other).messageResId);
        }

        @Override // com.amazon.maps.visualnav.poi.PoiError
        public Integer getMessageResId() {
            return this.messageResId;
        }

        public int hashCode() {
            Integer num = this.messageResId;
            if (num == null) {
                return 0;
            }
            return num.hashCode();
        }

        public String toString() {
            return "BadRequest(messageResId=" + this.messageResId + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: PoiError.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0006B\u0013\b\u0004\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0001\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/maps/visualnav/poi/PoiError$LoadEvStationError;", "Lcom/amazon/maps/visualnav/poi/PoiError;", "messageResId", "", "<init>", "(Ljava/lang/Integer;)V", "NoResults", "Lcom/amazon/maps/visualnav/poi/PoiError$LoadEvStationError$NoResults;", "VisualNavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static abstract class LoadEvStationError extends PoiError {

        /* JADX INFO: compiled from: PoiError.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/maps/visualnav/poi/PoiError$LoadEvStationError$NoResults;", "Lcom/amazon/maps/visualnav/poi/PoiError$LoadEvStationError;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VisualNavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class NoResults extends LoadEvStationError {
            public static final NoResults INSTANCE = new NoResults();

            private NoResults() {
                super(Integer.valueOf(R.string.poi_error_no_ev_stations_found), null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof NoResults);
            }

            public int hashCode() {
                return 136469817;
            }

            public String toString() {
                return "NoResults";
            }
        }

        private LoadEvStationError(Integer num) {
            super(num, null);
        }

        public /* synthetic */ LoadEvStationError(Integer num, DefaultConstructorMarker defaultConstructorMarker) {
            this(num);
        }
    }

    /* JADX INFO: compiled from: PoiError.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bB\u0013\b\u0004\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\t\n\u000b\f¨\u0006\r"}, d2 = {"Lcom/amazon/maps/visualnav/poi/PoiError$LoadFuelStationError;", "Lcom/amazon/maps/visualnav/poi/PoiError;", "messageResId", "", "<init>", "(Ljava/lang/Integer;)V", "NoResults", "UnrecognizedVin", "VinMissing", "Lcom/amazon/maps/visualnav/poi/PoiError$LoadFuelStationError$NoResults;", "Lcom/amazon/maps/visualnav/poi/PoiError$LoadFuelStationError$UnrecognizedVin;", "Lcom/amazon/maps/visualnav/poi/PoiError$LoadFuelStationError$VinMissing;", "Lcom/amazon/maps/visualnav/poi/PoiError$UnlockFuelCardError$CardNotTiedToVin;", "VisualNavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static abstract class LoadFuelStationError extends PoiError {

        /* JADX INFO: compiled from: PoiError.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/maps/visualnav/poi/PoiError$LoadFuelStationError$NoResults;", "Lcom/amazon/maps/visualnav/poi/PoiError$LoadFuelStationError;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VisualNavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class NoResults extends LoadFuelStationError {
            public static final NoResults INSTANCE = new NoResults();

            private NoResults() {
                super(Integer.valueOf(R.string.poi_error_no_fuel_stations_found), null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof NoResults);
            }

            public int hashCode() {
                return 1085456702;
            }

            public String toString() {
                return "NoResults";
            }
        }

        /* JADX INFO: compiled from: PoiError.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/maps/visualnav/poi/PoiError$LoadFuelStationError$UnrecognizedVin;", "Lcom/amazon/maps/visualnav/poi/PoiError$LoadFuelStationError;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VisualNavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class UnrecognizedVin extends LoadFuelStationError {
            public static final UnrecognizedVin INSTANCE = new UnrecognizedVin();

            /* JADX WARN: Multi-variable type inference failed */
            private UnrecognizedVin() {
                super(null, 0 == true ? 1 : 0);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof UnrecognizedVin);
            }

            public int hashCode() {
                return -1586416587;
            }

            public String toString() {
                return "UnrecognizedVin";
            }
        }

        /* JADX INFO: compiled from: PoiError.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/maps/visualnav/poi/PoiError$LoadFuelStationError$VinMissing;", "Lcom/amazon/maps/visualnav/poi/PoiError$LoadFuelStationError;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VisualNavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class VinMissing extends LoadFuelStationError {
            public static final VinMissing INSTANCE = new VinMissing();

            /* JADX WARN: Multi-variable type inference failed */
            private VinMissing() {
                super(null, 0 == true ? 1 : 0);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof VinMissing);
            }

            public int hashCode() {
                return 1412960162;
            }

            public String toString() {
                return "VinMissing";
            }
        }

        private LoadFuelStationError(Integer num) {
            super(num, null);
        }

        public /* synthetic */ LoadFuelStationError(Integer num, DefaultConstructorMarker defaultConstructorMarker) {
            this(num);
        }
    }

    /* JADX INFO: compiled from: PoiError.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/maps/visualnav/poi/PoiError$NetworkConnectivity;", "Lcom/amazon/maps/visualnav/poi/PoiError;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VisualNavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class NetworkConnectivity extends PoiError {
        public static final NetworkConnectivity INSTANCE = new NetworkConnectivity();

        private NetworkConnectivity() {
            super(Integer.valueOf(R.string.poi_error_network_connectivity), null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof NetworkConnectivity);
        }

        public int hashCode() {
            return -187595362;
        }

        public String toString() {
            return "NetworkConnectivity";
        }
    }

    /* JADX INFO: compiled from: PoiError.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J\u001a\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000bJ\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/amazon/maps/visualnav/poi/PoiError$Unknown;", "Lcom/amazon/maps/visualnav/poi/PoiError;", "messageResId", "", "<init>", "(Ljava/lang/Integer;)V", "getMessageResId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "copy", "(Ljava/lang/Integer;)Lcom/amazon/maps/visualnav/poi/PoiError$Unknown;", "equals", "", "other", "", "hashCode", "toString", "", "VisualNavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Unknown extends PoiError {
        private final Integer messageResId;

        public Unknown(Integer num) {
            super(num, null);
            this.messageResId = num;
        }

        public static /* synthetic */ Unknown copy$default(Unknown unknown, Integer num, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                num = unknown.messageResId;
            }
            return unknown.copy(num);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Integer getMessageResId() {
            return this.messageResId;
        }

        public final Unknown copy(Integer messageResId) {
            return new Unknown(messageResId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Unknown) && Intrinsics.areEqual(this.messageResId, ((Unknown) other).messageResId);
        }

        @Override // com.amazon.maps.visualnav.poi.PoiError
        public Integer getMessageResId() {
            return this.messageResId;
        }

        public int hashCode() {
            Integer num = this.messageResId;
            if (num == null) {
                return 0;
            }
            return num.hashCode();
        }

        public String toString() {
            return "Unknown(messageResId=" + this.messageResId + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: PoiError.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b6\u0018\u00002\u00020\u0001:\u0001\u0006B\u0013\b\u0004\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/amazon/maps/visualnav/poi/PoiError$UnlockFuelCardError;", "Lcom/amazon/maps/visualnav/poi/PoiError;", "messageResId", "", "<init>", "(Ljava/lang/Integer;)V", "CardNotTiedToVin", "VisualNavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static abstract class UnlockFuelCardError extends PoiError {

        /* JADX INFO: compiled from: PoiError.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/maps/visualnav/poi/PoiError$UnlockFuelCardError$CardNotTiedToVin;", "Lcom/amazon/maps/visualnav/poi/PoiError$LoadFuelStationError;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VisualNavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class CardNotTiedToVin extends LoadFuelStationError {
            public static final CardNotTiedToVin INSTANCE = new CardNotTiedToVin();

            private CardNotTiedToVin() {
                super(Integer.valueOf(R.string.poi_error_vin_not_tied_to_vehicle), null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof CardNotTiedToVin);
            }

            public int hashCode() {
                return -2130124928;
            }

            public String toString() {
                return "CardNotTiedToVin";
            }
        }

        private UnlockFuelCardError(Integer num) {
            super(num, null);
        }

        public /* synthetic */ UnlockFuelCardError(Integer num, DefaultConstructorMarker defaultConstructorMarker) {
            this(num);
        }
    }

    private PoiError(Integer num) {
        this.messageResId = num;
    }

    public /* synthetic */ PoiError(Integer num, DefaultConstructorMarker defaultConstructorMarker) {
        this(num);
    }

    public Integer getMessageResId() {
        return this.messageResId;
    }
}
