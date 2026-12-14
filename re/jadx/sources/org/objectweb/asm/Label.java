package org.objectweb.asm;

/* JADX INFO: loaded from: classes21.dex */
public class Label {
    static final Label EMPTY_LIST = new Label();
    static final int FLAG_DEBUG_ONLY = 1;
    static final int FLAG_JUMP_TARGET = 2;
    static final int FLAG_REACHABLE = 8;
    static final int FLAG_RESOLVED = 4;
    static final int FLAG_SUBROUTINE_CALLER = 16;
    static final int FLAG_SUBROUTINE_END = 64;
    static final int FLAG_SUBROUTINE_START = 32;
    static final int FORWARD_REFERENCES_CAPACITY_INCREMENT = 6;
    static final int FORWARD_REFERENCE_HANDLE_MASK = 268435455;
    static final int FORWARD_REFERENCE_TYPE_MASK = -268435456;
    static final int FORWARD_REFERENCE_TYPE_SHORT = 268435456;
    static final int FORWARD_REFERENCE_TYPE_WIDE = 536870912;
    static final int LINE_NUMBERS_CAPACITY_INCREMENT = 4;
    public int bytecodeOffset;
    public short flags;
    public int[] forwardReferences;
    public Frame frame;
    public short inputStackSize;
    public short lineNumber;
    public Label nextBasicBlock;
    public Label nextListElement;
    public int[] otherLineNumbers;
    public Edge outgoingEdges;
    public short outputStackMax;
    public short outputStackSize;
    public short subroutineId;

    public final void addForwardReference(int i2, int i3, int i4) {
        if (this.forwardReferences == null) {
            this.forwardReferences = new int[6];
        }
        int[] iArr = this.forwardReferences;
        int i5 = iArr[0];
        int i6 = i5 + 2;
        if (i6 >= iArr.length) {
            int[] iArr2 = new int[iArr.length + 6];
            System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            this.forwardReferences = iArr2;
        }
        int[] iArr3 = this.forwardReferences;
        iArr3[i5 + 1] = i2;
        iArr3[i6] = i3 | i4;
        iArr3[0] = i6;
    }

    public final Label getCanonicalInstance() {
        Frame frame = this.frame;
        return frame == null ? this : frame.owner;
    }

    public final Label pushSuccessors(Label label) {
        for (Edge edge = this.outgoingEdges; edge != null; edge = edge.nextEdge) {
            if ((this.flags & 16) == 0 || edge != this.outgoingEdges.nextEdge) {
                Label label2 = edge.successor;
                if (label2.nextListElement == null) {
                    label2.nextListElement = label;
                    label = label2;
                }
            }
        }
        return label;
    }

    public final void put(ByteVector byteVector, int i2, boolean z2) {
        if ((this.flags & 4) != 0) {
            if (z2) {
                byteVector.putInt(this.bytecodeOffset - i2);
                return;
            } else {
                byteVector.putShort(this.bytecodeOffset - i2);
                return;
            }
        }
        if (z2) {
            addForwardReference(i2, 536870912, byteVector.length);
            byteVector.putInt(-1);
        } else {
            addForwardReference(i2, 268435456, byteVector.length);
            byteVector.putShort(-1);
        }
    }

    public final boolean resolve(int i2, byte[] bArr) {
        this.flags = (short) (this.flags | 4);
        this.bytecodeOffset = i2;
        int[] iArr = this.forwardReferences;
        boolean z2 = false;
        if (iArr == null) {
            return false;
        }
        for (int i3 = iArr[0]; i3 > 0; i3 -= 2) {
            int[] iArr2 = this.forwardReferences;
            int i4 = iArr2[i3 - 1];
            int i5 = iArr2[i3];
            int i6 = i2 - i4;
            int i7 = FORWARD_REFERENCE_HANDLE_MASK & i5;
            if ((i5 & FORWARD_REFERENCE_TYPE_MASK) == 268435456) {
                if (i6 < -32768 || i6 > 32767) {
                    int i8 = bArr[i4] & 255;
                    if (i8 < 198) {
                        bArr[i4] = (byte) (i8 + 49);
                    } else {
                        bArr[i4] = (byte) (i8 + 20);
                    }
                    z2 = true;
                }
                bArr[i7] = (byte) (i6 >>> 8);
                bArr[i7 + 1] = (byte) i6;
            } else {
                bArr[i7] = (byte) (i6 >>> 24);
                bArr[i7 + 1] = (byte) (i6 >>> 16);
                bArr[i7 + 2] = (byte) (i6 >>> 8);
                bArr[i7 + 3] = (byte) i6;
            }
        }
        return z2;
    }

    public final String toString() {
        return "L" + System.identityHashCode(this);
    }
}
