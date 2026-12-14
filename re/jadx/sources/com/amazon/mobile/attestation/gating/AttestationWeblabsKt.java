package com.amazon.mobile.attestation.gating;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AttestationWeblabs.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001a\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0080\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0004"}, d2 = {"gateValue", "", "read", "Lkotlin/Function0;", "AppAttestation-Android_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class AttestationWeblabsKt {
    public static final boolean gateValue(Function0<Boolean> read) {
        Object objM21538constructorimpl;
        Intrinsics.checkNotNullParameter(read, "read");
        try {
            Result.Companion companion = Result.Companion;
            objM21538constructorimpl = Result.m21538constructorimpl(read.invoke());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            objM21538constructorimpl = Result.m21538constructorimpl(ResultKt.createFailure(th));
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m21544isFailureimpl(objM21538constructorimpl)) {
            objM21538constructorimpl = bool;
        }
        return ((Boolean) objM21538constructorimpl).booleanValue();
    }
}
