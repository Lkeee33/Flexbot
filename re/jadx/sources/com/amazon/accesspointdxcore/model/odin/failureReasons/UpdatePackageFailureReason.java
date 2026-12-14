package com.amazon.accesspointdxcore.model.odin.failureReasons;

import com.amazon.accesspointdxcore.model.odin.enums.UpdatePackageFailureReasonCode;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;

/* JADX INFO: loaded from: classes22.dex */
public class UpdatePackageFailureReason extends OdinFailureReason {
    private UpdatePackageFailureReasonCode failureReasonCode;

    public static abstract class UpdatePackageFailureReasonBuilder<C extends UpdatePackageFailureReason, B extends UpdatePackageFailureReasonBuilder<C, B>> extends OdinFailureReason.OdinFailureReasonBuilder<C, B> {
        private UpdatePackageFailureReasonCode failureReasonCode;

        @Override // com.amazon.accesspointdxcore.model.odin.failureReasons.OdinFailureReason.OdinFailureReasonBuilder
        public abstract C build();

        public B failureReasonCode(UpdatePackageFailureReasonCode updatePackageFailureReasonCode) {
            if (updatePackageFailureReasonCode == null) {
                throw new NullPointerException("failureReasonCode is marked non-null but is null");
            }
            this.failureReasonCode = updatePackageFailureReasonCode;
            return (B) self();
        }

        @Override // com.amazon.accesspointdxcore.model.odin.failureReasons.OdinFailureReason.OdinFailureReasonBuilder
        public abstract B self();

        @Override // com.amazon.accesspointdxcore.model.odin.failureReasons.OdinFailureReason.OdinFailureReasonBuilder
        public String toString() {
            return "UpdatePackageFailureReason.UpdatePackageFailureReasonBuilder(super=" + super.toString() + ", failureReasonCode=" + this.failureReasonCode + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    public static final class UpdatePackageFailureReasonBuilderImpl extends UpdatePackageFailureReasonBuilder<UpdatePackageFailureReason, UpdatePackageFailureReasonBuilderImpl> {
        private UpdatePackageFailureReasonBuilderImpl() {
        }

        public /* synthetic */ UpdatePackageFailureReasonBuilderImpl(int i2) {
            this();
        }

        @Override // com.amazon.accesspointdxcore.model.odin.failureReasons.UpdatePackageFailureReason.UpdatePackageFailureReasonBuilder, com.amazon.accesspointdxcore.model.odin.failureReasons.OdinFailureReason.OdinFailureReasonBuilder
        public UpdatePackageFailureReason build() {
            return new UpdatePackageFailureReason(this);
        }

        @Override // com.amazon.accesspointdxcore.model.odin.failureReasons.UpdatePackageFailureReason.UpdatePackageFailureReasonBuilder, com.amazon.accesspointdxcore.model.odin.failureReasons.OdinFailureReason.OdinFailureReasonBuilder
        public UpdatePackageFailureReasonBuilderImpl self() {
            return this;
        }
    }

    public UpdatePackageFailureReason(UpdatePackageFailureReasonBuilder<?, ?> updatePackageFailureReasonBuilder) {
        super(updatePackageFailureReasonBuilder);
        UpdatePackageFailureReasonCode updatePackageFailureReasonCode = ((UpdatePackageFailureReasonBuilder) updatePackageFailureReasonBuilder).failureReasonCode;
        this.failureReasonCode = updatePackageFailureReasonCode;
        if (updatePackageFailureReasonCode == null) {
            throw new NullPointerException("failureReasonCode is marked non-null but is null");
        }
    }

    public static UpdatePackageFailureReasonBuilder<?, ?> builder() {
        return new UpdatePackageFailureReasonBuilderImpl(0);
    }

    public UpdatePackageFailureReasonCode getFailureReasonCode() {
        return this.failureReasonCode;
    }
}
