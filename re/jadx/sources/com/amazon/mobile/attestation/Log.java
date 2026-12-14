package com.amazon.mobile.attestation;

import com.facebook.common.callercontext.ContextChain;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.InstantKt$$ExternalSyntheticLambda4;
import kotlin.time.InstantKt$$ExternalSyntheticLambda5;

/* JADX INFO: compiled from: Log.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R6\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\t0\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR.\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R.\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016R.\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0012\u001a\u0004\b\u001b\u0010\u0014\"\u0004\b\u001c\u0010\u0016¨\u0006\u001d"}, d2 = {"Lcom/amazon/mobile/attestation/Log;", "", "<init>", "()V", "", "LOG_TAG", "Ljava/lang/String;", "Lkotlin/Function2;", "", "", "e", "Lkotlin/jvm/functions/Function2;", "getE", "()Lkotlin/jvm/functions/Function2;", "setE", "(Lkotlin/jvm/functions/Function2;)V", "Lkotlin/Function1;", "w", "Lkotlin/jvm/functions/Function1;", "getW", "()Lkotlin/jvm/functions/Function1;", "setW", "(Lkotlin/jvm/functions/Function1;)V", ContextChain.TAG_INFRA, "getI", "setI", "d", "getD", "setD", "AppAttestation-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class Log {
    private static final String LOG_TAG = "AttestationService";
    public static final Log INSTANCE = new Log();
    private static Function2<? super String, ? super Throwable, Unit> e = new Log$$ExternalSyntheticLambda0(0);
    private static Function1<? super String, Unit> w = new InstantKt$$ExternalSyntheticLambda4(3);
    private static Function1<? super String, Unit> i = new InstantKt$$ExternalSyntheticLambda5(2);
    private static Function1<? super String, Unit> d = new Log$$ExternalSyntheticLambda3(0);

    private Log() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d$lambda$0(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e$lambda$0(String message, Throwable th) {
        Intrinsics.checkNotNullParameter(message, "message");
        android.util.Log.e(LOG_TAG, message, th);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i$lambda$0(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        android.util.Log.i(LOG_TAG, message);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w$lambda$0(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        android.util.Log.w(LOG_TAG, message);
        return Unit.INSTANCE;
    }

    public final Function1<String, Unit> getD() {
        return d;
    }

    public final Function2<String, Throwable, Unit> getE() {
        return e;
    }

    public final Function1<String, Unit> getI() {
        return i;
    }

    public final Function1<String, Unit> getW() {
        return w;
    }

    public final void setD(Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        d = function1;
    }

    public final void setE(Function2<? super String, ? super Throwable, Unit> function2) {
        Intrinsics.checkNotNullParameter(function2, "<set-?>");
        e = function2;
    }

    public final void setI(Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        i = function1;
    }

    public final void setW(Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        w = function1;
    }
}
