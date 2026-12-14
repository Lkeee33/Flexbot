package com.google.protobuf;

import java.util.Arrays;

/* JADX INFO: loaded from: classes15.dex */
public final class TextFormatParseLocation {
    public static final TextFormatParseLocation EMPTY = new TextFormatParseLocation(-1, -1);
    public final int column;
    public final int line;

    public TextFormatParseLocation(int i2, int i3) {
        this.line = i2;
        this.column = i3;
    }

    public static TextFormatParseLocation create(int i2, int i3) {
        if (i2 == -1 && i3 == -1) {
            return EMPTY;
        }
        if (i2 < 0 || i3 < 0) {
            throw new IllegalArgumentException(String.format("line and column values must be >= 0: line %d, column: %d", Integer.valueOf(i2), Integer.valueOf(i3)));
        }
        return new TextFormatParseLocation(i2, i3);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TextFormatParseLocation)) {
            return false;
        }
        TextFormatParseLocation textFormatParseLocation = (TextFormatParseLocation) obj;
        return this.line == textFormatParseLocation.line && this.column == textFormatParseLocation.column;
    }

    public final int hashCode() {
        return Arrays.hashCode(new int[]{this.line, this.column});
    }

    public final String toString() {
        return String.format("ParseLocation{line=%d, column=%d}", Integer.valueOf(this.line), Integer.valueOf(this.column));
    }
}
