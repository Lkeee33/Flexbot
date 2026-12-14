package com.withpersona.sdk2.inquiry.shared.external_inquiry_controller;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import org.bouncycastle.pqc.crypto.lms.LMSigParameters$1$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: ControllerRequest.kt */
/* JADX INFO: loaded from: classes19.dex */
public interface ControllerRequest {

    /* JADX INFO: compiled from: ControllerRequest.kt */
    public static final class CancelRequest implements ControllerRequest {
        public final boolean force;
        public final boolean skipBackendCall;

        public CancelRequest(boolean z2, boolean z3) {
            this.force = z2;
            this.skipBackendCall = z3;
        }

        public static CancelRequest copy$default(CancelRequest cancelRequest, boolean z2, boolean z3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = cancelRequest.force;
            }
            if ((i2 & 2) != 0) {
                z3 = cancelRequest.skipBackendCall;
            }
            cancelRequest.getClass();
            return new CancelRequest(z2, z3);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CancelRequest)) {
                return false;
            }
            CancelRequest cancelRequest = (CancelRequest) obj;
            return this.force == cancelRequest.force && this.skipBackendCall == cancelRequest.skipBackendCall;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.skipBackendCall) + (Boolean.hashCode(this.force) * 31);
        }

        public final String toString() {
            return LMSigParameters$1$$ExternalSyntheticOutline0.m("CancelRequest(force=", ", skipBackendCall=", CrashDetailKeys.CLOSED_PARENTHESIS, this.force, this.skipBackendCall);
        }
    }
}
