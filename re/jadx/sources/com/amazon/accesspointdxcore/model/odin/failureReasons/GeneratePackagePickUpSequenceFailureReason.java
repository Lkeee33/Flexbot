package com.amazon.accesspointdxcore.model.odin.failureReasons;

import com.amazon.accesspointdxcore.model.odin.enums.GeneratePackagePickUpSequenceFailureReasonCode;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;

/* JADX INFO: loaded from: classes22.dex */
public class GeneratePackagePickUpSequenceFailureReason extends OdinFailureReason {
    private GeneratePackagePickUpSequenceFailureReasonCode failureReasonCode;

    public static abstract class GeneratePackagePickUpSequenceFailureReasonBuilder<C extends GeneratePackagePickUpSequenceFailureReason, B extends GeneratePackagePickUpSequenceFailureReasonBuilder<C, B>> extends OdinFailureReason.OdinFailureReasonBuilder<C, B> {
        private GeneratePackagePickUpSequenceFailureReasonCode failureReasonCode;

        @Override // com.amazon.accesspointdxcore.model.odin.failureReasons.OdinFailureReason.OdinFailureReasonBuilder
        public abstract C build();

        public B failureReasonCode(GeneratePackagePickUpSequenceFailureReasonCode generatePackagePickUpSequenceFailureReasonCode) {
            if (generatePackagePickUpSequenceFailureReasonCode == null) {
                throw new NullPointerException("failureReasonCode is marked non-null but is null");
            }
            this.failureReasonCode = generatePackagePickUpSequenceFailureReasonCode;
            return (B) self();
        }

        @Override // com.amazon.accesspointdxcore.model.odin.failureReasons.OdinFailureReason.OdinFailureReasonBuilder
        public abstract B self();

        @Override // com.amazon.accesspointdxcore.model.odin.failureReasons.OdinFailureReason.OdinFailureReasonBuilder
        public String toString() {
            return "GeneratePackagePickUpSequenceFailureReason.GeneratePackagePickUpSequenceFailureReasonBuilder(super=" + super.toString() + ", failureReasonCode=" + this.failureReasonCode + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    public static final class GeneratePackagePickUpSequenceFailureReasonBuilderImpl extends GeneratePackagePickUpSequenceFailureReasonBuilder<GeneratePackagePickUpSequenceFailureReason, GeneratePackagePickUpSequenceFailureReasonBuilderImpl> {
        private GeneratePackagePickUpSequenceFailureReasonBuilderImpl() {
        }

        public /* synthetic */ GeneratePackagePickUpSequenceFailureReasonBuilderImpl(int i2) {
            this();
        }

        @Override // com.amazon.accesspointdxcore.model.odin.failureReasons.GeneratePackagePickUpSequenceFailureReason.GeneratePackagePickUpSequenceFailureReasonBuilder, com.amazon.accesspointdxcore.model.odin.failureReasons.OdinFailureReason.OdinFailureReasonBuilder
        public GeneratePackagePickUpSequenceFailureReason build() {
            return new GeneratePackagePickUpSequenceFailureReason(this);
        }

        @Override // com.amazon.accesspointdxcore.model.odin.failureReasons.GeneratePackagePickUpSequenceFailureReason.GeneratePackagePickUpSequenceFailureReasonBuilder, com.amazon.accesspointdxcore.model.odin.failureReasons.OdinFailureReason.OdinFailureReasonBuilder
        public GeneratePackagePickUpSequenceFailureReasonBuilderImpl self() {
            return this;
        }
    }

    public GeneratePackagePickUpSequenceFailureReason(GeneratePackagePickUpSequenceFailureReasonBuilder<?, ?> generatePackagePickUpSequenceFailureReasonBuilder) {
        super(generatePackagePickUpSequenceFailureReasonBuilder);
        GeneratePackagePickUpSequenceFailureReasonCode generatePackagePickUpSequenceFailureReasonCode = ((GeneratePackagePickUpSequenceFailureReasonBuilder) generatePackagePickUpSequenceFailureReasonBuilder).failureReasonCode;
        this.failureReasonCode = generatePackagePickUpSequenceFailureReasonCode;
        if (generatePackagePickUpSequenceFailureReasonCode == null) {
            throw new NullPointerException("failureReasonCode is marked non-null but is null");
        }
    }

    public static GeneratePackagePickUpSequenceFailureReasonBuilder<?, ?> builder() {
        return new GeneratePackagePickUpSequenceFailureReasonBuilderImpl(0);
    }

    public GeneratePackagePickUpSequenceFailureReasonCode getFailureReasonCode() {
        return this.failureReasonCode;
    }
}
