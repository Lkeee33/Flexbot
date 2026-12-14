package com.amazon.accesspointdxcore.model.odin.failureReasons;

import a.D$$ExternalSyntheticOutline0;
import com.amazon.accesspointdxcore.model.odin.enums.OpenSlotFailureReasonCode;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;

/* JADX INFO: loaded from: classes22.dex */
public class OpenSlotFailureReason extends OdinFailureReason {
    private String failurePackageSubState;
    private OpenSlotFailureReasonCode failureReasonCode;
    private List<String> otherPackagesInSlot;

    public static abstract class OpenSlotFailureReasonBuilder<C extends OpenSlotFailureReason, B extends OpenSlotFailureReasonBuilder<C, B>> extends OdinFailureReason.OdinFailureReasonBuilder<C, B> {
        private String failurePackageSubState;
        private OpenSlotFailureReasonCode failureReasonCode;
        private List<String> otherPackagesInSlot;

        @Override // com.amazon.accesspointdxcore.model.odin.failureReasons.OdinFailureReason.OdinFailureReasonBuilder
        public abstract C build();

        public B failurePackageSubState(String str) {
            this.failurePackageSubState = str;
            return (B) self();
        }

        public B failureReasonCode(OpenSlotFailureReasonCode openSlotFailureReasonCode) {
            if (openSlotFailureReasonCode == null) {
                throw new NullPointerException("failureReasonCode is marked non-null but is null");
            }
            this.failureReasonCode = openSlotFailureReasonCode;
            return (B) self();
        }

        public B otherPackagesInSlot(List<String> list) {
            this.otherPackagesInSlot = list;
            return (B) self();
        }

        @Override // com.amazon.accesspointdxcore.model.odin.failureReasons.OdinFailureReason.OdinFailureReasonBuilder
        public abstract B self();

        @Override // com.amazon.accesspointdxcore.model.odin.failureReasons.OdinFailureReason.OdinFailureReasonBuilder
        public String toString() {
            StringBuilder sb = new StringBuilder("OpenSlotFailureReason.OpenSlotFailureReasonBuilder(super=");
            sb.append(super.toString());
            sb.append(", failureReasonCode=");
            sb.append(this.failureReasonCode);
            sb.append(", failurePackageSubState=");
            sb.append(this.failurePackageSubState);
            sb.append(", otherPackagesInSlot=");
            return D$$ExternalSyntheticOutline0.m(sb, this.otherPackagesInSlot, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    public static final class OpenSlotFailureReasonBuilderImpl extends OpenSlotFailureReasonBuilder<OpenSlotFailureReason, OpenSlotFailureReasonBuilderImpl> {
        private OpenSlotFailureReasonBuilderImpl() {
        }

        public /* synthetic */ OpenSlotFailureReasonBuilderImpl(int i2) {
            this();
        }

        @Override // com.amazon.accesspointdxcore.model.odin.failureReasons.OpenSlotFailureReason.OpenSlotFailureReasonBuilder, com.amazon.accesspointdxcore.model.odin.failureReasons.OdinFailureReason.OdinFailureReasonBuilder
        public OpenSlotFailureReason build() {
            return new OpenSlotFailureReason(this);
        }

        @Override // com.amazon.accesspointdxcore.model.odin.failureReasons.OpenSlotFailureReason.OpenSlotFailureReasonBuilder, com.amazon.accesspointdxcore.model.odin.failureReasons.OdinFailureReason.OdinFailureReasonBuilder
        public OpenSlotFailureReasonBuilderImpl self() {
            return this;
        }
    }

    public OpenSlotFailureReason(OpenSlotFailureReasonBuilder<?, ?> openSlotFailureReasonBuilder) {
        super(openSlotFailureReasonBuilder);
        OpenSlotFailureReasonCode openSlotFailureReasonCode = ((OpenSlotFailureReasonBuilder) openSlotFailureReasonBuilder).failureReasonCode;
        this.failureReasonCode = openSlotFailureReasonCode;
        if (openSlotFailureReasonCode == null) {
            throw new NullPointerException("failureReasonCode is marked non-null but is null");
        }
        this.failurePackageSubState = ((OpenSlotFailureReasonBuilder) openSlotFailureReasonBuilder).failurePackageSubState;
        this.otherPackagesInSlot = ((OpenSlotFailureReasonBuilder) openSlotFailureReasonBuilder).otherPackagesInSlot;
    }

    public static OpenSlotFailureReasonBuilder<?, ?> builder() {
        return new OpenSlotFailureReasonBuilderImpl(0);
    }

    public String getFailurePackageSubState() {
        return this.failurePackageSubState;
    }

    public OpenSlotFailureReasonCode getFailureReasonCode() {
        return this.failureReasonCode;
    }

    public List<String> getOtherPackagesInSlot() {
        return this.otherPackagesInSlot;
    }
}
