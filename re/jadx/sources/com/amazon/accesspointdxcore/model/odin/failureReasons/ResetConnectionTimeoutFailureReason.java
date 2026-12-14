package com.amazon.accesspointdxcore.model.odin.failureReasons;

import com.amazon.accesspointdxcore.model.odin.enums.ResetConnectionTimeoutFailureReasonCode;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;

/* JADX INFO: loaded from: classes22.dex */
public class ResetConnectionTimeoutFailureReason extends OdinFailureReason {
    private ResetConnectionTimeoutFailureReasonCode failureReasonCode;

    public static abstract class ResetConnectionTimeoutFailureReasonBuilder<C extends ResetConnectionTimeoutFailureReason, B extends ResetConnectionTimeoutFailureReasonBuilder<C, B>> extends OdinFailureReason.OdinFailureReasonBuilder<C, B> {
        private ResetConnectionTimeoutFailureReasonCode failureReasonCode;

        @Override // com.amazon.accesspointdxcore.model.odin.failureReasons.OdinFailureReason.OdinFailureReasonBuilder
        public abstract C build();

        public B failureReasonCode(ResetConnectionTimeoutFailureReasonCode resetConnectionTimeoutFailureReasonCode) {
            if (resetConnectionTimeoutFailureReasonCode == null) {
                throw new NullPointerException("failureReasonCode is marked non-null but is null");
            }
            this.failureReasonCode = resetConnectionTimeoutFailureReasonCode;
            return (B) self();
        }

        @Override // com.amazon.accesspointdxcore.model.odin.failureReasons.OdinFailureReason.OdinFailureReasonBuilder
        public abstract B self();

        @Override // com.amazon.accesspointdxcore.model.odin.failureReasons.OdinFailureReason.OdinFailureReasonBuilder
        public String toString() {
            return "ResetConnectionTimeoutFailureReason.ResetConnectionTimeoutFailureReasonBuilder(super=" + super.toString() + ", failureReasonCode=" + this.failureReasonCode + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    public static final class ResetConnectionTimeoutFailureReasonBuilderImpl extends ResetConnectionTimeoutFailureReasonBuilder<ResetConnectionTimeoutFailureReason, ResetConnectionTimeoutFailureReasonBuilderImpl> {
        private ResetConnectionTimeoutFailureReasonBuilderImpl() {
        }

        public /* synthetic */ ResetConnectionTimeoutFailureReasonBuilderImpl(int i2) {
            this();
        }

        @Override // com.amazon.accesspointdxcore.model.odin.failureReasons.ResetConnectionTimeoutFailureReason.ResetConnectionTimeoutFailureReasonBuilder, com.amazon.accesspointdxcore.model.odin.failureReasons.OdinFailureReason.OdinFailureReasonBuilder
        public ResetConnectionTimeoutFailureReason build() {
            return new ResetConnectionTimeoutFailureReason(this);
        }

        @Override // com.amazon.accesspointdxcore.model.odin.failureReasons.ResetConnectionTimeoutFailureReason.ResetConnectionTimeoutFailureReasonBuilder, com.amazon.accesspointdxcore.model.odin.failureReasons.OdinFailureReason.OdinFailureReasonBuilder
        public ResetConnectionTimeoutFailureReasonBuilderImpl self() {
            return this;
        }
    }

    public ResetConnectionTimeoutFailureReason(ResetConnectionTimeoutFailureReasonBuilder<?, ?> resetConnectionTimeoutFailureReasonBuilder) {
        super(resetConnectionTimeoutFailureReasonBuilder);
        ResetConnectionTimeoutFailureReasonCode resetConnectionTimeoutFailureReasonCode = ((ResetConnectionTimeoutFailureReasonBuilder) resetConnectionTimeoutFailureReasonBuilder).failureReasonCode;
        this.failureReasonCode = resetConnectionTimeoutFailureReasonCode;
        if (resetConnectionTimeoutFailureReasonCode == null) {
            throw new NullPointerException("failureReasonCode is marked non-null but is null");
        }
    }

    public static ResetConnectionTimeoutFailureReasonBuilder<?, ?> builder() {
        return new ResetConnectionTimeoutFailureReasonBuilderImpl(0);
    }

    public ResetConnectionTimeoutFailureReasonCode getFailureReasonCode() {
        return this.failureReasonCode;
    }
}
