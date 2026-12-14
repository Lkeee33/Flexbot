package com.callstack.repack;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CodeSigningUtils.kt */
/* JADX INFO: loaded from: classes27.dex */
public final class SignatureVerificationException extends Exception {
    public final String code;
    public final SignatureFailure reason;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SignatureVerificationException(SignatureFailure reason) {
        super("Bundle signature verification failed: " + reason);
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.reason = reason;
        this.code = ScriptLoadingError.ScriptSignatureVerificationFailure.getCode();
    }

    public final String messageFor(String scriptId) {
        Intrinsics.checkNotNullParameter(scriptId, "scriptId");
        return "Signature verification failed for script '" + scriptId + "': " + this.reason;
    }
}
