package com.amazon.rabbit.platform.location.integrity;

import androidx.media3.muxer.MuxerUtil$$ExternalSyntheticOutline0;
import com.amazon.location.model.Location;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IntegrityState.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0005\u0017\u0018\u0019\u001a\u001bR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0012\u0010\u000f\u001a\u00020\u0010X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0012\u0010\u0013\u001a\u00020\u0014X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016\u0082\u0001\u0005\u001c\u001d\u001e\u001f ¨\u0006!À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/platform/location/integrity/IntegrityState;", "", "changedAtElapsedMs", "", "getChangedAtElapsedMs", "()J", "cause", "Lcom/amazon/rabbit/platform/location/integrity/IntegrityCause;", "getCause", "()Lcom/amazon/rabbit/platform/location/integrity/IntegrityCause;", "lastLocation", "Lcom/amazon/location/model/Location;", "Lcom/amazon/rabbit/platform/location/integrity/IntegrityLocation;", "getLastLocation", "()Lcom/amazon/location/model/Location;", "severity", "", "getSeverity", "()I", "label", "", "getLabel", "()Ljava/lang/String;", "Unknown", "Healthy", "Suspicious", "OutOfDate", "HighConfidenceFraud", "Lcom/amazon/rabbit/platform/location/integrity/IntegrityState$Healthy;", "Lcom/amazon/rabbit/platform/location/integrity/IntegrityState$HighConfidenceFraud;", "Lcom/amazon/rabbit/platform/location/integrity/IntegrityState$OutOfDate;", "Lcom/amazon/rabbit/platform/location/integrity/IntegrityState$Suspicious;", "Lcom/amazon/rabbit/platform/location/integrity/IntegrityState$Unknown;", "location-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IntegrityState {

    /* JADX INFO: compiled from: IntegrityState.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static IntegrityCause getCause(IntegrityState integrityState) {
            return IntegrityState.super.getCause();
        }

        @Deprecated
        public static Location getLastLocation(IntegrityState integrityState) {
            return IntegrityState.super.getLastLocation();
        }
    }

    /* JADX INFO: compiled from: IntegrityState.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u0016\u0010\u0017\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006HÆ\u0003¢\u0006\u0002\u0010\fJ*\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006HÆ\u0001¢\u0006\u0002\u0010\u0019J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0013HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001e\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006X\u0096\u0004¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\u000fX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u0013X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006 "}, d2 = {"Lcom/amazon/rabbit/platform/location/integrity/IntegrityState$Healthy;", "Lcom/amazon/rabbit/platform/location/integrity/IntegrityState;", "changedAtElapsedMs", "", "lastLocation", "Lcom/amazon/location/model/Location;", "Lcom/amazon/rabbit/platform/location/integrity/IntegrityLocation;", "<init>", "(JLcom/amazon/location/model/Location;)V", "getChangedAtElapsedMs", "()J", "getLastLocation", "()Lcom/amazon/location/model/Location;", "Lcom/amazon/location/model/Location;", "severity", "", "getSeverity", "()I", "label", "", "getLabel", "()Ljava/lang/String;", "component1", "component2", "copy", "(JLcom/amazon/location/model/Location;)Lcom/amazon/rabbit/platform/location/integrity/IntegrityState$Healthy;", "equals", "", "other", "", "hashCode", "toString", "location-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Healthy implements IntegrityState {
        private final long changedAtElapsedMs;
        private final String label;
        private final Location lastLocation;
        private final int severity;

        public Healthy(long j2, Location location) {
            this.changedAtElapsedMs = j2;
            this.lastLocation = location;
            this.label = "Healthy";
        }

        public /* synthetic */ Healthy(long j2, Location location, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(j2, (i2 & 2) != 0 ? null : location);
        }

        public static /* synthetic */ Healthy copy$default(Healthy healthy, long j2, Location location, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                j2 = healthy.changedAtElapsedMs;
            }
            if ((i2 & 2) != 0) {
                location = healthy.lastLocation;
            }
            return healthy.copy(j2, location);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getChangedAtElapsedMs() {
            return this.changedAtElapsedMs;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Location getLastLocation() {
            return this.lastLocation;
        }

        public final Healthy copy(long changedAtElapsedMs, Location lastLocation) {
            return new Healthy(changedAtElapsedMs, lastLocation);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Healthy)) {
                return false;
            }
            Healthy healthy = (Healthy) other;
            return this.changedAtElapsedMs == healthy.changedAtElapsedMs && Intrinsics.areEqual(this.lastLocation, healthy.lastLocation);
        }

        @Override // com.amazon.rabbit.platform.location.integrity.IntegrityState
        public /* bridge */ IntegrityCause getCause() {
            return super.getCause();
        }

        @Override // com.amazon.rabbit.platform.location.integrity.IntegrityState
        public long getChangedAtElapsedMs() {
            return this.changedAtElapsedMs;
        }

        @Override // com.amazon.rabbit.platform.location.integrity.IntegrityState
        public String getLabel() {
            return this.label;
        }

        @Override // com.amazon.rabbit.platform.location.integrity.IntegrityState
        public Location getLastLocation() {
            return this.lastLocation;
        }

        @Override // com.amazon.rabbit.platform.location.integrity.IntegrityState
        public int getSeverity() {
            return this.severity;
        }

        public int hashCode() {
            int iHashCode = Long.hashCode(this.changedAtElapsedMs) * 31;
            Location location = this.lastLocation;
            return iHashCode + (location == null ? 0 : location.hashCode());
        }

        public String toString() {
            return "Healthy(changedAtElapsedMs=" + this.changedAtElapsedMs + ", lastLocation=" + this.lastLocation + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: IntegrityState.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\u0016\u0010\u001c\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\bHÆ\u0003¢\u0006\u0002\u0010\u0010J4\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\bHÆ\u0001¢\u0006\u0002\u0010\u001eJ\u0014\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0083\u0004J\n\u0010#\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010$\u001a\u00020\u0017HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001e\u0010\u0006\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\bX\u0096\u0004¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u0013X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u0017X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006%"}, d2 = {"Lcom/amazon/rabbit/platform/location/integrity/IntegrityState$HighConfidenceFraud;", "Lcom/amazon/rabbit/platform/location/integrity/IntegrityState;", "changedAtElapsedMs", "", "cause", "Lcom/amazon/rabbit/platform/location/integrity/IntegrityCause;", "lastLocation", "Lcom/amazon/location/model/Location;", "Lcom/amazon/rabbit/platform/location/integrity/IntegrityLocation;", "<init>", "(JLcom/amazon/rabbit/platform/location/integrity/IntegrityCause;Lcom/amazon/location/model/Location;)V", "getChangedAtElapsedMs", "()J", "getCause", "()Lcom/amazon/rabbit/platform/location/integrity/IntegrityCause;", "getLastLocation", "()Lcom/amazon/location/model/Location;", "Lcom/amazon/location/model/Location;", "severity", "", "getSeverity", "()I", "label", "", "getLabel", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "(JLcom/amazon/rabbit/platform/location/integrity/IntegrityCause;Lcom/amazon/location/model/Location;)Lcom/amazon/rabbit/platform/location/integrity/IntegrityState$HighConfidenceFraud;", "equals", "", "other", "", "hashCode", "toString", "location-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class HighConfidenceFraud implements IntegrityState {
        private final IntegrityCause cause;
        private final long changedAtElapsedMs;
        private final String label;
        private final Location lastLocation;
        private final int severity;

        public HighConfidenceFraud(long j2, IntegrityCause cause, Location location) {
            Intrinsics.checkNotNullParameter(cause, "cause");
            this.changedAtElapsedMs = j2;
            this.cause = cause;
            this.lastLocation = location;
            this.severity = 3;
            this.label = "HighConfidenceFraud";
        }

        public /* synthetic */ HighConfidenceFraud(long j2, IntegrityCause integrityCause, Location location, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(j2, integrityCause, (i2 & 4) != 0 ? null : location);
        }

        public static /* synthetic */ HighConfidenceFraud copy$default(HighConfidenceFraud highConfidenceFraud, long j2, IntegrityCause integrityCause, Location location, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                j2 = highConfidenceFraud.changedAtElapsedMs;
            }
            if ((i2 & 2) != 0) {
                integrityCause = highConfidenceFraud.cause;
            }
            if ((i2 & 4) != 0) {
                location = highConfidenceFraud.lastLocation;
            }
            return highConfidenceFraud.copy(j2, integrityCause, location);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getChangedAtElapsedMs() {
            return this.changedAtElapsedMs;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final IntegrityCause getCause() {
            return this.cause;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Location getLastLocation() {
            return this.lastLocation;
        }

        public final HighConfidenceFraud copy(long changedAtElapsedMs, IntegrityCause cause, Location lastLocation) {
            Intrinsics.checkNotNullParameter(cause, "cause");
            return new HighConfidenceFraud(changedAtElapsedMs, cause, lastLocation);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HighConfidenceFraud)) {
                return false;
            }
            HighConfidenceFraud highConfidenceFraud = (HighConfidenceFraud) other;
            return this.changedAtElapsedMs == highConfidenceFraud.changedAtElapsedMs && this.cause == highConfidenceFraud.cause && Intrinsics.areEqual(this.lastLocation, highConfidenceFraud.lastLocation);
        }

        @Override // com.amazon.rabbit.platform.location.integrity.IntegrityState
        public IntegrityCause getCause() {
            return this.cause;
        }

        @Override // com.amazon.rabbit.platform.location.integrity.IntegrityState
        public long getChangedAtElapsedMs() {
            return this.changedAtElapsedMs;
        }

        @Override // com.amazon.rabbit.platform.location.integrity.IntegrityState
        public String getLabel() {
            return this.label;
        }

        @Override // com.amazon.rabbit.platform.location.integrity.IntegrityState
        public Location getLastLocation() {
            return this.lastLocation;
        }

        @Override // com.amazon.rabbit.platform.location.integrity.IntegrityState
        public int getSeverity() {
            return this.severity;
        }

        public int hashCode() {
            int iHashCode = (this.cause.hashCode() + (Long.hashCode(this.changedAtElapsedMs) * 31)) * 31;
            Location location = this.lastLocation;
            return iHashCode + (location == null ? 0 : location.hashCode());
        }

        public String toString() {
            return "HighConfidenceFraud(changedAtElapsedMs=" + this.changedAtElapsedMs + ", cause=" + this.cause + ", lastLocation=" + this.lastLocation + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: IntegrityState.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u0016\u0010\u0017\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006HÆ\u0003¢\u0006\u0002\u0010\fJ*\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006HÆ\u0001¢\u0006\u0002\u0010\u0019J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0013HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001e\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006X\u0096\u0004¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\u000fX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u0013X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006 "}, d2 = {"Lcom/amazon/rabbit/platform/location/integrity/IntegrityState$OutOfDate;", "Lcom/amazon/rabbit/platform/location/integrity/IntegrityState;", "changedAtElapsedMs", "", "lastLocation", "Lcom/amazon/location/model/Location;", "Lcom/amazon/rabbit/platform/location/integrity/IntegrityLocation;", "<init>", "(JLcom/amazon/location/model/Location;)V", "getChangedAtElapsedMs", "()J", "getLastLocation", "()Lcom/amazon/location/model/Location;", "Lcom/amazon/location/model/Location;", "severity", "", "getSeverity", "()I", "label", "", "getLabel", "()Ljava/lang/String;", "component1", "component2", "copy", "(JLcom/amazon/location/model/Location;)Lcom/amazon/rabbit/platform/location/integrity/IntegrityState$OutOfDate;", "equals", "", "other", "", "hashCode", "toString", "location-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class OutOfDate implements IntegrityState {
        private final long changedAtElapsedMs;
        private final String label;
        private final Location lastLocation;
        private final int severity;

        public OutOfDate(long j2, Location location) {
            this.changedAtElapsedMs = j2;
            this.lastLocation = location;
            this.severity = 2;
            this.label = "OutOfDate";
        }

        public /* synthetic */ OutOfDate(long j2, Location location, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(j2, (i2 & 2) != 0 ? null : location);
        }

        public static /* synthetic */ OutOfDate copy$default(OutOfDate outOfDate, long j2, Location location, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                j2 = outOfDate.changedAtElapsedMs;
            }
            if ((i2 & 2) != 0) {
                location = outOfDate.lastLocation;
            }
            return outOfDate.copy(j2, location);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getChangedAtElapsedMs() {
            return this.changedAtElapsedMs;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Location getLastLocation() {
            return this.lastLocation;
        }

        public final OutOfDate copy(long changedAtElapsedMs, Location lastLocation) {
            return new OutOfDate(changedAtElapsedMs, lastLocation);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OutOfDate)) {
                return false;
            }
            OutOfDate outOfDate = (OutOfDate) other;
            return this.changedAtElapsedMs == outOfDate.changedAtElapsedMs && Intrinsics.areEqual(this.lastLocation, outOfDate.lastLocation);
        }

        @Override // com.amazon.rabbit.platform.location.integrity.IntegrityState
        public /* bridge */ IntegrityCause getCause() {
            return super.getCause();
        }

        @Override // com.amazon.rabbit.platform.location.integrity.IntegrityState
        public long getChangedAtElapsedMs() {
            return this.changedAtElapsedMs;
        }

        @Override // com.amazon.rabbit.platform.location.integrity.IntegrityState
        public String getLabel() {
            return this.label;
        }

        @Override // com.amazon.rabbit.platform.location.integrity.IntegrityState
        public Location getLastLocation() {
            return this.lastLocation;
        }

        @Override // com.amazon.rabbit.platform.location.integrity.IntegrityState
        public int getSeverity() {
            return this.severity;
        }

        public int hashCode() {
            int iHashCode = Long.hashCode(this.changedAtElapsedMs) * 31;
            Location location = this.lastLocation;
            return iHashCode + (location == null ? 0 : location.hashCode());
        }

        public String toString() {
            return "OutOfDate(changedAtElapsedMs=" + this.changedAtElapsedMs + ", lastLocation=" + this.lastLocation + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: IntegrityState.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\u0016\u0010\u001c\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\bHÆ\u0003¢\u0006\u0002\u0010\u0010J4\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\bHÆ\u0001¢\u0006\u0002\u0010\u001eJ\u0014\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0083\u0004J\n\u0010#\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010$\u001a\u00020\u0017HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001e\u0010\u0006\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\bX\u0096\u0004¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u0013X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u0017X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006%"}, d2 = {"Lcom/amazon/rabbit/platform/location/integrity/IntegrityState$Suspicious;", "Lcom/amazon/rabbit/platform/location/integrity/IntegrityState;", "changedAtElapsedMs", "", "cause", "Lcom/amazon/rabbit/platform/location/integrity/IntegrityCause;", "lastLocation", "Lcom/amazon/location/model/Location;", "Lcom/amazon/rabbit/platform/location/integrity/IntegrityLocation;", "<init>", "(JLcom/amazon/rabbit/platform/location/integrity/IntegrityCause;Lcom/amazon/location/model/Location;)V", "getChangedAtElapsedMs", "()J", "getCause", "()Lcom/amazon/rabbit/platform/location/integrity/IntegrityCause;", "getLastLocation", "()Lcom/amazon/location/model/Location;", "Lcom/amazon/location/model/Location;", "severity", "", "getSeverity", "()I", "label", "", "getLabel", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "(JLcom/amazon/rabbit/platform/location/integrity/IntegrityCause;Lcom/amazon/location/model/Location;)Lcom/amazon/rabbit/platform/location/integrity/IntegrityState$Suspicious;", "equals", "", "other", "", "hashCode", "toString", "location-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Suspicious implements IntegrityState {
        private final IntegrityCause cause;
        private final long changedAtElapsedMs;
        private final String label;
        private final Location lastLocation;
        private final int severity;

        public Suspicious(long j2, IntegrityCause cause, Location location) {
            Intrinsics.checkNotNullParameter(cause, "cause");
            this.changedAtElapsedMs = j2;
            this.cause = cause;
            this.lastLocation = location;
            this.severity = 1;
            this.label = "Suspicious";
        }

        public /* synthetic */ Suspicious(long j2, IntegrityCause integrityCause, Location location, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(j2, integrityCause, (i2 & 4) != 0 ? null : location);
        }

        public static /* synthetic */ Suspicious copy$default(Suspicious suspicious, long j2, IntegrityCause integrityCause, Location location, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                j2 = suspicious.changedAtElapsedMs;
            }
            if ((i2 & 2) != 0) {
                integrityCause = suspicious.cause;
            }
            if ((i2 & 4) != 0) {
                location = suspicious.lastLocation;
            }
            return suspicious.copy(j2, integrityCause, location);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getChangedAtElapsedMs() {
            return this.changedAtElapsedMs;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final IntegrityCause getCause() {
            return this.cause;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Location getLastLocation() {
            return this.lastLocation;
        }

        public final Suspicious copy(long changedAtElapsedMs, IntegrityCause cause, Location lastLocation) {
            Intrinsics.checkNotNullParameter(cause, "cause");
            return new Suspicious(changedAtElapsedMs, cause, lastLocation);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Suspicious)) {
                return false;
            }
            Suspicious suspicious = (Suspicious) other;
            return this.changedAtElapsedMs == suspicious.changedAtElapsedMs && this.cause == suspicious.cause && Intrinsics.areEqual(this.lastLocation, suspicious.lastLocation);
        }

        @Override // com.amazon.rabbit.platform.location.integrity.IntegrityState
        public IntegrityCause getCause() {
            return this.cause;
        }

        @Override // com.amazon.rabbit.platform.location.integrity.IntegrityState
        public long getChangedAtElapsedMs() {
            return this.changedAtElapsedMs;
        }

        @Override // com.amazon.rabbit.platform.location.integrity.IntegrityState
        public String getLabel() {
            return this.label;
        }

        @Override // com.amazon.rabbit.platform.location.integrity.IntegrityState
        public Location getLastLocation() {
            return this.lastLocation;
        }

        @Override // com.amazon.rabbit.platform.location.integrity.IntegrityState
        public int getSeverity() {
            return this.severity;
        }

        public int hashCode() {
            int iHashCode = (this.cause.hashCode() + (Long.hashCode(this.changedAtElapsedMs) * 31)) * 31;
            Location location = this.lastLocation;
            return iHashCode + (location == null ? 0 : location.hashCode());
        }

        public String toString() {
            return "Suspicious(changedAtElapsedMs=" + this.changedAtElapsedMs + ", cause=" + this.cause + ", lastLocation=" + this.lastLocation + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: IntegrityState.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\rHÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/platform/location/integrity/IntegrityState$Unknown;", "Lcom/amazon/rabbit/platform/location/integrity/IntegrityState;", "changedAtElapsedMs", "", "<init>", "(J)V", "getChangedAtElapsedMs", "()J", "severity", "", "getSeverity", "()I", "label", "", "getLabel", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "location-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Unknown implements IntegrityState {
        private final long changedAtElapsedMs;
        private final int severity = Integer.MAX_VALUE;
        private final String label = "Unknown";

        public Unknown(long j2) {
            this.changedAtElapsedMs = j2;
        }

        public static /* synthetic */ Unknown copy$default(Unknown unknown, long j2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                j2 = unknown.changedAtElapsedMs;
            }
            return unknown.copy(j2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getChangedAtElapsedMs() {
            return this.changedAtElapsedMs;
        }

        public final Unknown copy(long changedAtElapsedMs) {
            return new Unknown(changedAtElapsedMs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Unknown) && this.changedAtElapsedMs == ((Unknown) other).changedAtElapsedMs;
        }

        @Override // com.amazon.rabbit.platform.location.integrity.IntegrityState
        public /* bridge */ IntegrityCause getCause() {
            return super.getCause();
        }

        @Override // com.amazon.rabbit.platform.location.integrity.IntegrityState
        public long getChangedAtElapsedMs() {
            return this.changedAtElapsedMs;
        }

        @Override // com.amazon.rabbit.platform.location.integrity.IntegrityState
        public String getLabel() {
            return this.label;
        }

        @Override // com.amazon.rabbit.platform.location.integrity.IntegrityState
        public /* bridge */ Location getLastLocation() {
            return super.getLastLocation();
        }

        @Override // com.amazon.rabbit.platform.location.integrity.IntegrityState
        public int getSeverity() {
            return this.severity;
        }

        public int hashCode() {
            return Long.hashCode(this.changedAtElapsedMs);
        }

        public String toString() {
            return MuxerUtil$$ExternalSyntheticOutline0.m(this.changedAtElapsedMs, "Unknown(changedAtElapsedMs=", CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    default IntegrityCause getCause() {
        return null;
    }

    long getChangedAtElapsedMs();

    String getLabel();

    default Location getLastLocation() {
        return null;
    }

    int getSeverity();
}
