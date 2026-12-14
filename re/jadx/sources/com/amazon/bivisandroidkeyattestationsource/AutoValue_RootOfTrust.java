package com.amazon.bivisandroidkeyattestationsource;

import a.C0742g$$ExternalSyntheticOutline0;
import androidx.core.app.AppLaunchChecker$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.business.localrushretail.LocalRushRetailHelper;
import com.google.protobuf.ByteString;
import java.util.Optional;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes23.dex */
final class AutoValue_RootOfTrust extends RootOfTrust {
    private final boolean deviceLocked;
    private final Optional<ByteString> verifiedBootHash;
    private final ByteString verifiedBootKey;
    private final RootOfTrust.VerifiedBootState verifiedBootState;

    public static final class Builder extends RootOfTrust.Builder {
        private boolean deviceLocked;
        private byte set$0;
        private Optional<ByteString> verifiedBootHash = Optional.empty();
        private ByteString verifiedBootKey;
        private RootOfTrust.VerifiedBootState verifiedBootState;

        @Override // com.amazon.bivisandroidkeyattestationsource.RootOfTrust.Builder
        public RootOfTrust build() {
            ByteString byteString;
            RootOfTrust.VerifiedBootState verifiedBootState;
            if (this.set$0 == 1 && (byteString = this.verifiedBootKey) != null && (verifiedBootState = this.verifiedBootState) != null) {
                return new AutoValue_RootOfTrust(byteString, this.deviceLocked, verifiedBootState, this.verifiedBootHash, 0);
            }
            StringBuilder sb = new StringBuilder();
            if (this.verifiedBootKey == null) {
                sb.append(" verifiedBootKey");
            }
            if ((1 & this.set$0) == 0) {
                sb.append(" deviceLocked");
            }
            if (this.verifiedBootState == null) {
                sb.append(" verifiedBootState");
            }
            throw new IllegalStateException("Missing required properties:".concat(String.valueOf(sb)));
        }

        @Override // com.amazon.bivisandroidkeyattestationsource.RootOfTrust.Builder
        public RootOfTrust.Builder setDeviceLocked(boolean z2) {
            this.deviceLocked = z2;
            this.set$0 = (byte) (this.set$0 | 1);
            return this;
        }

        @Override // com.amazon.bivisandroidkeyattestationsource.RootOfTrust.Builder
        public RootOfTrust.Builder setVerifiedBootHash(ByteString byteString) {
            this.verifiedBootHash = Optional.of(byteString);
            return this;
        }

        @Override // com.amazon.bivisandroidkeyattestationsource.RootOfTrust.Builder
        public RootOfTrust.Builder setVerifiedBootKey(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException("Null verifiedBootKey");
            }
            this.verifiedBootKey = byteString;
            return this;
        }

        @Override // com.amazon.bivisandroidkeyattestationsource.RootOfTrust.Builder
        public RootOfTrust.Builder setVerifiedBootState(RootOfTrust.VerifiedBootState verifiedBootState) {
            if (verifiedBootState == null) {
                throw new NullPointerException("Null verifiedBootState");
            }
            this.verifiedBootState = verifiedBootState;
            return this;
        }
    }

    private AutoValue_RootOfTrust(ByteString byteString, boolean z2, RootOfTrust.VerifiedBootState verifiedBootState, Optional<ByteString> optional) {
        this.verifiedBootKey = byteString;
        this.deviceLocked = z2;
        this.verifiedBootState = verifiedBootState;
        this.verifiedBootHash = optional;
    }

    public /* synthetic */ AutoValue_RootOfTrust(ByteString byteString, boolean z2, RootOfTrust.VerifiedBootState verifiedBootState, Optional optional, int i2) {
        this(byteString, z2, verifiedBootState, optional);
    }

    @Override // com.amazon.bivisandroidkeyattestationsource.RootOfTrust
    public boolean deviceLocked() {
        return this.deviceLocked;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof RootOfTrust) {
            RootOfTrust rootOfTrust = (RootOfTrust) obj;
            if (this.verifiedBootKey.equals(rootOfTrust.verifiedBootKey()) && this.deviceLocked == rootOfTrust.deviceLocked() && this.verifiedBootState.equals(rootOfTrust.verifiedBootState()) && this.verifiedBootHash.equals(rootOfTrust.verifiedBootHash())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.verifiedBootHash.hashCode() ^ ((((((this.verifiedBootKey.hashCode() ^ 1000003) * 1000003) ^ (this.deviceLocked ? LocalRushRetailHelper.INTENT_BROADCAST_REQ_CODE : 1237)) * 1000003) ^ this.verifiedBootState.hashCode()) * 1000003);
    }

    public String toString() {
        String strValueOf = String.valueOf(this.verifiedBootKey);
        boolean z2 = this.deviceLocked;
        return C0742g$$ExternalSyntheticOutline0.m(AppLaunchChecker$$ExternalSyntheticOutline0.m("RootOfTrust{verifiedBootKey=", strValueOf, ", deviceLocked=", ", verifiedBootState=", z2), String.valueOf(this.verifiedBootState), ", verifiedBootHash=", String.valueOf(this.verifiedBootHash), VectorFormat.DEFAULT_SUFFIX);
    }

    @Override // com.amazon.bivisandroidkeyattestationsource.RootOfTrust
    public Optional<ByteString> verifiedBootHash() {
        return this.verifiedBootHash;
    }

    @Override // com.amazon.bivisandroidkeyattestationsource.RootOfTrust
    public ByteString verifiedBootKey() {
        return this.verifiedBootKey;
    }

    @Override // com.amazon.bivisandroidkeyattestationsource.RootOfTrust
    public RootOfTrust.VerifiedBootState verifiedBootState() {
        return this.verifiedBootState;
    }
}
