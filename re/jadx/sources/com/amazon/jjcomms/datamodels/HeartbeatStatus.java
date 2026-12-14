package com.amazon.jjcomms.datamodels;

import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import androidx.media3.muxer.MuxerUtil$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: States.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/jjcomms/datamodels/HeartbeatStatus;", "", "<init>", "()V", "Healthy", "Failed", "Inactive", "Lcom/amazon/jjcomms/datamodels/HeartbeatStatus$Failed;", "Lcom/amazon/jjcomms/datamodels/HeartbeatStatus$Healthy;", "Lcom/amazon/jjcomms/datamodels/HeartbeatStatus$Inactive;", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class HeartbeatStatus {

    /* JADX INFO: compiled from: States.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/jjcomms/datamodels/HeartbeatStatus$Failed;", "Lcom/amazon/jjcomms/datamodels/HeartbeatStatus;", "consecutiveFailures", "", "<init>", "(I)V", "getConsecutiveFailures", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Failed extends HeartbeatStatus {
        private final int consecutiveFailures;

        public Failed(int i2) {
            super(null);
            this.consecutiveFailures = i2;
        }

        public static /* synthetic */ Failed copy$default(Failed failed, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = failed.consecutiveFailures;
            }
            return failed.copy(i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getConsecutiveFailures() {
            return this.consecutiveFailures;
        }

        public final Failed copy(int consecutiveFailures) {
            return new Failed(consecutiveFailures);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Failed) && this.consecutiveFailures == ((Failed) other).consecutiveFailures;
        }

        public final int getConsecutiveFailures() {
            return this.consecutiveFailures;
        }

        public int hashCode() {
            return Integer.hashCode(this.consecutiveFailures);
        }

        public String toString() {
            return Transition$$ExternalSyntheticLambda2.m(this.consecutiveFailures, "Failed(consecutiveFailures=", CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: States.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/jjcomms/datamodels/HeartbeatStatus$Healthy;", "Lcom/amazon/jjcomms/datamodels/HeartbeatStatus;", "rtt", "", "<init>", "(J)V", "getRtt", "()J", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Healthy extends HeartbeatStatus {
        private final long rtt;

        public Healthy(long j2) {
            super(null);
            this.rtt = j2;
        }

        public static /* synthetic */ Healthy copy$default(Healthy healthy, long j2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                j2 = healthy.rtt;
            }
            return healthy.copy(j2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getRtt() {
            return this.rtt;
        }

        public final Healthy copy(long rtt) {
            return new Healthy(rtt);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Healthy) && this.rtt == ((Healthy) other).rtt;
        }

        public final long getRtt() {
            return this.rtt;
        }

        public int hashCode() {
            return Long.hashCode(this.rtt);
        }

        public String toString() {
            return MuxerUtil$$ExternalSyntheticOutline0.m(this.rtt, "Healthy(rtt=", CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: States.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/amazon/jjcomms/datamodels/HeartbeatStatus$Inactive;", "Lcom/amazon/jjcomms/datamodels/HeartbeatStatus;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Inactive extends HeartbeatStatus {
        public static final Inactive INSTANCE = new Inactive();

        private Inactive() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Inactive);
        }

        public int hashCode() {
            return -1660993407;
        }

        public String toString() {
            return "Inactive";
        }
    }

    private HeartbeatStatus() {
    }

    public /* synthetic */ HeartbeatStatus(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
