package kotlin.text;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: Strings.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class LinesIterator implements Iterator<String>, KMappedMarker {

    @Deprecated
    public static final int EXHAUSTED = 2;

    @Deprecated
    public static final int HAS_NEXT = 1;
    private static final State State = new State(0);

    @Deprecated
    public static final int UNKNOWN = 0;
    public int delimiterLength;
    public int delimiterStartIndex;
    public int state;
    public final CharSequence string;
    public int tokenStartIndex;

    /* JADX INFO: compiled from: Strings.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\bB¢\u0006\u0004\b\u0002\u0010\u0003R\u000f\u0010\u0004\u001a\u00020\u0005X\u0086Ô\b¢\u0006\u0002\n\u0000R\u000f\u0010\u0006\u001a\u00020\u0005X\u0086Ô\b¢\u0006\u0002\n\u0000R\u000f\u0010\u0007\u001a\u00020\u0005X\u0086Ô\b¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lkotlin/text/LinesIterator$State;", "", "<init>", "()V", "UNKNOWN", "", "HAS_NEXT", "EXHAUSTED", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class State {
        private State() {
        }

        public /* synthetic */ State(int i2) {
            this();
        }
    }

    public LinesIterator(CharSequence string) {
        Intrinsics.checkNotNullParameter(string, "string");
        this.string = string;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i2;
        int i3;
        int i4 = this.state;
        if (i4 != 0) {
            return i4 == 1;
        }
        if (this.delimiterLength < 0) {
            this.state = 2;
            return false;
        }
        CharSequence charSequence = this.string;
        int length = charSequence.length();
        int length2 = charSequence.length();
        for (int i5 = this.tokenStartIndex; i5 < length2; i5++) {
            char cCharAt = charSequence.charAt(i5);
            if (cCharAt == '\n' || cCharAt == '\r') {
                i2 = (cCharAt == '\r' && (i3 = i5 + 1) < charSequence.length() && charSequence.charAt(i3) == '\n') ? 2 : 1;
                length = i5;
                this.state = 1;
                this.delimiterLength = i2;
                this.delimiterStartIndex = length;
                return true;
            }
        }
        i2 = -1;
        this.state = 1;
        this.delimiterLength = i2;
        this.delimiterStartIndex = length;
        return true;
    }

    @Override // java.util.Iterator
    public final String next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.state = 0;
        int i2 = this.delimiterStartIndex;
        int i3 = this.tokenStartIndex;
        this.tokenStartIndex = this.delimiterLength + i2;
        return this.string.subSequence(i3, i2).toString();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
