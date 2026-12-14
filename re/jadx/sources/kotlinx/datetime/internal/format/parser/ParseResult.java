package kotlinx.datetime.internal.format.parser;

import androidx.compose.runtime.ProduceFrameSignal$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ParseResult.kt */
/* JADX INFO: loaded from: classes20.dex */
@JvmInline
public final class ParseResult {
    public static final Companion Companion = new Companion(0);
    public final Object value;

    /* JADX INFO: compiled from: ParseResult.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lkotlinx/datetime/internal/format/parser/ParseResult$Companion;", "", "<init>", "()V", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        /* JADX INFO: renamed from: Error-Rg3Co2E, reason: not valid java name */
        public static Object m22964ErrorRg3Co2E(int i2, Function0 message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return ParseResult.m22958constructorimpl(new ParseError(i2, message));
        }

        /* JADX INFO: renamed from: Ok-Qi1bsqg, reason: not valid java name */
        public static Object m22965OkQi1bsqg(int i2) {
            return ParseResult.m22958constructorimpl(Integer.valueOf(i2));
        }
    }

    public /* synthetic */ ParseResult(Object obj) {
        this.value = obj;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ ParseResult m22957boximpl(Object obj) {
        return new ParseResult(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static Object m22958constructorimpl(Object obj) {
        return obj;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m22959equalsimpl(Object obj, Object obj2) {
        return (obj2 instanceof ParseResult) && Intrinsics.areEqual(obj, ((ParseResult) obj2).value);
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m22960equalsimpl0(Object obj, Object obj2) {
        return Intrinsics.areEqual(obj, obj2);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m22961hashCodeimpl(Object obj) {
        return obj.hashCode();
    }

    /* JADX INFO: renamed from: match-impl, reason: not valid java name */
    public static final <T> T m22962matchimpl(Object obj, Function1<? super Integer, ? extends T> onSuccess, Function1<? super ParseError, ? extends T> onFailure) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailure, "onFailure");
        if (obj instanceof Integer) {
            return onSuccess.invoke(obj);
        }
        if (obj instanceof ParseError) {
            return onFailure.invoke(obj);
        }
        throw new IllegalStateException(ProduceFrameSignal$$ExternalSyntheticOutline0.m(obj, "Unexpected parse result: "));
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m22963toStringimpl(Object obj) {
        return "ParseResult(value=" + obj + ')';
    }

    public final boolean equals(Object obj) {
        return m22959equalsimpl(this.value, obj);
    }

    public final int hashCode() {
        return m22961hashCodeimpl(this.value);
    }

    public final String toString() {
        return m22963toStringimpl(this.value);
    }
}
