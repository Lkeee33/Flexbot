package com.amazon.lastmile.mobile.security.attestation.android;

import com.amazon.lastmile.mobile.security.asn1.Asn1ConstructedNode;
import com.amazon.lastmile.mobile.security.asn1.Asn1PrimitiveNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AttestationPackageInfo.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\u0006\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/amazon/lastmile/mobile/security/attestation/android/AttestationPackageInfo;", "", "packageName", "", "version", "", "<init>", "(Ljava/lang/String;J)V", "node", "Lcom/amazon/lastmile/mobile/security/asn1/Asn1ConstructedNode;", "(Lcom/amazon/lastmile/mobile/security/asn1/Asn1ConstructedNode;)V", "getPackageName", "()Ljava/lang/String;", "getVersion", "()J", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AttestationPackageInfo {
    private final String packageName;
    private final long version;

    /* JADX WARN: Illegal instructions before constructor call */
    public AttestationPackageInfo(Asn1ConstructedNode node) {
        Intrinsics.checkNotNullParameter(node, "node");
        Asn1PrimitiveNode asn1PrimitiveNodePrimitiveAt = node.primitiveAt(0);
        if (asn1PrimitiveNodePrimitiveAt == null) {
            throw new IllegalStateException("Required value was null.");
        }
        String strAsString = asn1PrimitiveNodePrimitiveAt.asString();
        Asn1PrimitiveNode asn1PrimitiveNodePrimitiveAt2 = node.primitiveAt(1);
        if (asn1PrimitiveNodePrimitiveAt2 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this(strAsString, asn1PrimitiveNodePrimitiveAt2.asLong());
    }

    public AttestationPackageInfo(String packageName, long j2) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        this.packageName = packageName;
        this.version = j2;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final long getVersion() {
        return this.version;
    }
}
