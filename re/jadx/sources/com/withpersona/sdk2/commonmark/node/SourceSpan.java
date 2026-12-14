package com.withpersona.sdk2.commonmark.node;

import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import coil3.EventListener$Factory$$ExternalSyntheticLambda0;
import java.util.Objects;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes19.dex */
public final class SourceSpan {
    public final int columnIndex;
    public final int inputIndex;
    public final int length;
    public final int lineIndex;

    public SourceSpan(int i2, int i3, int i4, int i5) {
        if (i2 < 0) {
            throw new IllegalArgumentException(Transition$$ExternalSyntheticLambda2.m(i2, "lineIndex ", " must be >= 0"));
        }
        if (i3 < 0) {
            throw new IllegalArgumentException(Transition$$ExternalSyntheticLambda2.m(i3, "columnIndex ", " must be >= 0"));
        }
        if (i4 < 0) {
            throw new IllegalArgumentException(Transition$$ExternalSyntheticLambda2.m(i4, "inputIndex ", " must be >= 0"));
        }
        if (i5 < 0) {
            throw new IllegalArgumentException(Transition$$ExternalSyntheticLambda2.m(i5, "length ", " must be >= 0"));
        }
        this.lineIndex = i2;
        this.columnIndex = i3;
        this.inputIndex = i4;
        this.length = i5;
    }

    @Deprecated
    public static SourceSpan of(int i2, int i3, int i4) {
        return of(i2, i3, 0, i4);
    }

    public static SourceSpan of(int i2, int i3, int i4, int i5) {
        return new SourceSpan(i2, i3, i4, i5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && SourceSpan.class == obj.getClass()) {
            SourceSpan sourceSpan = (SourceSpan) obj;
            if (this.lineIndex == sourceSpan.lineIndex && this.columnIndex == sourceSpan.columnIndex && this.inputIndex == sourceSpan.inputIndex && this.length == sourceSpan.length) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.lineIndex), Integer.valueOf(this.columnIndex), Integer.valueOf(this.inputIndex), Integer.valueOf(this.length));
    }

    public final SourceSpan subSpan(int i2, int i3) {
        if (i2 < 0) {
            throw new IndexOutOfBoundsException(Transition$$ExternalSyntheticLambda2.m(i2, "beginIndex ", " + must be >= 0"));
        }
        int i4 = this.length;
        if (i2 > i4) {
            throw new IndexOutOfBoundsException(EventListener$Factory$$ExternalSyntheticLambda0.m(i2, i4, "beginIndex ", " must be <= length "));
        }
        if (i3 < 0) {
            throw new IndexOutOfBoundsException(Transition$$ExternalSyntheticLambda2.m(i3, "endIndex ", " + must be >= 0"));
        }
        if (i3 > i4) {
            throw new IndexOutOfBoundsException(EventListener$Factory$$ExternalSyntheticLambda0.m(i3, i4, "endIndex ", " must be <= length "));
        }
        if (i2 > i3) {
            throw new IndexOutOfBoundsException(EventListener$Factory$$ExternalSyntheticLambda0.m(i2, i3, "beginIndex ", " must be <= endIndex "));
        }
        if (i2 == 0 && i3 == i4) {
            return this;
        }
        return new SourceSpan(this.lineIndex, this.columnIndex + i2, this.inputIndex + i2, i3 - i2);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SourceSpan{line=");
        sb.append(this.lineIndex);
        sb.append(", column=");
        sb.append(this.columnIndex);
        sb.append(", input=");
        sb.append(this.inputIndex);
        sb.append(", length=");
        return ExifInterface$$ExternalSyntheticOutline0.m(VectorFormat.DEFAULT_SUFFIX, this.length, sb);
    }
}
