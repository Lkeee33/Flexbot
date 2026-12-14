package com.amazon.bivisandroidkeyattestationsource;

import java.util.function.Function;
import org.bouncycastle.asn1.ASN1TaggedObject;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes23.dex */
public final /* synthetic */ class AuthorizationList$$ExternalSyntheticLambda1 implements Function {
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return Integer.valueOf(((ASN1TaggedObject) obj).getTagNo());
    }
}
