package com.amazon.location.interfaces.mock;

import androidx.media3.muxer.MuxerUtil$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocationSystemStatusError.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/location/interfaces/mock/LocationSystemStatusError;", "", "<init>", "()V", "GnssError", "Lcom/amazon/location/interfaces/mock/LocationSystemStatusError$GnssError;", "LocationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class LocationSystemStatusError {

    /* JADX INFO: compiled from: LocationSystemStatusError.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/location/interfaces/mock/LocationSystemStatusError$GnssError;", "Lcom/amazon/location/interfaces/mock/LocationSystemStatusError;", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "", "message", "", "<init>", "(JLjava/lang/String;)V", "getTimestamp", "()J", "getMessage", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "LocationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class GnssError extends LocationSystemStatusError {
        private final String message;
        private final long timestamp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GnssError(long j2, String message) {
            super(null);
            Intrinsics.checkNotNullParameter(message, "message");
            this.timestamp = j2;
            this.message = message;
        }

        public static /* synthetic */ GnssError copy$default(GnssError gnssError, long j2, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                j2 = gnssError.timestamp;
            }
            if ((i2 & 2) != 0) {
                str = gnssError.message;
            }
            return gnssError.copy(j2, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getTimestamp() {
            return this.timestamp;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public final GnssError copy(long timestamp, String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return new GnssError(timestamp, message);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GnssError)) {
                return false;
            }
            GnssError gnssError = (GnssError) other;
            return this.timestamp == gnssError.timestamp && Intrinsics.areEqual(this.message, gnssError.message);
        }

        public final String getMessage() {
            return this.message;
        }

        public final long getTimestamp() {
            return this.timestamp;
        }

        public int hashCode() {
            return this.message.hashCode() + (Long.hashCode(this.timestamp) * 31);
        }

        public String toString() {
            StringBuilder sbM = MuxerUtil$$ExternalSyntheticOutline0.m(this.timestamp, "GnssError(timestamp=", ", message=", this.message);
            sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
            return sbM.toString();
        }
    }

    private LocationSystemStatusError() {
    }

    public /* synthetic */ LocationSystemStatusError(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
