package com.google.inject.internal.asm;

/* JADX INFO: renamed from: com.google.inject.internal.asm.$TypeReference, reason: invalid class name */
/* JADX INFO: compiled from: TypeReference.java */
/* JADX INFO: loaded from: classes15.dex */
public final class C$TypeReference {
    public static final int CAST = 71;
    public static final int CLASS_EXTENDS = 16;
    public static final int CLASS_TYPE_PARAMETER = 0;
    public static final int CLASS_TYPE_PARAMETER_BOUND = 17;
    public static final int CONSTRUCTOR_INVOCATION_TYPE_ARGUMENT = 72;
    public static final int CONSTRUCTOR_REFERENCE = 69;
    public static final int CONSTRUCTOR_REFERENCE_TYPE_ARGUMENT = 74;
    public static final int EXCEPTION_PARAMETER = 66;
    public static final int FIELD = 19;
    public static final int INSTANCEOF = 67;
    public static final int LOCAL_VARIABLE = 64;
    public static final int METHOD_FORMAL_PARAMETER = 22;
    public static final int METHOD_INVOCATION_TYPE_ARGUMENT = 73;
    public static final int METHOD_RECEIVER = 21;
    public static final int METHOD_REFERENCE = 70;
    public static final int METHOD_REFERENCE_TYPE_ARGUMENT = 75;
    public static final int METHOD_RETURN = 20;
    public static final int METHOD_TYPE_PARAMETER = 1;
    public static final int METHOD_TYPE_PARAMETER_BOUND = 18;
    public static final int NEW = 68;
    public static final int RESOURCE_VARIABLE = 65;
    public static final int THROWS = 23;

    public static C$TypeReference newExceptionReference(int i2) {
        return new C$TypeReference();
    }

    public static C$TypeReference newFormalParameterReference(int i2) {
        return new C$TypeReference();
    }

    public static C$TypeReference newSuperTypeReference(int i2) {
        return new C$TypeReference();
    }

    public static C$TypeReference newTryCatchReference(int i2) {
        return new C$TypeReference();
    }

    public static C$TypeReference newTypeArgumentReference(int i2, int i3) {
        return new C$TypeReference();
    }

    public static C$TypeReference newTypeParameterBoundReference(int i2, int i3, int i4) {
        return new C$TypeReference();
    }

    public static C$TypeReference newTypeParameterReference(int i2, int i3) {
        return new C$TypeReference();
    }

    public static C$TypeReference newTypeReference(int i2) {
        return new C$TypeReference();
    }

    public static void putTarget(int i2, C$ByteVector c$ByteVector) {
        int i3 = i2 >>> 24;
        if (i3 != 0 && i3 != 1) {
            switch (i3) {
                case 16:
                case 17:
                case 18:
                case 23:
                    break;
                case 19:
                case 20:
                case 21:
                    c$ByteVector.putByte(i3);
                    return;
                case 22:
                    break;
                default:
                    switch (i3) {
                        case 66:
                        case 67:
                        case 68:
                        case 69:
                        case 70:
                            break;
                        case 71:
                        case 72:
                        case 73:
                        case 74:
                        case 75:
                            c$ByteVector.putInt(i2);
                            return;
                        default:
                            throw new IllegalArgumentException();
                    }
                    break;
            }
            int i4 = (i2 & 16776960) >> 8;
            int i5 = c$ByteVector.length;
            int i6 = i5 + 3;
            if (i6 > c$ByteVector.data.length) {
                c$ByteVector.enlarge(3);
            }
            byte[] bArr = c$ByteVector.data;
            bArr[i5] = (byte) i3;
            bArr[i5 + 1] = (byte) (i4 >>> 8);
            bArr[i5 + 2] = (byte) i4;
            c$ByteVector.length = i6;
            return;
        }
        c$ByteVector.putShort(i2 >>> 16);
    }
}
