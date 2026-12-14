package com.amazon.bivisandroidkeyattestationsource;

import java.time.Instant;
import java.util.function.Function;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes23.dex */
public final /* synthetic */ class AuthorizationList$ParsedAuthorizationMap$$ExternalSyntheticLambda0 implements Function {
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return Instant.ofEpochMilli(((Long) obj).longValue());
    }
}
