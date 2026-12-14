package io.ktor.utils.io.core.internal;

import coil3.EventListener$Factory$$ExternalSyntheticLambda0;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CharArraySequence.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class CharArraySequence implements CharSequence {
    public final char[] array;
    public final int length;
    public final int offset;

    public CharArraySequence(char[] array, int i2, int i3) {
        Intrinsics.checkNotNullParameter(array, "array");
        this.array = array;
        this.offset = i2;
        this.length = i3;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i2) {
        int i3 = this.length;
        if (i2 >= i3) {
            throw new IndexOutOfBoundsException(EventListener$Factory$$ExternalSyntheticLambda0.m(i2, i3, "String index out of bounds: ", " > "));
        }
        return this.array[i2 + this.offset];
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ int length() {
        return this.length;
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i2, int i3) {
        if (i2 < 0) {
            throw new IllegalArgumentException(j$a$$ExternalSyntheticOutline1.m(i2, "startIndex shouldn't be negative: ").toString());
        }
        int i4 = this.length;
        if (i2 > i4) {
            throw new IllegalArgumentException(EventListener$Factory$$ExternalSyntheticLambda0.m(i2, i4, "startIndex is too large: ", " > ").toString());
        }
        if (i2 + i3 > i4) {
            throw new IllegalArgumentException(EventListener$Factory$$ExternalSyntheticLambda0.m(i3, i4, "endIndex is too large: ", " > ").toString());
        }
        if (i3 < i2) {
            throw new IllegalArgumentException(EventListener$Factory$$ExternalSyntheticLambda0.m(i2, i3, "endIndex should be greater or equal to startIndex: ", " > ").toString());
        }
        return new CharArraySequence(this.array, this.offset + i2, i3 - i2);
    }
}
