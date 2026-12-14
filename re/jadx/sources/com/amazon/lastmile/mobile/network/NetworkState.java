package com.amazon.lastmile.mobile.network;

import com.amazon.lastmile.mobile.common.Confidence;
import com.amazon.lastmile.mobile.time.TimeProvider;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NetworkState.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0006\u0007R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0002\b\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/network/NetworkState;", "", "updateTime", "Lcom/amazon/lastmile/mobile/time/TimeProvider$InstantWithConfidence;", "getUpdateTime", "()Lcom/amazon/lastmile/mobile/time/TimeProvider$InstantWithConfidence;", "Unavailable", "Available", "Lcom/amazon/lastmile/mobile/network/NetworkState$Available;", "Lcom/amazon/lastmile/mobile/network/NetworkState$Unavailable;", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface NetworkState {

    /* JADX INFO: compiled from: NetworkState.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/lastmile/mobile/network/NetworkState$Available;", "Lcom/amazon/lastmile/mobile/network/NetworkState;", "networkType", "Lcom/amazon/lastmile/mobile/network/NetworkType;", "updateTime", "Lcom/amazon/lastmile/mobile/time/TimeProvider$InstantWithConfidence;", "<init>", "(Lcom/amazon/lastmile/mobile/network/NetworkType;Lcom/amazon/lastmile/mobile/time/TimeProvider$InstantWithConfidence;)V", "getNetworkType", "()Lcom/amazon/lastmile/mobile/network/NetworkType;", "getUpdateTime", "()Lcom/amazon/lastmile/mobile/time/TimeProvider$InstantWithConfidence;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Available implements NetworkState {
        private final NetworkType networkType;
        private final TimeProvider.InstantWithConfidence updateTime;

        public Available(NetworkType networkType, TimeProvider.InstantWithConfidence updateTime) {
            Intrinsics.checkNotNullParameter(networkType, "networkType");
            Intrinsics.checkNotNullParameter(updateTime, "updateTime");
            this.networkType = networkType;
            this.updateTime = updateTime;
        }

        public static /* synthetic */ Available copy$default(Available available, NetworkType networkType, TimeProvider.InstantWithConfidence instantWithConfidence, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                networkType = available.networkType;
            }
            if ((i2 & 2) != 0) {
                instantWithConfidence = available.updateTime;
            }
            return available.copy(networkType, instantWithConfidence);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final NetworkType getNetworkType() {
            return this.networkType;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TimeProvider.InstantWithConfidence getUpdateTime() {
            return this.updateTime;
        }

        public final Available copy(NetworkType networkType, TimeProvider.InstantWithConfidence updateTime) {
            Intrinsics.checkNotNullParameter(networkType, "networkType");
            Intrinsics.checkNotNullParameter(updateTime, "updateTime");
            return new Available(networkType, updateTime);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Available)) {
                return false;
            }
            Available available = (Available) other;
            return Intrinsics.areEqual(this.networkType, available.networkType) && Intrinsics.areEqual(this.updateTime, available.updateTime);
        }

        public final NetworkType getNetworkType() {
            return this.networkType;
        }

        @Override // com.amazon.lastmile.mobile.network.NetworkState
        public TimeProvider.InstantWithConfidence getUpdateTime() {
            return this.updateTime;
        }

        public int hashCode() {
            return this.updateTime.hashCode() + (this.networkType.hashCode() * 31);
        }

        public String toString() {
            return "Available(networkType=" + this.networkType + ", updateTime=" + this.updateTime + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: NetworkState.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/lastmile/mobile/network/NetworkState$Unavailable;", "Lcom/amazon/lastmile/mobile/network/NetworkState;", "confidence", "Lcom/amazon/lastmile/mobile/common/Confidence;", "updateTime", "Lcom/amazon/lastmile/mobile/time/TimeProvider$InstantWithConfidence;", "<init>", "(Lcom/amazon/lastmile/mobile/common/Confidence;Lcom/amazon/lastmile/mobile/time/TimeProvider$InstantWithConfidence;)V", "getConfidence", "()Lcom/amazon/lastmile/mobile/common/Confidence;", "getUpdateTime", "()Lcom/amazon/lastmile/mobile/time/TimeProvider$InstantWithConfidence;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Unavailable implements NetworkState {
        private final Confidence confidence;
        private final TimeProvider.InstantWithConfidence updateTime;

        public Unavailable(Confidence confidence, TimeProvider.InstantWithConfidence updateTime) {
            Intrinsics.checkNotNullParameter(confidence, "confidence");
            Intrinsics.checkNotNullParameter(updateTime, "updateTime");
            this.confidence = confidence;
            this.updateTime = updateTime;
        }

        public static /* synthetic */ Unavailable copy$default(Unavailable unavailable, Confidence confidence, TimeProvider.InstantWithConfidence instantWithConfidence, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                confidence = unavailable.confidence;
            }
            if ((i2 & 2) != 0) {
                instantWithConfidence = unavailable.updateTime;
            }
            return unavailable.copy(confidence, instantWithConfidence);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Confidence getConfidence() {
            return this.confidence;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TimeProvider.InstantWithConfidence getUpdateTime() {
            return this.updateTime;
        }

        public final Unavailable copy(Confidence confidence, TimeProvider.InstantWithConfidence updateTime) {
            Intrinsics.checkNotNullParameter(confidence, "confidence");
            Intrinsics.checkNotNullParameter(updateTime, "updateTime");
            return new Unavailable(confidence, updateTime);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Unavailable)) {
                return false;
            }
            Unavailable unavailable = (Unavailable) other;
            return this.confidence == unavailable.confidence && Intrinsics.areEqual(this.updateTime, unavailable.updateTime);
        }

        public final Confidence getConfidence() {
            return this.confidence;
        }

        @Override // com.amazon.lastmile.mobile.network.NetworkState
        public TimeProvider.InstantWithConfidence getUpdateTime() {
            return this.updateTime;
        }

        public int hashCode() {
            return this.updateTime.hashCode() + (this.confidence.hashCode() * 31);
        }

        public String toString() {
            return "Unavailable(confidence=" + this.confidence + ", updateTime=" + this.updateTime + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    TimeProvider.InstantWithConfidence getUpdateTime();
}
