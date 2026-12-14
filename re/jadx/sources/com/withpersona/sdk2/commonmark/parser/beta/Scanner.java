package com.withpersona.sdk2.commonmark.parser.beta;

import androidx.camera.video.Recorder$$ExternalSyntheticLambda17;
import com.withpersona.sdk2.commonmark.node.SourceSpan;
import com.withpersona.sdk2.commonmark.parser.SourceLine;
import com.withpersona.sdk2.commonmark.parser.SourceLines;
import com.withpersona.sdk2.commonmark.text.AsciiMatcher;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes19.dex */
public final class Scanner {
    public static final char END = 0;
    public SourceLine line;
    public int lineLength;
    public final List<SourceLine> lines;
    public int lineIndex = 0;
    public int index = 0;

    public Scanner(ArrayList arrayList) {
        this.line = SourceLine.of("", null);
        this.lineLength = 0;
        this.lines = arrayList;
        if (arrayList.isEmpty()) {
            return;
        }
        checkPosition(0, 0);
        SourceLine sourceLine = (SourceLine) arrayList.get(0);
        this.line = sourceLine;
        this.lineLength = sourceLine.content.length();
    }

    public static Scanner of(SourceLines sourceLines) {
        return new Scanner(sourceLines.lines);
    }

    public final void checkPosition(int i2, int i3) {
        List<SourceLine> list = this.lines;
        if (i2 < 0 || i2 >= list.size()) {
            StringBuilder sbM = Recorder$$ExternalSyntheticLambda17.m(i2, "Line index ", " out of range, number of lines: ");
            sbM.append(list.size());
            throw new IllegalArgumentException(sbM.toString());
        }
        SourceLine sourceLine = list.get(i2);
        if (i3 < 0 || i3 > sourceLine.content.length()) {
            StringBuilder sbM2 = Recorder$$ExternalSyntheticLambda17.m(i3, "Index ", " out of range, line length: ");
            sbM2.append(sourceLine.content.length());
            throw new IllegalArgumentException(sbM2.toString());
        }
    }

    public final int find(char c2) {
        int i2 = 0;
        while (true) {
            char cPeek = peek();
            if (cPeek == 0) {
                return -1;
            }
            if (cPeek == c2) {
                return i2;
            }
            i2++;
            next();
        }
    }

    public final SourceLines getSource(Position position, Position position2) {
        int i2 = position.lineIndex;
        int i3 = position.index;
        int i4 = position2.lineIndex;
        int i5 = position2.index;
        List<SourceLine> list = this.lines;
        if (i2 == i4) {
            SourceLine sourceLine = list.get(i2);
            CharSequence charSequenceSubSequence = sourceLine.content.subSequence(i3, i5);
            SourceSpan sourceSpan = sourceLine.sourceSpan;
            return SourceLines.of(SourceLine.of(charSequenceSubSequence, sourceSpan != null ? sourceSpan.subSpan(i3, i5) : null));
        }
        SourceLines sourceLinesEmpty = SourceLines.empty();
        SourceLine sourceLine2 = list.get(i2);
        SourceLine sourceLineSubstring = sourceLine2.substring(i3, sourceLine2.content.length());
        ArrayList arrayList = sourceLinesEmpty.lines;
        ArrayList arrayList2 = sourceLinesEmpty.lines;
        arrayList.add(sourceLineSubstring);
        while (true) {
            i2++;
            if (i2 >= i4) {
                arrayList2.add(list.get(i4).substring(0, i5));
                return sourceLinesEmpty;
            }
            arrayList2.add(list.get(i2));
        }
    }

    public final boolean hasNext() {
        return this.index < this.lineLength || this.lineIndex < this.lines.size() - 1;
    }

    public final int match(AsciiMatcher asciiMatcher) {
        int i2 = 0;
        while (asciiMatcher.set.get(peek())) {
            i2++;
            next();
        }
        return i2;
    }

    public final int matchMultiple(char c2) {
        int i2 = 0;
        while (peek() == c2) {
            i2++;
            next();
        }
        return i2;
    }

    public final void next() {
        int i2 = this.index + 1;
        this.index = i2;
        if (i2 > this.lineLength) {
            int i3 = this.lineIndex + 1;
            this.lineIndex = i3;
            List<SourceLine> list = this.lines;
            if (i3 < list.size()) {
                SourceLine sourceLine = list.get(this.lineIndex);
                this.line = sourceLine;
                this.lineLength = sourceLine.content.length();
            } else {
                SourceLine sourceLineOf = SourceLine.of("", null);
                this.line = sourceLineOf;
                this.lineLength = sourceLineOf.content.length();
            }
            this.index = 0;
        }
    }

    public final boolean next(char c2) {
        if (peek() != c2) {
            return false;
        }
        next();
        return true;
    }

    public final boolean next(String str) {
        int i2 = this.index;
        if (i2 < this.lineLength && str.length() + i2 <= this.lineLength) {
            for (int i3 = 0; i3 < str.length(); i3++) {
                if (this.line.content.charAt(this.index + i3) == str.charAt(i3)) {
                }
            }
            this.index = str.length() + this.index;
            return true;
        }
        return false;
    }

    public final char peek() {
        int i2 = this.index;
        if (i2 < this.lineLength) {
            return this.line.content.charAt(i2);
        }
        return this.lineIndex < this.lines.size() + (-1) ? '\n' : (char) 0;
    }

    public final Position position() {
        return new Position(this.lineIndex, this.index);
    }

    public final void setPosition(Position position) {
        int i2 = position.lineIndex;
        int i3 = position.index;
        checkPosition(i2, i3);
        int i4 = position.lineIndex;
        this.lineIndex = i4;
        this.index = i3;
        SourceLine sourceLine = this.lines.get(i4);
        this.line = sourceLine;
        this.lineLength = sourceLine.content.length();
    }

    public final int whitespace() {
        int i2 = 0;
        while (true) {
            char cPeek = peek();
            if (cPeek != ' ') {
                switch (cPeek) {
                    case '\t':
                    case '\n':
                    case 11:
                    case '\f':
                    case '\r':
                        break;
                    default:
                        return i2;
                }
            }
            i2++;
            next();
        }
    }
}
