package com.amazon.lastmile.mobile.security.attestation.android;

import androidx.core.content.LocusIdCompat$$ExternalSyntheticOutline0;
import com.amazon.lastmile.mobile.security.asn1.Asn1PrimitiveNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VerifiedBootState.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000¨\u0006\u0004"}, d2 = {"VerifiedBootState", "Lcom/amazon/lastmile/mobile/security/attestation/android/VerifiedBootState;", "node", "Lcom/amazon/lastmile/mobile/security/asn1/Asn1PrimitiveNode;", "public_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class VerifiedBootStateKt {
    public static final VerifiedBootState VerifiedBootState(Asn1PrimitiveNode node) {
        Intrinsics.checkNotNullParameter(node, "node");
        int iAsInteger = node.asInteger();
        if (iAsInteger == 0) {
            return VerifiedBootState.VERIFIED;
        }
        if (iAsInteger == 1) {
            return VerifiedBootState.SELF_SIGNED;
        }
        if (iAsInteger == 2) {
            return VerifiedBootState.UNVERIFIED;
        }
        if (iAsInteger == 3) {
            return VerifiedBootState.FAILED;
        }
        throw new IllegalArgumentException(LocusIdCompat$$ExternalSyntheticOutline0.m(iAsInteger, " is not a valid VerifiedBootState"));
    }
}
