package com.amazon.accesspointdxcore.model.odin.failureReasons;

import com.amazon.accesspointdxcore.model.odin.enums.GroupedRemoteCheckoutFailureReasonCode;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;

/* JADX INFO: loaded from: classes22.dex */
public class GroupedRemoteCheckoutFailureReason extends OdinFailureReason {
    private GroupedRemoteCheckoutFailureReasonCode failureReasonCode;

    public static abstract class GroupedRemoteCheckoutFailureReasonBuilder<C extends GroupedRemoteCheckoutFailureReason, B extends GroupedRemoteCheckoutFailureReasonBuilder<C, B>> extends OdinFailureReason.OdinFailureReasonBuilder<C, B> {
        private GroupedRemoteCheckoutFailureReasonCode failureReasonCode;

        @Override // com.amazon.accesspointdxcore.model.odin.failureReasons.OdinFailureReason.OdinFailureReasonBuilder
        public abstract C build();

        public B failureReasonCode(GroupedRemoteCheckoutFailureReasonCode groupedRemoteCheckoutFailureReasonCode) {
            if (groupedRemoteCheckoutFailureReasonCode == null) {
                throw new NullPointerException("failureReasonCode is marked non-null but is null");
            }
            this.failureReasonCode = groupedRemoteCheckoutFailureReasonCode;
            return (B) self();
        }

        @Override // com.amazon.accesspointdxcore.model.odin.failureReasons.OdinFailureReason.OdinFailureReasonBuilder
        public abstract B self();

        @Override // com.amazon.accesspointdxcore.model.odin.failureReasons.OdinFailureReason.OdinFailureReasonBuilder
        public String toString() {
            return "GroupedRemoteCheckoutFailureReason.GroupedRemoteCheckoutFailureReasonBuilder(super=" + super.toString() + ", failureReasonCode=" + this.failureReasonCode + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    public static final class GroupedRemoteCheckoutFailureReasonBuilderImpl extends GroupedRemoteCheckoutFailureReasonBuilder<GroupedRemoteCheckoutFailureReason, GroupedRemoteCheckoutFailureReasonBuilderImpl> {
        private GroupedRemoteCheckoutFailureReasonBuilderImpl() {
        }

        public /* synthetic */ GroupedRemoteCheckoutFailureReasonBuilderImpl(int i2) {
            this();
        }

        @Override // com.amazon.accesspointdxcore.model.odin.failureReasons.GroupedRemoteCheckoutFailureReason.GroupedRemoteCheckoutFailureReasonBuilder, com.amazon.accesspointdxcore.model.odin.failureReasons.OdinFailureReason.OdinFailureReasonBuilder
        public GroupedRemoteCheckoutFailureReason build() {
            return new GroupedRemoteCheckoutFailureReason(this);
        }

        @Override // com.amazon.accesspointdxcore.model.odin.failureReasons.GroupedRemoteCheckoutFailureReason.GroupedRemoteCheckoutFailureReasonBuilder, com.amazon.accesspointdxcore.model.odin.failureReasons.OdinFailureReason.OdinFailureReasonBuilder
        public GroupedRemoteCheckoutFailureReasonBuilderImpl self() {
            return this;
        }
    }

    public GroupedRemoteCheckoutFailureReason(GroupedRemoteCheckoutFailureReasonBuilder<?, ?> groupedRemoteCheckoutFailureReasonBuilder) {
        super(groupedRemoteCheckoutFailureReasonBuilder);
        GroupedRemoteCheckoutFailureReasonCode groupedRemoteCheckoutFailureReasonCode = ((GroupedRemoteCheckoutFailureReasonBuilder) groupedRemoteCheckoutFailureReasonBuilder).failureReasonCode;
        this.failureReasonCode = groupedRemoteCheckoutFailureReasonCode;
        if (groupedRemoteCheckoutFailureReasonCode == null) {
            throw new NullPointerException("failureReasonCode is marked non-null but is null");
        }
    }

    public static GroupedRemoteCheckoutFailureReasonBuilder<?, ?> builder() {
        return new GroupedRemoteCheckoutFailureReasonBuilderImpl(0);
    }

    public GroupedRemoteCheckoutFailureReasonCode getFailureReasonCode() {
        return this.failureReasonCode;
    }
}
