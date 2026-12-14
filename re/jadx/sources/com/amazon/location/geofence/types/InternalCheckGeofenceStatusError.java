package com.amazon.location.geofence.types;

import com.amazon.location.model.geofence.CheckGeofenceStatusError;
import com.amazon.location.utils.LocationStatusError;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InternalCheckGeofenceStatusError.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\b\u001a\u00020\tH\u0000¢\u0006\u0002\b\nj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\f"}, d2 = {"Lcom/amazon/location/geofence/types/InternalCheckGeofenceStatusError;", "", "<init>", "(Ljava/lang/String;I)V", "NO_GPS", "STALE_GPS", "FUTURE_GPS", "NO_GEOFENCE", "toPublicAPI", "Lcom/amazon/location/model/geofence/CheckGeofenceStatusError;", "toPublicAPI$LocationAndroidSDK_release", "Companion", "LocationAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum InternalCheckGeofenceStatusError {
    NO_GPS,
    STALE_GPS,
    FUTURE_GPS,
    NO_GEOFENCE;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: InternalCheckGeofenceStatusError.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/amazon/location/geofence/types/InternalCheckGeofenceStatusError$Companion;", "", "<init>", "()V", "fromLocationError", "Lcom/amazon/location/geofence/types/InternalCheckGeofenceStatusError;", "error", "Lcom/amazon/location/utils/LocationStatusError;", "fromLocationError$LocationAndroidSDK_release", "LocationAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: InternalCheckGeofenceStatusError.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[LocationStatusError.values().length];
                try {
                    iArr[LocationStatusError.NO_GPS.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[LocationStatusError.STALE_GPS.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[LocationStatusError.FUTURE_GPS.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final InternalCheckGeofenceStatusError fromLocationError$LocationAndroidSDK_release(LocationStatusError error) {
            Intrinsics.checkNotNullParameter(error, "error");
            int i2 = WhenMappings.$EnumSwitchMapping$0[error.ordinal()];
            if (i2 == 1) {
                return InternalCheckGeofenceStatusError.NO_GPS;
            }
            if (i2 == 2) {
                return InternalCheckGeofenceStatusError.STALE_GPS;
            }
            if (i2 == 3) {
                return InternalCheckGeofenceStatusError.FUTURE_GPS;
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: compiled from: InternalCheckGeofenceStatusError.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[InternalCheckGeofenceStatusError.values().length];
            try {
                iArr[InternalCheckGeofenceStatusError.NO_GPS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InternalCheckGeofenceStatusError.STALE_GPS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InternalCheckGeofenceStatusError.FUTURE_GPS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[InternalCheckGeofenceStatusError.NO_GEOFENCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static EnumEntries<InternalCheckGeofenceStatusError> getEntries() {
        return $ENTRIES;
    }

    public final CheckGeofenceStatusError toPublicAPI$LocationAndroidSDK_release() {
        int i2 = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i2 == 1 || i2 == 2 || i2 == 3) {
            return CheckGeofenceStatusError.GPS_ISSUE;
        }
        if (i2 == 4) {
            return CheckGeofenceStatusError.NO_GEOFENCE;
        }
        throw new NoWhenBranchMatchedException();
    }
}
