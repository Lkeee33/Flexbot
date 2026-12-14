package io.ktor.http;

import io.ktor.util.StringValuesSingleImpl;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Headers.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class HeadersSingleImpl extends StringValuesSingleImpl implements Headers {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeadersSingleImpl(String name, List<String> values) {
        super(name, values, true);
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(values, "values");
    }

    @Override // io.ktor.util.StringValuesSingleImpl
    public final String toString() {
        return "Headers " + entries();
    }
}
