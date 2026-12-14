package io.ktor.client.plugins.logging;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Logging.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class SanitizedHeader {
    public final String placeholder;
    public final Function1<String, Boolean> predicate;

    /* JADX WARN: Multi-variable type inference failed */
    public SanitizedHeader(String placeholder, Function1<? super String, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(placeholder, "placeholder");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        this.placeholder = placeholder;
        this.predicate = predicate;
    }
}
