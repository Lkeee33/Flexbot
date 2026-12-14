package com.amazon.accesspointdxcore.model.odin.failureReasons;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;

/* JADX INFO: loaded from: classes22.dex */
public abstract class OdinFailureReason {
    private String failureMessage;

    public static abstract class OdinFailureReasonBuilder<C extends OdinFailureReason, B extends OdinFailureReasonBuilder<C, B>> {
        private String failureMessage;

        public abstract C build();

        public B failureMessage(String str) {
            if (str == null) {
                throw new NullPointerException("failureMessage is marked non-null but is null");
            }
            this.failureMessage = str;
            return (B) self();
        }

        public abstract B self();

        public String toString() {
            return G$$ExternalSyntheticOutline0.m(new StringBuilder("OdinFailureReason.OdinFailureReasonBuilder(failureMessage="), this.failureMessage, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    public OdinFailureReason(OdinFailureReasonBuilder<?, ?> odinFailureReasonBuilder) {
        String str = ((OdinFailureReasonBuilder) odinFailureReasonBuilder).failureMessage;
        this.failureMessage = str;
        if (str == null) {
            throw new NullPointerException("failureMessage is marked non-null but is null");
        }
    }

    public String getFailureMessage() {
        return this.failureMessage;
    }
}
