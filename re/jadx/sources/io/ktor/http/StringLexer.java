package io.ktor.http;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CookieUtils.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class StringLexer {
    public int index;
    public final String source;

    public StringLexer(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.source = source;
    }

    public final boolean accept(Function1<? super Character, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        boolean zTest = test(predicate);
        if (zTest) {
            this.index++;
        }
        return zTest;
    }

    public final void acceptWhile(Function1 predicate) {
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        if (test(predicate)) {
            while (test(predicate)) {
                this.index++;
            }
        }
    }

    public final boolean test(Function1<? super Character, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int i2 = this.index;
        String str = this.source;
        return i2 < str.length() && predicate.invoke(Character.valueOf(str.charAt(this.index))).booleanValue();
    }
}
