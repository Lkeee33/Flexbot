package com.amazon.bivisandroidkeyattestationsource;

import java.util.function.Function;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1OctetString;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes23.dex */
public final /* synthetic */ class AttestationApplicationId$$ExternalSyntheticLambda3 implements Function {
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return (ASN1OctetString) ASN1OctetString.class.cast((ASN1Encodable) obj);
    }
}
