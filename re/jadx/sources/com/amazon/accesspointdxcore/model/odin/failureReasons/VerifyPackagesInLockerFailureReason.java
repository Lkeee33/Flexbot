package com.amazon.accesspointdxcore.model.odin.failureReasons;

import com.amazon.accesspointdxcore.model.odin.enums.VerifyPackagesInLockerFailureReasonCode;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;

/* JADX INFO: loaded from: classes22.dex */
public class VerifyPackagesInLockerFailureReason extends OdinFailureReason {
    private VerifyPackagesInLockerFailureReasonCode failureReasonCode;

    public static abstract class VerifyPackagesInLockerFailureReasonBuilder<C extends VerifyPackagesInLockerFailureReason, B extends VerifyPackagesInLockerFailureReasonBuilder<C, B>> extends OdinFailureReason.OdinFailureReasonBuilder<C, B> {
        private VerifyPackagesInLockerFailureReasonCode failureReasonCode;

        @Override // com.amazon.accesspointdxcore.model.odin.failureReasons.OdinFailureReason.OdinFailureReasonBuilder
        public abstract C build();

        public B failureReasonCode(VerifyPackagesInLockerFailureReasonCode verifyPackagesInLockerFailureReasonCode) {
            if (verifyPackagesInLockerFailureReasonCode == null) {
                throw new NullPointerException("failureReasonCode is marked non-null but is null");
            }
            this.failureReasonCode = verifyPackagesInLockerFailureReasonCode;
            return (B) self();
        }

        @Override // com.amazon.accesspointdxcore.model.odin.failureReasons.OdinFailureReason.OdinFailureReasonBuilder
        public abstract B self();

        @Override // com.amazon.accesspointdxcore.model.odin.failureReasons.OdinFailureReason.OdinFailureReasonBuilder
        public String toString() {
            return "VerifyPackagesInLockerFailureReason.VerifyPackagesInLockerFailureReasonBuilder(super=" + super.toString() + ", failureReasonCode=" + this.failureReasonCode + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    public static final class VerifyPackagesInLockerFailureReasonBuilderImpl extends VerifyPackagesInLockerFailureReasonBuilder<VerifyPackagesInLockerFailureReason, VerifyPackagesInLockerFailureReasonBuilderImpl> {
        private VerifyPackagesInLockerFailureReasonBuilderImpl() {
        }

        public /* synthetic */ VerifyPackagesInLockerFailureReasonBuilderImpl(int i2) {
            this();
        }

        @Override // com.amazon.accesspointdxcore.model.odin.failureReasons.VerifyPackagesInLockerFailureReason.VerifyPackagesInLockerFailureReasonBuilder, com.amazon.accesspointdxcore.model.odin.failureReasons.OdinFailureReason.OdinFailureReasonBuilder
        public VerifyPackagesInLockerFailureReason build() {
            return new VerifyPackagesInLockerFailureReason(this);
        }

        @Override // com.amazon.accesspointdxcore.model.odin.failureReasons.VerifyPackagesInLockerFailureReason.VerifyPackagesInLockerFailureReasonBuilder, com.amazon.accesspointdxcore.model.odin.failureReasons.OdinFailureReason.OdinFailureReasonBuilder
        public VerifyPackagesInLockerFailureReasonBuilderImpl self() {
            return this;
        }
    }

    public VerifyPackagesInLockerFailureReason(VerifyPackagesInLockerFailureReasonBuilder<?, ?> verifyPackagesInLockerFailureReasonBuilder) {
        super(verifyPackagesInLockerFailureReasonBuilder);
        VerifyPackagesInLockerFailureReasonCode verifyPackagesInLockerFailureReasonCode = ((VerifyPackagesInLockerFailureReasonBuilder) verifyPackagesInLockerFailureReasonBuilder).failureReasonCode;
        this.failureReasonCode = verifyPackagesInLockerFailureReasonCode;
        if (verifyPackagesInLockerFailureReasonCode == null) {
            throw new NullPointerException("failureReasonCode is marked non-null but is null");
        }
    }

    public static VerifyPackagesInLockerFailureReasonBuilder<?, ?> builder() {
        return new VerifyPackagesInLockerFailureReasonBuilderImpl(0);
    }

    public VerifyPackagesInLockerFailureReasonCode getFailureReasonCode() {
        return this.failureReasonCode;
    }
}
