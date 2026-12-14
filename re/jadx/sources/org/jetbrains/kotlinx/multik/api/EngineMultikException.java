package org.jetbrains.kotlinx.multik.api;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Engine.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lorg/jetbrains/kotlinx/multik/api/EngineMultikException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "()V", "multik-core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class EngineMultikException extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EngineMultikException() {
        super("");
        Intrinsics.checkNotNullParameter("", "message");
    }
}
