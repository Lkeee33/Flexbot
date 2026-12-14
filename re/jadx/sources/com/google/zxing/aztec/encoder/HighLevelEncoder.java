package com.google.zxing.aztec.encoder;

import com.google.zxing.common.BitArray;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes15.dex */
public final class HighLevelEncoder {
    private static final int[][] CHAR_MAP;
    static final int MODE_DIGIT = 2;
    static final int MODE_LOWER = 1;
    static final int MODE_MIXED = 3;
    static final int MODE_PUNCT = 4;
    static final int MODE_UPPER = 0;
    static final int[][] SHIFT_TABLE;
    public final byte[] text;
    static final String[] MODE_NAMES = {"UPPER", "LOWER", "DIGIT", "MIXED", "PUNCT"};
    static final int[][] LATCH_TABLE = {new int[]{0, 327708, 327710, 327709, 656318}, new int[]{590318, 0, 327710, 327709, 656318}, new int[]{262158, 590300, 0, 590301, 932798}, new int[]{327709, 327708, 656318, 0, 327710}, new int[]{327711, 656380, 656382, 656381, 0}};

    /* JADX INFO: renamed from: com.google.zxing.aztec.encoder.HighLevelEncoder$1, reason: invalid class name */
    public class AnonymousClass1 implements Comparator<State> {
        @Override // java.util.Comparator
        public final int compare(State state, State state2) {
            return state.bitCount - state2.bitCount;
        }
    }

    static {
        Class cls = Integer.TYPE;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) cls, 5, 256);
        CHAR_MAP = iArr;
        iArr[0][32] = 1;
        for (int i2 = 65; i2 <= 90; i2++) {
            CHAR_MAP[0][i2] = i2 - 63;
        }
        CHAR_MAP[1][32] = 1;
        for (int i3 = 97; i3 <= 122; i3++) {
            CHAR_MAP[1][i3] = i3 - 95;
        }
        CHAR_MAP[2][32] = 1;
        for (int i4 = 48; i4 <= 57; i4++) {
            CHAR_MAP[2][i4] = i4 - 46;
        }
        int[] iArr2 = CHAR_MAP[2];
        iArr2[44] = 12;
        iArr2[46] = 13;
        int[] iArr3 = {0, 32, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 27, 28, 29, 30, 31, 64, 92, 94, 95, 96, 124, 126, 127};
        for (int i5 = 0; i5 < 28; i5++) {
            CHAR_MAP[3][iArr3[i5]] = i5;
        }
        int[] iArr4 = {0, 13, 0, 0, 0, 0, 33, 39, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 58, 59, 60, 61, 62, 63, 91, 93, 123, 125};
        for (int i6 = 0; i6 < 31; i6++) {
            int i7 = iArr4[i6];
            if (i7 > 0) {
                CHAR_MAP[4][i7] = i6;
            }
        }
        int[][] iArr5 = (int[][]) Array.newInstance((Class<?>) cls, 6, 6);
        SHIFT_TABLE = iArr5;
        for (int[] iArr6 : iArr5) {
            Arrays.fill(iArr6, -1);
        }
        int[][] iArr7 = SHIFT_TABLE;
        iArr7[0][4] = 0;
        int[] iArr8 = iArr7[1];
        iArr8[4] = 0;
        iArr8[0] = 28;
        iArr7[3][4] = 0;
        int[] iArr9 = iArr7[2];
        iArr9[4] = 0;
        iArr9[0] = 15;
    }

    public HighLevelEncoder(byte[] bArr) {
        this.text = bArr;
    }

    private static Collection<State> simplifyStates(Iterable<State> iterable) {
        LinkedList linkedList = new LinkedList();
        for (State state : iterable) {
            Iterator it = linkedList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    linkedList.add(state);
                    break;
                }
                State state2 = (State) it.next();
                if (state2.isBetterThanOrEqualTo(state)) {
                    break;
                }
                if (state.isBetterThanOrEqualTo(state2)) {
                    it.remove();
                }
            }
        }
        return linkedList;
    }

    private static void updateStateForPair(State state, int i2, int i3, Collection<State> collection) {
        State stateEndBinaryShift = state.endBinaryShift(i2);
        collection.add(stateEndBinaryShift.latchAndAppend(4, i3));
        if (state.mode != 4) {
            collection.add(stateEndBinaryShift.shiftAndAppend(4, i3));
        }
        if (i3 == 3 || i3 == 4) {
            collection.add(stateEndBinaryShift.latchAndAppend(2, 16 - i3).latchAndAppend(2, 1));
        }
        if (state.binaryShiftByteCount > 0) {
            collection.add(state.addBinaryShiftChar(i2).addBinaryShiftChar(i2 + 1));
        }
    }

    private static Collection<State> updateStateListForPair(Iterable<State> iterable, int i2, int i3) {
        LinkedList linkedList = new LinkedList();
        Iterator<State> it = iterable.iterator();
        while (it.hasNext()) {
            updateStateForPair(it.next(), i2, i3, linkedList);
        }
        return simplifyStates(linkedList);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002d  */
    public final BitArray encode() {
        byte[] bArr;
        int i2;
        Collection<State> collectionSingletonList = Collections.singletonList(State.INITIAL_STATE);
        int i3 = 0;
        while (true) {
            bArr = this.text;
            if (i3 >= bArr.length) {
                break;
            }
            int i4 = i3 + 1;
            byte b2 = i4 < bArr.length ? bArr[i4] : (byte) 0;
            byte b3 = bArr[i3];
            if (b3 != 13) {
                if (b3 != 44) {
                    if (b3 != 46) {
                        if (b3 == 58 && b2 == 32) {
                            i2 = 5;
                        } else {
                            i2 = 0;
                        }
                    } else if (b2 == 32) {
                        i2 = 3;
                    } else {
                        i2 = 0;
                    }
                } else if (b2 == 32) {
                    i2 = 4;
                } else {
                    i2 = 0;
                }
            } else if (b2 == 10) {
                i2 = 2;
            } else {
                i2 = 0;
            }
            if (i2 > 0) {
                collectionSingletonList = updateStateListForPair(collectionSingletonList, i3, i2);
                i3 = i4;
            } else {
                LinkedList linkedList = new LinkedList();
                for (State state : collectionSingletonList) {
                    char c2 = (char) (bArr[i3] & 255);
                    int[][] iArr = CHAR_MAP;
                    int i5 = state.mode;
                    boolean z2 = iArr[i5][c2] > 0;
                    State stateEndBinaryShift = null;
                    for (int i6 = 0; i6 <= 4; i6++) {
                        int i7 = CHAR_MAP[i6][c2];
                        if (i7 > 0) {
                            if (stateEndBinaryShift == null) {
                                stateEndBinaryShift = state.endBinaryShift(i3);
                            }
                            if (!z2 || i6 == i5 || i6 == 2) {
                                linkedList.add(stateEndBinaryShift.latchAndAppend(i6, i7));
                            }
                            if (!z2 && SHIFT_TABLE[i5][i6] >= 0) {
                                linkedList.add(stateEndBinaryShift.shiftAndAppend(i6, i7));
                            }
                        }
                    }
                    if (state.binaryShiftByteCount > 0 || CHAR_MAP[i5][c2] == 0) {
                        linkedList.add(state.addBinaryShiftChar(i3));
                    }
                }
                collectionSingletonList = simplifyStates(linkedList);
            }
            i3++;
        }
        State state2 = (State) Collections.min(collectionSingletonList, new AnonymousClass1());
        state2.getClass();
        LinkedList linkedList2 = new LinkedList();
        for (Token token = state2.endBinaryShift(bArr.length).token; token != null; token = token.previous) {
            linkedList2.addFirst(token);
        }
        BitArray bitArray = new BitArray();
        Iterator it = linkedList2.iterator();
        while (it.hasNext()) {
            ((Token) it.next()).appendTo(bitArray, bArr);
        }
        return bitArray;
    }
}
