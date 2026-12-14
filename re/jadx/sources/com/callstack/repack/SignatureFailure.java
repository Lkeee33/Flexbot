package com.callstack.repack;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: CodeSigningUtils.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/callstack/repack/SignatureFailure;", "", "<init>", "(Ljava/lang/String;I)V", "InvalidMode", "MissingPublicKey", "Unsigned", "MalformedFooter", "MalformedToken", "UnsupportedAlgorithm", "InvalidSignature", "MissingHashClaim", "HashMismatch", "InvalidScriptId", "NotRegularFile", "callstack_repack_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum SignatureFailure {
    InvalidMode,
    MissingPublicKey,
    Unsigned,
    MalformedFooter,
    MalformedToken,
    UnsupportedAlgorithm,
    InvalidSignature,
    MissingHashClaim,
    HashMismatch,
    InvalidScriptId,
    NotRegularFile;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<SignatureFailure> getEntries() {
        return $ENTRIES;
    }
}
