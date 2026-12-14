package com.amazon.accesspointdxcore.model.odin.failureReasons;

import com.amazon.accesspointdxcore.model.odin.enums.DisconnectFailureReasonCode;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;

/* JADX INFO: loaded from: classes22.dex */
public class DisconnectFailureReason extends OdinFailureReason {
    private DisconnectFailureReasonCode failureReasonCode;

    public static abstract class DisconnectFailureReasonBuilder<C extends DisconnectFailureReason, B extends DisconnectFailureReasonBuilder<C, B>> extends OdinFailureReason.OdinFailureReasonBuilder<C, B> {
        private DisconnectFailureReasonCode failureReasonCode;

        @Override // com.amazon.accesspointdxcore.model.odin.failureReasons.OdinFailureReason.OdinFailureReasonBuilder
        public abstract C build();

        public B failureReasonCode(DisconnectFailureReasonCode disconnectFailureReasonCode) {
            if (disconnectFailureReasonCode == null) {
                throw new NullPointerException("failureReasonCode is marked non-null but is null");
            }
            this.failureReasonCode = disconnectFailureReasonCode;
            return (B) self();
        }

        @Override // com.amazon.accesspointdxcore.model.odin.failureReasons.OdinFailureReason.OdinFailureReasonBuilder
        public abstract B self();

        @Override // com.amazon.accesspointdxcore.model.odin.failureReasons.OdinFailureReason.OdinFailureReasonBuilder
        public String toString() {
            return "DisconnectFailureReason.DisconnectFailureReasonBuilder(super=" + super.toString() + ", failureReasonCode=" + this.failureReasonCode + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    public static final class DisconnectFailureReasonBuilderImpl extends DisconnectFailureReasonBuilder<DisconnectFailureReason, DisconnectFailureReasonBuilderImpl> {
        private DisconnectFailureReasonBuilderImpl() {
        }

        public /* synthetic */ DisconnectFailureReasonBuilderImpl(int i2) {
            this();
        }

        @Override // com.amazon.accesspointdxcore.model.odin.failureReasons.DisconnectFailureReason.DisconnectFailureReasonBuilder, com.amazon.accesspointdxcore.model.odin.failureReasons.OdinFailureReason.OdinFailureReasonBuilder
        public DisconnectFailureReason build() {
            return new DisconnectFailureReason(this);
        }

        @Override // com.amazon.accesspointdxcore.model.odin.failureReasons.DisconnectFailureReason.DisconnectFailureReasonBuilder, com.amazon.accesspointdxcore.model.odin.failureReasons.OdinFailureReason.OdinFailureReasonBuilder
        public DisconnectFailureReasonBuilderImpl self() {
            return this;
        }
    }

    public DisconnectFailureReason(DisconnectFailureReasonBuilder<?, ?> disconnectFailureReasonBuilder) {
        super(disconnectFailureReasonBuilder);
        DisconnectFailureReasonCode disconnectFailureReasonCode = ((DisconnectFailureReasonBuilder) disconnectFailureReasonBuilder).failureReasonCode;
        this.failureReasonCode = disconnectFailureReasonCode;
        if (disconnectFailureReasonCode == null) {
            throw new NullPointerException("failureReasonCode is marked non-null but is null");
        }
    }

    public static DisconnectFailureReasonBuilder<?, ?> builder() {
        return new DisconnectFailureReasonBuilderImpl(0);
    }

    public DisconnectFailureReasonCode getFailureReasonCode() {
        return this.failureReasonCode;
    }
}
