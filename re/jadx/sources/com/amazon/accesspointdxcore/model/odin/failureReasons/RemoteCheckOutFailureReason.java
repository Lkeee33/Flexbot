package com.amazon.accesspointdxcore.model.odin.failureReasons;

import com.amazon.accesspointdxcore.model.odin.enums.RemoteCheckOutFailureReasonCode;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;

/* JADX INFO: loaded from: classes22.dex */
public class RemoteCheckOutFailureReason extends OdinFailureReason {
    private RemoteCheckOutFailureReasonCode failureReasonCode;

    public static abstract class RemoteCheckOutFailureReasonBuilder<C extends RemoteCheckOutFailureReason, B extends RemoteCheckOutFailureReasonBuilder<C, B>> extends OdinFailureReason.OdinFailureReasonBuilder<C, B> {
        private RemoteCheckOutFailureReasonCode failureReasonCode;

        @Override // com.amazon.accesspointdxcore.model.odin.failureReasons.OdinFailureReason.OdinFailureReasonBuilder
        public abstract C build();

        public B failureReasonCode(RemoteCheckOutFailureReasonCode remoteCheckOutFailureReasonCode) {
            if (remoteCheckOutFailureReasonCode == null) {
                throw new NullPointerException("failureReasonCode is marked non-null but is null");
            }
            this.failureReasonCode = remoteCheckOutFailureReasonCode;
            return (B) self();
        }

        @Override // com.amazon.accesspointdxcore.model.odin.failureReasons.OdinFailureReason.OdinFailureReasonBuilder
        public abstract B self();

        @Override // com.amazon.accesspointdxcore.model.odin.failureReasons.OdinFailureReason.OdinFailureReasonBuilder
        public String toString() {
            return "RemoteCheckOutFailureReason.RemoteCheckOutFailureReasonBuilder(super=" + super.toString() + ", failureReasonCode=" + this.failureReasonCode + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    public static final class RemoteCheckOutFailureReasonBuilderImpl extends RemoteCheckOutFailureReasonBuilder<RemoteCheckOutFailureReason, RemoteCheckOutFailureReasonBuilderImpl> {
        private RemoteCheckOutFailureReasonBuilderImpl() {
        }

        public /* synthetic */ RemoteCheckOutFailureReasonBuilderImpl(int i2) {
            this();
        }

        @Override // com.amazon.accesspointdxcore.model.odin.failureReasons.RemoteCheckOutFailureReason.RemoteCheckOutFailureReasonBuilder, com.amazon.accesspointdxcore.model.odin.failureReasons.OdinFailureReason.OdinFailureReasonBuilder
        public RemoteCheckOutFailureReason build() {
            return new RemoteCheckOutFailureReason(this);
        }

        @Override // com.amazon.accesspointdxcore.model.odin.failureReasons.RemoteCheckOutFailureReason.RemoteCheckOutFailureReasonBuilder, com.amazon.accesspointdxcore.model.odin.failureReasons.OdinFailureReason.OdinFailureReasonBuilder
        public RemoteCheckOutFailureReasonBuilderImpl self() {
            return this;
        }
    }

    public RemoteCheckOutFailureReason(RemoteCheckOutFailureReasonBuilder<?, ?> remoteCheckOutFailureReasonBuilder) {
        super(remoteCheckOutFailureReasonBuilder);
        RemoteCheckOutFailureReasonCode remoteCheckOutFailureReasonCode = ((RemoteCheckOutFailureReasonBuilder) remoteCheckOutFailureReasonBuilder).failureReasonCode;
        this.failureReasonCode = remoteCheckOutFailureReasonCode;
        if (remoteCheckOutFailureReasonCode == null) {
            throw new NullPointerException("failureReasonCode is marked non-null but is null");
        }
    }

    public static RemoteCheckOutFailureReasonBuilder<?, ?> builder() {
        return new RemoteCheckOutFailureReasonBuilderImpl(0);
    }

    public RemoteCheckOutFailureReasonCode getFailureReasonCode() {
        return this.failureReasonCode;
    }
}
