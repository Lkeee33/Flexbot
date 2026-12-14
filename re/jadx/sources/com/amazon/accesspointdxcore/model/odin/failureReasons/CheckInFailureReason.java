package com.amazon.accesspointdxcore.model.odin.failureReasons;

import com.amazon.accesspointdxcore.model.odin.enums.CheckInFailureReasonCode;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;

/* JADX INFO: loaded from: classes22.dex */
public class CheckInFailureReason extends OdinFailureReason {
    private CheckInFailureReasonCode failureReasonCode;

    public static abstract class CheckInFailureReasonBuilder<C extends CheckInFailureReason, B extends CheckInFailureReasonBuilder<C, B>> extends OdinFailureReason.OdinFailureReasonBuilder<C, B> {
        private CheckInFailureReasonCode failureReasonCode;

        @Override // com.amazon.accesspointdxcore.model.odin.failureReasons.OdinFailureReason.OdinFailureReasonBuilder
        public abstract C build();

        public B failureReasonCode(CheckInFailureReasonCode checkInFailureReasonCode) {
            if (checkInFailureReasonCode == null) {
                throw new NullPointerException("failureReasonCode is marked non-null but is null");
            }
            this.failureReasonCode = checkInFailureReasonCode;
            return (B) self();
        }

        @Override // com.amazon.accesspointdxcore.model.odin.failureReasons.OdinFailureReason.OdinFailureReasonBuilder
        public abstract B self();

        @Override // com.amazon.accesspointdxcore.model.odin.failureReasons.OdinFailureReason.OdinFailureReasonBuilder
        public String toString() {
            return "CheckInFailureReason.CheckInFailureReasonBuilder(super=" + super.toString() + ", failureReasonCode=" + this.failureReasonCode + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    public static final class CheckInFailureReasonBuilderImpl extends CheckInFailureReasonBuilder<CheckInFailureReason, CheckInFailureReasonBuilderImpl> {
        private CheckInFailureReasonBuilderImpl() {
        }

        public /* synthetic */ CheckInFailureReasonBuilderImpl(int i2) {
            this();
        }

        @Override // com.amazon.accesspointdxcore.model.odin.failureReasons.CheckInFailureReason.CheckInFailureReasonBuilder, com.amazon.accesspointdxcore.model.odin.failureReasons.OdinFailureReason.OdinFailureReasonBuilder
        public CheckInFailureReason build() {
            return new CheckInFailureReason(this);
        }

        @Override // com.amazon.accesspointdxcore.model.odin.failureReasons.CheckInFailureReason.CheckInFailureReasonBuilder, com.amazon.accesspointdxcore.model.odin.failureReasons.OdinFailureReason.OdinFailureReasonBuilder
        public CheckInFailureReasonBuilderImpl self() {
            return this;
        }
    }

    public CheckInFailureReason(CheckInFailureReasonBuilder<?, ?> checkInFailureReasonBuilder) {
        super(checkInFailureReasonBuilder);
        CheckInFailureReasonCode checkInFailureReasonCode = ((CheckInFailureReasonBuilder) checkInFailureReasonBuilder).failureReasonCode;
        this.failureReasonCode = checkInFailureReasonCode;
        if (checkInFailureReasonCode == null) {
            throw new NullPointerException("failureReasonCode is marked non-null but is null");
        }
    }

    public static CheckInFailureReasonBuilder<?, ?> builder() {
        return new CheckInFailureReasonBuilderImpl(0);
    }

    public CheckInFailureReasonCode getFailureReasonCode() {
        return this.failureReasonCode;
    }
}
