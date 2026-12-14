package aws.smithy.kotlin.runtime.time;

import com.amazon.rabbit.android.minerva.MinervaWrapper$$ExternalSyntheticLambda4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ParserCombinators.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class ParseResult<T> {
    public final int pos;
    public final T result;

    public ParseResult(int i2, T t2) {
        this.pos = i2;
        this.result = t2;
    }

    public static ParseResult copy$default(ParseResult parseResult, int i2, Object obj, int i3, Object obj2) {
        if ((i3 & 1) != 0) {
            i2 = parseResult.pos;
        }
        if ((i3 & 2) != 0) {
            obj = parseResult.result;
        }
        parseResult.getClass();
        return new ParseResult(i2, obj);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ParseResult)) {
            return false;
        }
        ParseResult parseResult = (ParseResult) obj;
        return this.pos == parseResult.pos && Intrinsics.areEqual(this.result, parseResult.result);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.pos) * 31;
        T t2 = this.result;
        return iHashCode + (t2 == null ? 0 : t2.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParseResult(pos=");
        sb.append(this.pos);
        sb.append(", result=");
        return MinervaWrapper$$ExternalSyntheticLambda4.m(sb, this.result, ')');
    }
}
