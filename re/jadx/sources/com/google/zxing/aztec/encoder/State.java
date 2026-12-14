package com.google.zxing.aztec.encoder;

/* JADX INFO: loaded from: classes15.dex */
public final class State {
    static final State INITIAL_STATE = new State(Token.EMPTY, 0, 0, 0);
    public final int binaryShiftByteCount;
    public final int bitCount;
    public final int mode;
    public final Token token;

    public State(Token token, int i2, int i3, int i4) {
        this.token = token;
        this.mode = i2;
        this.binaryShiftByteCount = i3;
        this.bitCount = i4;
    }

    public final State addBinaryShiftChar(int i2) {
        int i3;
        Token simpleToken = this.token;
        int i4 = this.mode;
        int i5 = this.bitCount;
        if (i4 == 4 || i4 == 2) {
            int[] iArr = HighLevelEncoder.LATCH_TABLE[i4];
            i4 = 0;
            int i6 = iArr[0];
            int i7 = 65535 & i6;
            int i8 = i6 >> 16;
            simpleToken.getClass();
            i5 += i8;
            simpleToken = new SimpleToken(simpleToken, i7, i8);
        }
        int i9 = this.binaryShiftByteCount;
        if (i9 == 0 || i9 == 31) {
            i3 = 18;
        } else {
            i3 = i9 == 62 ? 9 : 8;
        }
        int i10 = i9 + 1;
        State state = new State(simpleToken, i4, i10, i5 + i3);
        return i10 == 2078 ? state.endBinaryShift(i2 + 1) : state;
    }

    public final State endBinaryShift(int i2) {
        int i3 = this.binaryShiftByteCount;
        if (i3 == 0) {
            return this;
        }
        Token token = this.token;
        token.getClass();
        return new State(new BinaryShiftToken(token, i2 - i3, i3), this.mode, 0, this.bitCount);
    }

    public final boolean isBetterThanOrEqualTo(State state) {
        int i2;
        int i3 = this.bitCount + (HighLevelEncoder.LATCH_TABLE[this.mode][state.mode] >> 16);
        int i4 = state.binaryShiftByteCount;
        if (i4 > 0 && ((i2 = this.binaryShiftByteCount) == 0 || i2 > i4)) {
            i3 += 10;
        }
        return i3 <= state.bitCount;
    }

    public final State latchAndAppend(int i2, int i3) {
        int i4 = this.bitCount;
        Token simpleToken = this.token;
        int i5 = this.mode;
        if (i2 != i5) {
            int i6 = HighLevelEncoder.LATCH_TABLE[i5][i2];
            int i7 = 65535 & i6;
            int i8 = i6 >> 16;
            simpleToken.getClass();
            i4 += i8;
            simpleToken = new SimpleToken(simpleToken, i7, i8);
        }
        int i9 = i2 == 2 ? 4 : 5;
        simpleToken.getClass();
        return new State(new SimpleToken(simpleToken, i3, i9), i2, 0, i4 + i9);
    }

    public final State shiftAndAppend(int i2, int i3) {
        int i4 = this.mode;
        int i5 = i4 == 2 ? 4 : 5;
        int i6 = HighLevelEncoder.SHIFT_TABLE[i4][i2];
        Token token = this.token;
        token.getClass();
        return new State(new SimpleToken(new SimpleToken(token, i6, i5), i3, 5), i4, 0, this.bitCount + i5 + 5);
    }

    public final String toString() {
        return String.format("%s bits=%d bytes=%d", HighLevelEncoder.MODE_NAMES[this.mode], Integer.valueOf(this.bitCount), Integer.valueOf(this.binaryShiftByteCount));
    }
}
