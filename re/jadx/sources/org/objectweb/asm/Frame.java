package org.objectweb.asm;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.bouncycastle.pqc.legacy.math.linearalgebra.Matrix;

/* JADX INFO: loaded from: classes21.dex */
public class Frame {
    static final int APPEND_FRAME = 252;
    private static final int ARRAY_OF = 67108864;
    private static final int BOOLEAN = 4194313;
    private static final int BYTE = 4194314;
    private static final int CHAR = 4194315;
    static final int CHOP_FRAME = 248;
    private static final int CONSTANT_KIND = 4194304;
    private static final int DIM_MASK = -67108864;
    private static final int DIM_SHIFT = 26;
    private static final int DIM_SIZE = 6;
    private static final int DOUBLE = 4194307;
    private static final int ELEMENT_OF = -67108864;
    private static final int FLAGS_SHIFT = 20;
    private static final int FLAGS_SIZE = 2;
    private static final int FLOAT = 4194306;
    static final int FULL_FRAME = 255;
    private static final int INTEGER = 4194305;
    private static final int ITEM_ASM_BOOLEAN = 9;
    private static final int ITEM_ASM_BYTE = 10;
    private static final int ITEM_ASM_CHAR = 11;
    private static final int ITEM_ASM_SHORT = 12;
    static final int ITEM_DOUBLE = 3;
    static final int ITEM_FLOAT = 2;
    static final int ITEM_INTEGER = 1;
    static final int ITEM_LONG = 4;
    static final int ITEM_NULL = 5;
    static final int ITEM_OBJECT = 7;
    static final int ITEM_TOP = 0;
    static final int ITEM_UNINITIALIZED = 8;
    static final int ITEM_UNINITIALIZED_THIS = 6;
    private static final int KIND_MASK = 62914560;
    private static final int KIND_SHIFT = 22;
    private static final int KIND_SIZE = 4;
    private static final int LOCAL_KIND = 16777216;
    private static final int LONG = 4194308;
    private static final int NULL = 4194309;
    private static final int REFERENCE_KIND = 8388608;
    static final int RESERVED = 128;
    static final int SAME_FRAME = 0;
    static final int SAME_FRAME_EXTENDED = 251;
    static final int SAME_LOCALS_1_STACK_ITEM_FRAME = 64;
    static final int SAME_LOCALS_1_STACK_ITEM_FRAME_EXTENDED = 247;
    private static final int SHORT = 4194316;
    private static final int STACK_KIND = 20971520;
    private static final int TOP = 4194304;
    private static final int TOP_IF_LONG_OR_DOUBLE_FLAG = 1048576;
    private static final int UNINITIALIZED_KIND = 12582912;
    private static final int UNINITIALIZED_THIS = 4194310;
    private static final int VALUE_MASK = 1048575;
    private static final int VALUE_SIZE = 20;
    public int initializationCount;
    public int[] initializations;
    public int[] inputLocals;
    public int[] inputStack;
    public int[] outputLocals;
    public int[] outputStack;
    public short outputStackStart;
    public short outputStackTop;
    public Label owner;

    public Frame(Label label) {
        this.owner = label;
    }

    public static int getAbstractTypeFromApiFormat(SymbolTable symbolTable, Object obj) {
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue() | 4194304;
        }
        return obj instanceof String ? getAbstractTypeFromDescriptor(symbolTable, Type.getObjectType((String) obj).getDescriptor(), 0) : symbolTable.addUninitializedType(((Label) obj).bytecodeOffset, "") | UNINITIALIZED_KIND;
    }

    private static int getAbstractTypeFromDescriptor(SymbolTable symbolTable, String str, int i2) {
        char cCharAt = str.charAt(i2);
        int iAddType = FLOAT;
        if (cCharAt == 'F') {
            return FLOAT;
        }
        if (cCharAt == 'L') {
            return symbolTable.addType(str.substring(i2 + 1, str.length() - 1)) | 8388608;
        }
        if (cCharAt != 'S') {
            if (cCharAt == 'V') {
                return 0;
            }
            if (cCharAt != 'I') {
                if (cCharAt == 'J') {
                    return LONG;
                }
                if (cCharAt != 'Z') {
                    if (cCharAt == '[') {
                        int i3 = i2 + 1;
                        while (str.charAt(i3) == '[') {
                            i3++;
                        }
                        char cCharAt2 = str.charAt(i3);
                        if (cCharAt2 != 'F') {
                            if (cCharAt2 == 'L') {
                                iAddType = symbolTable.addType(str.substring(i3 + 1, str.length() - 1)) | 8388608;
                            } else if (cCharAt2 == 'S') {
                                iAddType = SHORT;
                            } else if (cCharAt2 == 'Z') {
                                iAddType = BOOLEAN;
                            } else if (cCharAt2 == 'I') {
                                iAddType = INTEGER;
                            } else if (cCharAt2 != 'J') {
                                switch (cCharAt2) {
                                    case 'B':
                                        iAddType = BYTE;
                                        break;
                                    case 'C':
                                        iAddType = CHAR;
                                        break;
                                    case 'D':
                                        iAddType = DOUBLE;
                                        break;
                                    default:
                                        throw new IllegalArgumentException();
                                }
                            } else {
                                iAddType = LONG;
                            }
                        }
                        return ((i3 - i2) << 26) | iAddType;
                    }
                    switch (cCharAt) {
                        case 'B':
                        case 'C':
                            break;
                        case 'D':
                            return DOUBLE;
                        default:
                            throw new IllegalArgumentException();
                    }
                }
            }
        }
        return INTEGER;
    }

    public static int getAbstractTypeFromInternalName(SymbolTable symbolTable, String str) {
        return symbolTable.addType(str) | 8388608;
    }

    private static boolean merge(SymbolTable symbolTable, int i2, int[] iArr, int i3) {
        int iMin;
        int iAddType;
        int i4 = iArr[i3];
        if (i4 == i2) {
            return false;
        }
        if ((67108863 & i2) == NULL) {
            if (i4 == NULL) {
                return false;
            }
            i2 = NULL;
        }
        if (i4 == 0) {
            iArr[i3] = i2;
            return true;
        }
        int i5 = i4 & (-67108864);
        int iAddMergedType = 4194304;
        if (i5 != 0 || (i4 & KIND_MASK) == 8388608) {
            if (i2 == NULL) {
                return false;
            }
            if ((i2 & (-4194304)) != ((-4194304) & i4)) {
                int i6 = i2 & (-67108864);
                if (i6 != 0 || (i2 & KIND_MASK) == 8388608) {
                    if (i6 != 0 && (i2 & KIND_MASK) != 8388608) {
                        i6 -= 67108864;
                    }
                    if (i5 != 0 && (i4 & KIND_MASK) != 8388608) {
                        i5 -= 67108864;
                    }
                    iMin = Math.min(i6, i5) | 8388608;
                    iAddType = symbolTable.addType("java/lang/Object");
                    iAddMergedType = iMin | iAddType;
                }
            } else if ((i4 & KIND_MASK) == 8388608) {
                iAddMergedType = (i2 & (-67108864)) | 8388608 | symbolTable.addMergedType(i2 & VALUE_MASK, VALUE_MASK & i4);
            } else {
                iMin = ((i2 & (-67108864)) - 67108864) | 8388608;
                iAddType = symbolTable.addType("java/lang/Object");
                iAddMergedType = iMin | iAddType;
            }
        } else if (i4 == NULL) {
            if ((i2 & (-67108864)) == 0 && (i2 & KIND_MASK) != 8388608) {
                i2 = 4194304;
            }
            iAddMergedType = i2;
        }
        if (iAddMergedType == i4) {
            return false;
        }
        iArr[i3] = iAddMergedType;
        return true;
    }

    public static void putAbstractType(SymbolTable symbolTable, int i2, ByteVector byteVector) {
        int i3 = ((-67108864) & i2) >> 26;
        if (i3 == 0) {
            int i4 = i2 & VALUE_MASK;
            int i5 = i2 & KIND_MASK;
            if (i5 == 4194304) {
                byteVector.putByte(i4);
                return;
            }
            if (i5 == 8388608) {
                byteVector.putByte(7);
                byteVector.putShort(symbolTable.addConstantUtf8Reference(7, symbolTable.typeTable[i4].value).index);
                return;
            } else {
                if (i5 != UNINITIALIZED_KIND) {
                    throw new AssertionError();
                }
                byteVector.putByte(8);
                byteVector.putShort((int) symbolTable.typeTable[i4].data);
                return;
            }
        }
        StringBuilder sb = new StringBuilder();
        while (true) {
            int i6 = i3 - 1;
            if (i3 <= 0) {
                break;
            }
            sb.append(AbstractJsonLexerKt.BEGIN_LIST);
            i3 = i6;
        }
        if ((i2 & KIND_MASK) == 8388608) {
            sb.append(Matrix.MATRIX_TYPE_RANDOM_LT);
            sb.append(symbolTable.typeTable[i2 & VALUE_MASK].value);
            sb.append(';');
        } else {
            int i7 = i2 & VALUE_MASK;
            if (i7 == 1) {
                sb.append('I');
            } else if (i7 == 2) {
                sb.append('F');
            } else if (i7 == 3) {
                sb.append('D');
            } else if (i7 != 4) {
                switch (i7) {
                    case 9:
                        sb.append(Matrix.MATRIX_TYPE_ZERO);
                        break;
                    case 10:
                        sb.append('B');
                        break;
                    case 11:
                        sb.append('C');
                        break;
                    case 12:
                        sb.append('S');
                        break;
                    default:
                        throw new AssertionError();
                }
            } else {
                sb.append('J');
            }
        }
        byteVector.putByte(7);
        byteVector.putShort(symbolTable.addConstantUtf8Reference(7, sb.toString()).index);
    }

    public final void accept(MethodWriter methodWriter) {
        int[] iArr = this.inputLocals;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            int i6 = 2;
            if (i3 >= iArr.length) {
                break;
            }
            int i7 = iArr[i3];
            if (i7 != LONG && i7 != DOUBLE) {
                i6 = 1;
            }
            i3 += i6;
            if (i7 == 4194304) {
                i5++;
            } else {
                i4 += i5 + 1;
                i5 = 0;
            }
        }
        int[] iArr2 = this.inputStack;
        int i8 = 0;
        int i9 = 0;
        while (i8 < iArr2.length) {
            int i10 = iArr2[i8];
            i8 += (i10 == LONG || i10 == DOUBLE) ? 2 : 1;
            i9++;
        }
        methodWriter.visitFrameStart(this.owner.bytecodeOffset, i4, i9);
        int i11 = 3;
        int i12 = 0;
        while (true) {
            int i13 = i4 - 1;
            if (i4 <= 0) {
                break;
            }
            int i14 = iArr[i12];
            i12 += (i14 == LONG || i14 == DOUBLE) ? 2 : 1;
            methodWriter.currentFrame[i11] = i14;
            i4 = i13;
            i11++;
        }
        while (true) {
            int i15 = i9 - 1;
            if (i9 <= 0) {
                methodWriter.visitFrameEnd();
                return;
            }
            int i16 = iArr2[i2];
            i2 += (i16 == LONG || i16 == DOUBLE) ? 2 : 1;
            methodWriter.currentFrame[i11] = i16;
            i9 = i15;
            i11++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:147:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:149:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:151:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:153:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:180:0x032a  */
    /* JADX WARN: Code duplicated, block: B:182:0x0331  */
    /* JADX WARN: Code duplicated, block: B:184:0x0335  */
    /* JADX WARN: Code duplicated, block: B:186:0x033c  */
    public void execute(int i2, int i3, Symbol symbol, SymbolTable symbolTable) {
        switch (i2) {
            case 0:
                return;
            case 1:
                push(NULL);
                return;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 16:
            case 17:
                push(INTEGER);
                return;
            case 9:
            case 10:
                push(LONG);
                push(4194304);
                return;
            case 11:
            case 12:
            case 13:
                push(FLOAT);
                return;
            case 14:
            case 15:
                push(DOUBLE);
                push(4194304);
                return;
            case 18:
                int i4 = symbol.tag;
                switch (i4) {
                    case 3:
                        push(INTEGER);
                        return;
                    case 4:
                        push(FLOAT);
                        return;
                    case 5:
                        push(LONG);
                        push(4194304);
                        return;
                    case 6:
                        push(DOUBLE);
                        push(4194304);
                        return;
                    case 7:
                        push(symbolTable.addType("java/lang/Class") | 8388608);
                        return;
                    case 8:
                        push(symbolTable.addType("java/lang/String") | 8388608);
                        return;
                    default:
                        switch (i4) {
                            case 15:
                                push(symbolTable.addType("java/lang/invoke/MethodHandle") | 8388608);
                                return;
                            case 16:
                                push(symbolTable.addType("java/lang/invoke/MethodType") | 8388608);
                                return;
                            case 17:
                                push(symbolTable, symbol.value);
                                return;
                            default:
                                throw new AssertionError();
                        }
                }
            default:
                switch (i2) {
                    case 21:
                        push(INTEGER);
                        return;
                    case 22:
                        push(LONG);
                        push(4194304);
                        return;
                    case 23:
                        push(FLOAT);
                        return;
                    case 24:
                        push(DOUBLE);
                        push(4194304);
                        return;
                    case 25:
                        push(getLocal(i3));
                        return;
                    default:
                        switch (i2) {
                            case 46:
                            case 51:
                            case 52:
                            case 53:
                                pop(2);
                                push(INTEGER);
                                return;
                            case 47:
                                pop(2);
                                push(LONG);
                                push(4194304);
                                return;
                            case 48:
                                pop(2);
                                push(FLOAT);
                                return;
                            case 49:
                                pop(2);
                                push(DOUBLE);
                                push(4194304);
                                return;
                            case 50:
                                pop(1);
                                int iPop = pop();
                                if (iPop != NULL) {
                                    iPop -= 67108864;
                                }
                                push(iPop);
                                return;
                            case 54:
                            case 56:
                            case 58:
                                setLocal(i3, pop());
                                if (i3 > 0) {
                                    int i5 = i3 - 1;
                                    int local = getLocal(i5);
                                    if (local == LONG || local == DOUBLE) {
                                        setLocal(i5, 4194304);
                                        return;
                                    }
                                    int i6 = local & KIND_MASK;
                                    if (i6 == 16777216 || i6 == 20971520) {
                                        setLocal(i5, local | 1048576);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            case 55:
                            case 57:
                                pop(1);
                                setLocal(i3, pop());
                                setLocal(i3 + 1, 4194304);
                                if (i3 > 0) {
                                    int i7 = i3 - 1;
                                    int local2 = getLocal(i7);
                                    if (local2 == LONG || local2 == DOUBLE) {
                                        setLocal(i7, 4194304);
                                        return;
                                    }
                                    int i8 = local2 & KIND_MASK;
                                    if (i8 == 16777216 || i8 == 20971520) {
                                        setLocal(i7, local2 | 1048576);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                switch (i2) {
                                    case 79:
                                    case 81:
                                    case 83:
                                    case 84:
                                    case 85:
                                    case 86:
                                        pop(3);
                                        return;
                                    case 80:
                                    case 82:
                                        pop(4);
                                        return;
                                    case 87:
                                    case 153:
                                    case 154:
                                    case 155:
                                    case 156:
                                    case 157:
                                    case 158:
                                    case 170:
                                    case 171:
                                    case 172:
                                    case 174:
                                    case 176:
                                    case 191:
                                    case 194:
                                    case 195:
                                        break;
                                    case 88:
                                    case 159:
                                    case 160:
                                    case 161:
                                    case 162:
                                    case 163:
                                    case 164:
                                    case 165:
                                    case 166:
                                    case 173:
                                    case 175:
                                        pop(2);
                                        return;
                                    case 89:
                                        int iPop2 = pop();
                                        push(iPop2);
                                        push(iPop2);
                                        return;
                                    case 90:
                                        int iPop3 = pop();
                                        int iPop4 = pop();
                                        push(iPop3);
                                        push(iPop4);
                                        push(iPop3);
                                        return;
                                    case 91:
                                        int iPop5 = pop();
                                        int iPop6 = pop();
                                        int iPop7 = pop();
                                        push(iPop5);
                                        push(iPop7);
                                        push(iPop6);
                                        push(iPop5);
                                        return;
                                    case 92:
                                        int iPop8 = pop();
                                        int iPop9 = pop();
                                        push(iPop9);
                                        push(iPop8);
                                        push(iPop9);
                                        push(iPop8);
                                        return;
                                    case 93:
                                        int iPop10 = pop();
                                        int iPop11 = pop();
                                        int iPop12 = pop();
                                        push(iPop11);
                                        push(iPop10);
                                        push(iPop12);
                                        push(iPop11);
                                        push(iPop10);
                                        return;
                                    case 94:
                                        int iPop13 = pop();
                                        int iPop14 = pop();
                                        int iPop15 = pop();
                                        int iPop16 = pop();
                                        push(iPop14);
                                        push(iPop13);
                                        push(iPop16);
                                        push(iPop15);
                                        push(iPop14);
                                        push(iPop13);
                                        return;
                                    case 95:
                                        int iPop17 = pop();
                                        int iPop18 = pop();
                                        push(iPop17);
                                        push(iPop18);
                                        return;
                                    case 96:
                                    case 100:
                                    case 104:
                                    case 108:
                                    case 112:
                                    case 120:
                                    case 122:
                                    case 124:
                                    case 126:
                                    case 128:
                                    case 130:
                                    case 136:
                                    case 142:
                                    case 149:
                                    case 150:
                                        pop(2);
                                        push(INTEGER);
                                        return;
                                    case 97:
                                    case 101:
                                    case 105:
                                    case 109:
                                    case 113:
                                    case 127:
                                    case 129:
                                    case 131:
                                        pop(4);
                                        push(LONG);
                                        push(4194304);
                                        return;
                                    case 98:
                                    case 102:
                                    case 106:
                                    case 110:
                                    case 114:
                                    case 137:
                                    case 144:
                                        pop(2);
                                        push(FLOAT);
                                        return;
                                    case 99:
                                    case 103:
                                    case 107:
                                    case 111:
                                    case 115:
                                        pop(4);
                                        push(DOUBLE);
                                        push(4194304);
                                        return;
                                    case 116:
                                    case 117:
                                    case 118:
                                    case 119:
                                    case 145:
                                    case 146:
                                    case 147:
                                    case 167:
                                    case 177:
                                        return;
                                    case 121:
                                    case 123:
                                    case 125:
                                        pop(3);
                                        push(LONG);
                                        push(4194304);
                                        return;
                                    case 132:
                                        setLocal(i3, INTEGER);
                                        return;
                                    case 133:
                                    case 140:
                                        pop(1);
                                        push(LONG);
                                        push(4194304);
                                        return;
                                    case 134:
                                        pop(1);
                                        push(FLOAT);
                                        return;
                                    case 135:
                                    case 141:
                                        pop(1);
                                        push(DOUBLE);
                                        push(4194304);
                                        return;
                                    case 138:
                                        pop(2);
                                        push(DOUBLE);
                                        push(4194304);
                                        return;
                                    case 139:
                                    case 190:
                                    case 193:
                                        pop(1);
                                        push(INTEGER);
                                        return;
                                    case 143:
                                        pop(2);
                                        push(LONG);
                                        push(4194304);
                                        return;
                                    case 148:
                                    case 151:
                                    case 152:
                                        pop(4);
                                        push(INTEGER);
                                        return;
                                    case 168:
                                    case 169:
                                        throw new IllegalArgumentException("JSR/RET are not supported with computeFrames option");
                                    case 178:
                                        push(symbolTable, symbol.value);
                                        return;
                                    case 179:
                                        pop(symbol.value);
                                        return;
                                    case 180:
                                        pop(1);
                                        push(symbolTable, symbol.value);
                                        return;
                                    case 181:
                                        pop(symbol.value);
                                        pop();
                                        return;
                                    case 182:
                                    case 183:
                                    case 184:
                                    case 185:
                                        pop(symbol.value);
                                        if (i2 != 184) {
                                            int iPop19 = pop();
                                            if (i2 == 183 && symbol.name.charAt(0) == '<') {
                                                if (this.initializations == null) {
                                                    this.initializations = new int[2];
                                                }
                                                int length = this.initializations.length;
                                                int i9 = this.initializationCount;
                                                if (i9 >= length) {
                                                    int[] iArr = new int[Math.max(i9 + 1, length * 2)];
                                                    System.arraycopy(this.initializations, 0, iArr, 0, length);
                                                    this.initializations = iArr;
                                                }
                                                int[] iArr2 = this.initializations;
                                                int i10 = this.initializationCount;
                                                this.initializationCount = i10 + 1;
                                                iArr2[i10] = iPop19;
                                            }
                                        }
                                        push(symbolTable, symbol.value);
                                        return;
                                    case 186:
                                        pop(symbol.value);
                                        push(symbolTable, symbol.value);
                                        return;
                                    case 187:
                                        push(symbolTable.addUninitializedType(i3, symbol.value) | UNINITIALIZED_KIND);
                                        return;
                                    case 188:
                                        pop();
                                        switch (i3) {
                                            case 4:
                                                push(71303177);
                                                return;
                                            case 5:
                                                push(71303179);
                                                return;
                                            case 6:
                                                push(71303170);
                                                return;
                                            case 7:
                                                push(71303171);
                                                return;
                                            case 8:
                                                push(71303178);
                                                return;
                                            case 9:
                                                push(71303180);
                                                return;
                                            case 10:
                                                push(71303169);
                                                return;
                                            case 11:
                                                push(71303172);
                                                return;
                                            default:
                                                throw new IllegalArgumentException();
                                        }
                                    case 189:
                                        String str = symbol.value;
                                        pop();
                                        if (str.charAt(0) == '[') {
                                            push(symbolTable, "[".concat(str));
                                            return;
                                        } else {
                                            push(symbolTable.addType(str) | 75497472);
                                            return;
                                        }
                                    case 192:
                                        String str2 = symbol.value;
                                        pop();
                                        if (str2.charAt(0) == '[') {
                                            push(symbolTable, str2);
                                            return;
                                        } else {
                                            push(symbolTable.addType(str2) | 8388608);
                                            return;
                                        }
                                    default:
                                        switch (i2) {
                                            case 197:
                                                pop(i3);
                                                push(symbolTable, symbol.value);
                                                return;
                                            case 198:
                                            case 199:
                                                break;
                                            default:
                                                throw new IllegalArgumentException();
                                        }
                                        break;
                                }
                                pop(1);
                                return;
                        }
                }
        }
    }

    public final int getConcreteOutputType(int i2, int i3) {
        int i4 = (-67108864) & i2;
        int i5 = KIND_MASK & i2;
        if (i5 == 16777216) {
            int i6 = i4 + this.inputLocals[i2 & VALUE_MASK];
            if ((i2 & 1048576) == 0 || !(i6 == LONG || i6 == DOUBLE)) {
                return i6;
            }
            return 4194304;
        }
        if (i5 != 20971520) {
            return i2;
        }
        int i7 = i4 + this.inputStack[i3 - (i2 & VALUE_MASK)];
        if ((i2 & 1048576) == 0 || !(i7 == LONG || i7 == DOUBLE)) {
            return i7;
        }
        return 4194304;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003b  */
    /* JADX WARN: Code duplicated, block: B:22:0x0043  */
    /* JADX WARN: Code duplicated, block: B:23:0x004f A[LOOP:0: B:7:0x000d->B:23:0x004f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:25:0x0037 A[SYNTHETIC] */
    public final int getInitializedType(SymbolTable symbolTable, int i2) {
        int i3;
        int iAddType;
        if (i2 == UNINITIALIZED_THIS || ((-4194304) & i2) == UNINITIALIZED_KIND) {
            for (int i4 = 0; i4 < this.initializationCount; i4++) {
                int i5 = this.initializations[i4];
                int i6 = (-67108864) & i5;
                int i7 = KIND_MASK & i5;
                int i8 = i5 & VALUE_MASK;
                if (i7 == 16777216) {
                    i3 = this.inputLocals[i8];
                } else {
                    if (i7 == 20971520) {
                        int[] iArr = this.inputStack;
                        i3 = iArr[iArr.length - i8];
                    }
                    if (i2 == i5) {
                        if (i2 == UNINITIALIZED_THIS) {
                            iAddType = symbolTable.addType(symbolTable.className);
                        } else {
                            iAddType = symbolTable.addType(symbolTable.typeTable[i2 & VALUE_MASK].value);
                        }
                        return 8388608 | iAddType;
                    }
                }
                i5 = i3 + i6;
                if (i2 == i5) {
                    if (i2 == UNINITIALIZED_THIS) {
                        iAddType = symbolTable.addType(symbolTable.className);
                    } else {
                        iAddType = symbolTable.addType(symbolTable.typeTable[i2 & VALUE_MASK].value);
                    }
                    return 8388608 | iAddType;
                }
            }
        }
        return i2;
    }

    public final int getLocal(int i2) {
        int[] iArr = this.outputLocals;
        if (iArr == null || i2 >= iArr.length) {
            return i2 | 16777216;
        }
        int i3 = iArr[i2];
        if (i3 != 0) {
            return i3;
        }
        int i4 = 16777216 | i2;
        iArr[i2] = i4;
        return i4;
    }

    public final boolean merge(SymbolTable symbolTable, Frame frame, int i2) {
        boolean zMerge;
        int i3;
        int length = this.inputLocals.length;
        int length2 = this.inputStack.length;
        boolean zMerge2 = true;
        if (frame.inputLocals == null) {
            frame.inputLocals = new int[length];
            zMerge = true;
        } else {
            zMerge = false;
        }
        int i4 = 0;
        while (i4 < length) {
            int[] iArr = this.outputLocals;
            int initializedType = (iArr == null || i4 >= iArr.length || (i3 = iArr[i4]) == 0) ? this.inputLocals[i4] : getConcreteOutputType(i3, length2);
            if (this.initializations != null) {
                initializedType = getInitializedType(symbolTable, initializedType);
            }
            zMerge |= merge(symbolTable, initializedType, frame.inputLocals, i4);
            i4++;
        }
        if (i2 > 0) {
            for (int i5 = 0; i5 < length; i5++) {
                zMerge |= merge(symbolTable, this.inputLocals[i5], frame.inputLocals, i5);
            }
            if (frame.inputStack == null) {
                frame.inputStack = new int[1];
            } else {
                zMerge2 = zMerge;
            }
            return merge(symbolTable, i2, frame.inputStack, 0) | zMerge2;
        }
        int length3 = this.inputStack.length + this.outputStackStart;
        if (frame.inputStack == null) {
            frame.inputStack = new int[this.outputStackTop + length3];
        } else {
            zMerge2 = zMerge;
        }
        for (int i6 = 0; i6 < length3; i6++) {
            int initializedType2 = this.inputStack[i6];
            if (this.initializations != null) {
                initializedType2 = getInitializedType(symbolTable, initializedType2);
            }
            zMerge2 |= merge(symbolTable, initializedType2, frame.inputStack, i6);
        }
        for (int i7 = 0; i7 < this.outputStackTop; i7++) {
            int concreteOutputType = getConcreteOutputType(this.outputStack[i7], length2);
            if (this.initializations != null) {
                concreteOutputType = getInitializedType(symbolTable, concreteOutputType);
            }
            zMerge2 |= merge(symbolTable, concreteOutputType, frame.inputStack, length3 + i7);
        }
        return zMerge2;
    }

    public final int pop() {
        short s2 = this.outputStackTop;
        if (s2 <= 0) {
            short s3 = (short) (this.outputStackStart - 1);
            this.outputStackStart = s3;
            return (-s3) | 20971520;
        }
        int[] iArr = this.outputStack;
        short s4 = (short) (s2 - 1);
        this.outputStackTop = s4;
        return iArr[s4];
    }

    public final void pop(int i2) {
        short s2 = this.outputStackTop;
        if (s2 >= i2) {
            this.outputStackTop = (short) (s2 - i2);
        } else {
            this.outputStackStart = (short) (this.outputStackStart - (i2 - s2));
            this.outputStackTop = (short) 0;
        }
    }

    public final void pop(String str) {
        char cCharAt = str.charAt(0);
        if (cCharAt == '(') {
            pop((Type.getArgumentsAndReturnSizes(str) >> 2) - 1);
        } else if (cCharAt == 'J' || cCharAt == 'D') {
            pop(2);
        } else {
            pop(1);
        }
    }

    public final void push(int i2) {
        if (this.outputStack == null) {
            this.outputStack = new int[10];
        }
        int length = this.outputStack.length;
        short s2 = this.outputStackTop;
        if (s2 >= length) {
            int[] iArr = new int[Math.max(s2 + 1, length * 2)];
            System.arraycopy(this.outputStack, 0, iArr, 0, length);
            this.outputStack = iArr;
        }
        int[] iArr2 = this.outputStack;
        short s3 = this.outputStackTop;
        short s4 = (short) (s3 + 1);
        this.outputStackTop = s4;
        iArr2[s3] = i2;
        short s5 = (short) (this.outputStackStart + s4);
        Label label = this.owner;
        if (s5 > label.outputStackMax) {
            label.outputStackMax = s5;
        }
    }

    public final void push(SymbolTable symbolTable, String str) {
        int abstractTypeFromDescriptor = getAbstractTypeFromDescriptor(symbolTable, str, str.charAt(0) == '(' ? Type.getReturnTypeOffset(str) : 0);
        if (abstractTypeFromDescriptor != 0) {
            push(abstractTypeFromDescriptor);
            if (abstractTypeFromDescriptor == LONG || abstractTypeFromDescriptor == DOUBLE) {
                push(4194304);
            }
        }
    }

    public final void setInputFrameFromDescriptor(SymbolTable symbolTable, int i2, String str, int i3) {
        int i4;
        int[] iArr = new int[i3];
        this.inputLocals = iArr;
        this.inputStack = new int[0];
        if ((i2 & 8) == 0) {
            i4 = 1;
            if ((i2 & 262144) == 0) {
                iArr[0] = symbolTable.addType(symbolTable.className) | 8388608;
            } else {
                iArr[0] = UNINITIALIZED_THIS;
            }
        } else {
            i4 = 0;
        }
        for (Type type : Type.getArgumentTypes(str)) {
            int abstractTypeFromDescriptor = getAbstractTypeFromDescriptor(symbolTable, type.getDescriptor(), 0);
            int[] iArr2 = this.inputLocals;
            int i5 = i4 + 1;
            iArr2[i4] = abstractTypeFromDescriptor;
            if (abstractTypeFromDescriptor == LONG || abstractTypeFromDescriptor == DOUBLE) {
                i4 += 2;
                iArr2[i5] = 4194304;
            } else {
                i4 = i5;
            }
        }
        while (i4 < i3) {
            this.inputLocals[i4] = 4194304;
            i4++;
        }
    }

    public final void setLocal(int i2, int i3) {
        if (this.outputLocals == null) {
            this.outputLocals = new int[10];
        }
        int length = this.outputLocals.length;
        if (i2 >= length) {
            int[] iArr = new int[Math.max(i2 + 1, length * 2)];
            System.arraycopy(this.outputLocals, 0, iArr, 0, length);
            this.outputLocals = iArr;
        }
        this.outputLocals[i2] = i3;
    }
}
