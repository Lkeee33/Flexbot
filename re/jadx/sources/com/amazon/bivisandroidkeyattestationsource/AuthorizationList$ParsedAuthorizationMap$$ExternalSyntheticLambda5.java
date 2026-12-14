package com.amazon.bivisandroidkeyattestationsource;

import java.util.function.Function;
import org.bouncycastle.asn1.ASN1Encodable;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes23.dex */
public final /* synthetic */ class AuthorizationList$ParsedAuthorizationMap$$ExternalSyntheticLambda5 implements Function {
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return Integer.valueOf(ASN1Parsing.getIntegerFromAsn1((ASN1Encodable) obj));
    }
}
