package com.amazon.accesspointdxcore.model.odin.failureReasons;

import com.amazon.accesspointdxcore.model.odin.enums.CheckOutFailureReasonCode;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;

/* JADX INFO: loaded from: classes22.dex */
public class CheckOutFailureReason extends OdinFailureReason {
    private CheckOutFailureReasonCode failureReasonCode;

    public static abstract class CheckOutFailureReasonBuilder<C extends CheckOutFailureReason, B extends CheckOutFailureReasonBuilder<C, B>> extends OdinFailureReason.OdinFailureReasonBuilder<C, B> {
        private CheckOutFailureReasonCode failureReasonCode;

        @Override // com.amazon.accesspointdxcore.model.odin.failureReasons.OdinFailureReason.OdinFailureReasonBuilder
        public abstract C build();

        public B failureReasonCode(CheckOutFailureReasonCode checkOutFailureReasonCode) {
            if (checkOutFailureReasonCode == null) {
                throw new NullPointerException("failureReasonCode is marked non-null but is null");
            }
            this.failureReasonCode = checkOutFailureReasonCode;
            return (B) self();
        }

        @Override // com.amazon.accesspointdxcore.model.odin.failureReasons.OdinFailureReason.OdinFailureReasonBuilder
        public abstract B self();

        @Override // com.amazon.accesspointdxcore.model.odin.failureReasons.OdinFailureReason.OdinFailureReasonBuilder
        public String toString() {
            return "CheckOutFailureReason.CheckOutFailureReasonBuilder(super=" + super.toString() + ", failureReasonCode=" + this.failureReasonCode + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    public static final class CheckOutFailureReasonBuilderImpl extends CheckOutFailureReasonBuilder<CheckOutFailureReason, CheckOutFailureReasonBuilderImpl> {
        private CheckOutFailureReasonBuilderImpl() {
        }

        public /* synthetic */ CheckOutFailureReasonBuilderImpl(int i2) {
            this();
        }

        @Override // com.amazon.accesspointdxcore.model.odin.failureReasons.CheckOutFailureReason.CheckOutFailureReasonBuilder, com.amazon.accesspointdxcore.model.odin.failureReasons.OdinFailureReason.OdinFailureReasonBuilder
        public CheckOutFailureReason build() {
            return new CheckOutFailureReason(this);
        }

        @Override // com.amazon.accesspointdxcore.model.odin.failureReasons.CheckOutFailureReason.CheckOutFailureReasonBuilder, com.amazon.accesspointdxcore.model.odin.failureReasons.OdinFailureReason.OdinFailureReasonBuilder
        public CheckOutFailureReasonBuilderImpl self() {
            return this;
        }
    }

    public CheckOutFailureReason(CheckOutFailureReasonBuilder<?, ?> checkOutFailureReasonBuilder) {
        super(checkOutFailureReasonBuilder);
        CheckOutFailureReasonCode checkOutFailureReasonCode = ((CheckOutFailureReasonBuilder) checkOutFailureReasonBuilder).failureReasonCode;
        this.failureReasonCode = checkOutFailureReasonCode;
        if (checkOutFailureReasonCode == null) {
            throw new NullPointerException("failureReasonCode is marked non-null but is null");
        }
    }

    public static CheckOutFailureReasonBuilder<?, ?> builder() {
        return new CheckOutFailureReasonBuilderImpl(0);
    }

    public CheckOutFailureReasonCode getFailureReasonCode() {
        return this.failureReasonCode;
    }
}
