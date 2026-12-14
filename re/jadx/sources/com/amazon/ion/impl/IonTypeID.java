package com.amazon.ion.impl;

import com.amazon.ion.IonType;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;

/* JADX INFO: loaded from: classes24.dex */
final class IonTypeID {
    private static final IonTypeID ALWAYS_INVALID_TYPE_ID;
    private static final int ANNOTATION_WRAPPER_MAX_LENGTH = 14;
    private static final int ANNOTATION_WRAPPER_MIN_LENGTH = 3;
    static final IonType[] BINARY_TOKEN_TYPES_1_0;
    private static final int BITS_PER_NIBBLE = 4;
    static final IonType ION_TYPE_ANNOTATION_WRAPPER;
    private static final int LOW_NIBBLE_BITMASK = 15;
    private static final int NEGATIVE_INT_TYPE_CODE = 3;
    private static final int NULL_VALUE_NIBBLE = 15;
    private static final int NUMBER_OF_BYTES = 256;
    static final int ORDERED_STRUCT_NIBBLE = 1;
    private static final int TYPE_CODE_INVALID = 15;
    static final IonTypeID[] TYPE_IDS_1_0;
    static final IonTypeID[] TYPE_IDS_NO_IVM;
    private static final int VARIABLE_LENGTH_NIBBLE = 14;
    final boolean isDelimited;
    final boolean isInlineable;
    final boolean isNegativeInt;
    final boolean isNopPad;
    final boolean isNull;
    final boolean isTemplateInvocation;
    final boolean isValid;
    final int length;
    final byte lowerNibble;
    final int templateId;
    final IonType type;
    final boolean variableLength;

    static {
        IonType ionType = IonType.DATAGRAM;
        ION_TYPE_ANNOTATION_WRAPPER = ionType;
        IonType ionType2 = IonType.NULL;
        IonType ionType3 = IonType.BOOL;
        IonType ionType4 = IonType.INT;
        BINARY_TOKEN_TYPES_1_0 = new IonType[]{ionType2, ionType3, ionType4, ionType4, IonType.FLOAT, IonType.DECIMAL, IonType.TIMESTAMP, IonType.SYMBOL, IonType.STRING, IonType.CLOB, IonType.BLOB, IonType.LIST, IonType.SEXP, IonType.STRUCT, ionType, null};
        ALWAYS_INVALID_TYPE_ID = new IonTypeID((byte) -1, 0);
        TYPE_IDS_NO_IVM = new IonTypeID[256];
        TYPE_IDS_1_0 = new IonTypeID[256];
        for (int i2 = 0; i2 < 256; i2++) {
            TYPE_IDS_NO_IVM[i2] = ALWAYS_INVALID_TYPE_ID;
            TYPE_IDS_1_0[i2] = new IonTypeID((byte) i2, 0);
        }
    }

    private IonTypeID(byte b2, int i2) {
        if (i2 != 0) {
            throw new IllegalStateException("Only Ion 1.0 is currently supported.");
        }
        byte b3 = (byte) ((b2 >> 4) & 15);
        byte b4 = (byte) (b2 & 15);
        this.lowerNibble = b4;
        if (b3 != 0 || b4 == 15) {
            this.isNopPad = false;
            this.type = BINARY_TOKEN_TYPES_1_0[b3];
        } else {
            this.isNopPad = true;
            this.type = null;
        }
        boolean zIsValid_1_0 = isValid_1_0(b3, b4, this.type);
        this.isValid = zIsValid_1_0;
        boolean z2 = b4 == 15;
        this.isNull = z2;
        IonType ionType = this.type;
        if (ionType == IonType.NULL || ionType == IonType.BOOL || !zIsValid_1_0) {
            this.variableLength = false;
            b4 = 0;
        } else if (ionType == IonType.STRUCT && b4 == 1) {
            this.variableLength = true;
        } else {
            this.variableLength = b4 == 14;
        }
        b4 = z2 ? (byte) 0 : b4;
        this.isNegativeInt = ionType == IonType.INT && b3 == 3;
        this.length = b4;
        this.isTemplateInvocation = false;
        this.templateId = -1;
        this.isDelimited = false;
        this.isInlineable = false;
    }

    private static boolean isValid_1_0(byte b2, byte b3, IonType ionType) {
        if (b2 == 15) {
            return false;
        }
        if (ionType == IonType.BOOL) {
            return b3 <= 1 || b3 == 15;
        }
        if (ionType == IonType.INT && b2 == 3) {
            return b3 != 0;
        }
        if (ionType == IonType.FLOAT) {
            return b3 == 0 || b3 == 4 || b3 == 8 || b3 == 15;
        }
        if (ionType == IonType.TIMESTAMP) {
            return b3 > 1;
        }
        if (ionType == ION_TYPE_ANNOTATION_WRAPPER) {
            return b3 >= 3 && b3 <= 14;
        }
        return true;
    }

    public String toString() {
        return this.type + "(" + this.length + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
