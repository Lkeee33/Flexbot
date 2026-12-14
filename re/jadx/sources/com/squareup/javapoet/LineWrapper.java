package com.squareup.javapoet;

import java.io.IOException;

/* JADX INFO: loaded from: classes19.dex */
public final class LineWrapper {
    public final int columnLimit;
    public final String indent;
    public FlushType nextFlush;
    public final RecordingAppendable out;
    public final StringBuilder buffer = new StringBuilder();
    public int column = 0;
    public int indentLevel = -1;

    /* JADX INFO: renamed from: com.squareup.javapoet.LineWrapper$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$squareup$javapoet$LineWrapper$FlushType;

        static {
            int[] iArr = new int[FlushType.values().length];
            $SwitchMap$com$squareup$javapoet$LineWrapper$FlushType = iArr;
            try {
                iArr[FlushType.WRAP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$squareup$javapoet$LineWrapper$FlushType[FlushType.SPACE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$squareup$javapoet$LineWrapper$FlushType[FlushType.EMPTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public enum FlushType {
        WRAP,
        SPACE,
        EMPTY
    }

    public static final class RecordingAppendable implements Appendable {
        public final Appendable delegate;
        public char lastChar = 0;

        public RecordingAppendable(Appendable appendable) {
            this.delegate = appendable;
        }

        @Override // java.lang.Appendable
        public final Appendable append(char c2) throws IOException {
            this.lastChar = c2;
            return this.delegate.append(c2);
        }

        @Override // java.lang.Appendable
        public final Appendable append(CharSequence charSequence) throws IOException {
            int length = charSequence.length();
            if (length != 0) {
                this.lastChar = charSequence.charAt(length - 1);
            }
            return this.delegate.append(charSequence);
        }

        @Override // java.lang.Appendable
        public final Appendable append(CharSequence charSequence, int i2, int i3) throws IOException {
            return append(charSequence.subSequence(i2, i3));
        }
    }

    public LineWrapper(String str, Appendable appendable) {
        Util.checkNotNull(appendable, "out == null", new Object[0]);
        this.out = new RecordingAppendable(appendable);
        this.indent = str;
        this.columnLimit = 100;
    }

    public final void append(String str) throws IOException {
        int length;
        if (this.nextFlush != null) {
            int iIndexOf = str.indexOf(10);
            int i2 = this.columnLimit;
            if (iIndexOf == -1) {
                if (str.length() + this.column <= i2) {
                    this.buffer.append(str);
                    this.column = str.length() + this.column;
                    return;
                }
            }
            flush((iIndexOf == -1 || this.column + iIndexOf > i2) ? FlushType.WRAP : this.nextFlush);
        }
        this.out.append(str);
        int iLastIndexOf = str.lastIndexOf(10);
        if (iLastIndexOf != -1) {
            length = (str.length() - iLastIndexOf) - 1;
        } else {
            length = str.length() + this.column;
        }
        this.column = length;
    }

    public final void flush(FlushType flushType) throws IOException {
        int i2;
        String str;
        int i3 = AnonymousClass1.$SwitchMap$com$squareup$javapoet$LineWrapper$FlushType[flushType.ordinal()];
        StringBuilder sb = this.buffer;
        RecordingAppendable recordingAppendable = this.out;
        if (i3 == 1) {
            recordingAppendable.append('\n');
            int i4 = 0;
            while (true) {
                i2 = this.indentLevel;
                str = this.indent;
                if (i4 >= i2) {
                    break;
                }
                recordingAppendable.append(str);
                i4++;
            }
            int length = str.length() * i2;
            this.column = length;
            this.column = sb.length() + length;
        } else if (i3 == 2) {
            recordingAppendable.append(' ');
        } else if (i3 != 3) {
            throw new IllegalArgumentException("Unknown FlushType: " + flushType);
        }
        recordingAppendable.append(sb);
        sb.delete(0, sb.length());
        this.indentLevel = -1;
        this.nextFlush = null;
    }
}
