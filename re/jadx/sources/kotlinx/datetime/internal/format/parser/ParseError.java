package kotlinx.datetime.internal.format.parser;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ParseResult.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class ParseError {
    public final Function0<String> message;
    public final int position;

    public ParseError(int i2, Function0<String> message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.position = i2;
        this.message = message;
    }
}
