package org.objectweb.asm;

import a.a$$ExternalSyntheticOutline0;
import androidx.camera.view.PendingValue$$ExternalSyntheticOutline0;

/* JADX INFO: loaded from: classes21.dex */
public final class SymbolTable {
    public int bootstrapMethodCount;
    public ByteVector bootstrapMethods;
    public String className;
    public final ClassWriter classWriter;
    public int entryCount;
    public int majorVersion;
    public int typeCount;
    public Entry[] typeTable;
    public Entry[] entries = new Entry[256];
    public int constantPoolCount = 1;
    public final ByteVector constantPool = new ByteVector();

    public static class Entry extends Symbol {
        public final int hashCode;
        public Entry next;

        public Entry(int i2, int i3, long j2, int i4) {
            super(null, i2, null, i3, null, j2);
            this.hashCode = i4;
        }

        public Entry(int i2, int i3, String str, int i4) {
            super(null, i2, null, i3, str, 0L);
            this.hashCode = i4;
        }

        public Entry(int i2, int i3, String str, String str2, String str3, long j2, int i4) {
            super(str, i2, str2, i3, str3, j2);
            this.hashCode = i4;
        }

        public Entry(int i2, String str, String str2, int i3) {
            super(null, i2, str, 12, str2, 0L);
            this.hashCode = i3;
        }

        public Entry(long j2, String str, int i2, int i3) {
            super(null, i2, null, 129, str, j2);
            this.hashCode = i3;
        }
    }

    public SymbolTable(ClassWriter classWriter) {
        this.classWriter = classWriter;
    }

    private static int hash(int i2, int i3) {
        return (i2 + i3) & Integer.MAX_VALUE;
    }

    private static int hash(int i2, long j2) {
        return (i2 + ((int) j2) + ((int) (j2 >>> 32))) & Integer.MAX_VALUE;
    }

    private static int hash(int i2, String str) {
        return Integer.MAX_VALUE & (str.hashCode() + i2);
    }

    private static int hash(int i2, String str, int i3) {
        return Integer.MAX_VALUE & (str.hashCode() + i2 + i3);
    }

    private static int hash(int i2, String str, String str2) {
        return Integer.MAX_VALUE & ((str2.hashCode() * str.hashCode()) + i2);
    }

    private static int hash(int i2, String str, String str2, int i3) {
        return a$$ExternalSyntheticOutline0.m$1(i3, 1, str2.hashCode() * str.hashCode(), i2) & Integer.MAX_VALUE;
    }

    private static int hash(int i2, String str, String str2, String str3) {
        return Integer.MAX_VALUE & ((str3.hashCode() * str2.hashCode() * str.hashCode()) + i2);
    }

    private static int hash(int i2, String str, String str2, String str3, int i3) {
        return Integer.MAX_VALUE & ((str3.hashCode() * str2.hashCode() * str.hashCode() * i3) + i2);
    }

    public final Entry addBootstrapMethod(Handle handle, Object... objArr) {
        ByteVector byteVector = this.bootstrapMethods;
        if (byteVector == null) {
            byteVector = new ByteVector();
            this.bootstrapMethods = byteVector;
        }
        int length = objArr.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = addConstant(objArr[i2]).index;
        }
        int i3 = byteVector.length;
        byteVector.putShort(addConstantMethodHandle(handle.owner, handle.tag, handle.name, handle.descriptor, handle.isInterface).index);
        byteVector.putShort(length);
        for (int i4 = 0; i4 < length; i4++) {
            byteVector.putShort(iArr[i4]);
        }
        int i5 = byteVector.length - i3;
        int iHashCode = handle.hashCode();
        for (Object obj : objArr) {
            iHashCode ^= obj.hashCode();
        }
        int i6 = iHashCode & Integer.MAX_VALUE;
        byte[] bArr = this.bootstrapMethods.data;
        for (Entry entry = get(i6); entry != null; entry = entry.next) {
            if (entry.tag == 64 && entry.hashCode == i6) {
                int i7 = (int) entry.data;
                int i8 = 0;
                while (true) {
                    if (i8 >= i5) {
                        this.bootstrapMethods.length = i3;
                        return entry;
                    }
                    if (bArr[i3 + i8] != bArr[i7 + i8]) {
                        break;
                    }
                    i8++;
                }
            }
        }
        int i9 = this.bootstrapMethodCount;
        this.bootstrapMethodCount = i9 + 1;
        Entry entry2 = new Entry(i9, 64, i3, i6);
        put(entry2);
        return entry2;
    }

    public final Entry addConstant(Object obj) {
        if (obj instanceof Integer) {
            return addConstantIntegerOrFloat(3, ((Integer) obj).intValue());
        }
        if (obj instanceof Byte) {
            return addConstantIntegerOrFloat(3, ((Byte) obj).intValue());
        }
        if (obj instanceof Character) {
            return addConstantIntegerOrFloat(3, ((Character) obj).charValue());
        }
        if (obj instanceof Short) {
            return addConstantIntegerOrFloat(3, ((Short) obj).intValue());
        }
        if (obj instanceof Boolean) {
            return addConstantIntegerOrFloat(3, ((Boolean) obj).booleanValue() ? 1 : 0);
        }
        if (obj instanceof Float) {
            return addConstantIntegerOrFloat(4, Float.floatToRawIntBits(((Float) obj).floatValue()));
        }
        if (obj instanceof Long) {
            return addConstantLongOrDouble(5, ((Long) obj).longValue());
        }
        if (obj instanceof Double) {
            return addConstantLongOrDouble(6, Double.doubleToRawLongBits(((Double) obj).doubleValue()));
        }
        if (obj instanceof String) {
            return addConstantUtf8Reference(8, (String) obj);
        }
        if (obj instanceof Type) {
            Type type = (Type) obj;
            int i2 = type.sort;
            if (i2 == 12) {
                i2 = 10;
            }
            if (i2 == 10) {
                return addConstantUtf8Reference(7, type.valueBuffer.substring(type.valueBegin, type.valueEnd));
            }
            return i2 == 11 ? addConstantUtf8Reference(16, type.getDescriptor()) : addConstantUtf8Reference(7, type.getDescriptor());
        }
        if (obj instanceof Handle) {
            Handle handle = (Handle) obj;
            return addConstantMethodHandle(handle.owner, handle.tag, handle.name, handle.descriptor, handle.isInterface);
        }
        if (!(obj instanceof ConstantDynamic)) {
            throw new IllegalArgumentException(PendingValue$$ExternalSyntheticOutline0.m(obj, "value "));
        }
        ConstantDynamic constantDynamic = (ConstantDynamic) obj;
        return addConstantDynamicOrInvokeDynamicReference(17, addBootstrapMethod(constantDynamic.bootstrapMethod, constantDynamic.bootstrapMethodArguments).index, constantDynamic.name, constantDynamic.descriptor);
    }

    public final Entry addConstantDynamicOrInvokeDynamicReference(int i2, int i3, String str, String str2) {
        int iHash = hash(i2, str, str2, i3);
        for (Entry entry = get(iHash); entry != null; entry = entry.next) {
            if (entry.tag == i2 && entry.hashCode == iHash && entry.data == i3 && entry.name.equals(str) && entry.value.equals(str2)) {
                return entry;
            }
        }
        this.constantPool.put122(i2, i3, addConstantNameAndType(str, str2));
        int i4 = this.constantPoolCount;
        this.constantPoolCount = i4 + 1;
        Entry entry2 = new Entry(i4, i2, null, str, str2, i3, iHash);
        put(entry2);
        return entry2;
    }

    public final Entry addConstantIntegerOrFloat(int i2, int i3) {
        int iHash = hash(i2, i3);
        for (Entry entry = get(iHash); entry != null; entry = entry.next) {
            if (entry.tag == i2 && entry.hashCode == iHash && entry.data == i3) {
                return entry;
            }
        }
        ByteVector byteVector = this.constantPool;
        byteVector.putByte(i2);
        byteVector.putInt(i3);
        int i4 = this.constantPoolCount;
        this.constantPoolCount = i4 + 1;
        Entry entry2 = new Entry(i4, i2, i3, iHash);
        put(entry2);
        return entry2;
    }

    public final Entry addConstantLongOrDouble(int i2, long j2) {
        int iHash = hash(i2, j2);
        for (Entry entry = get(iHash); entry != null; entry = entry.next) {
            if (entry.tag == i2 && entry.hashCode == iHash && entry.data == j2) {
                return entry;
            }
        }
        int i3 = this.constantPoolCount;
        ByteVector byteVector = this.constantPool;
        byteVector.putByte(i2);
        int i4 = byteVector.length;
        int i5 = i4 + 8;
        if (i5 > byteVector.data.length) {
            byteVector.enlarge(8);
        }
        byte[] bArr = byteVector.data;
        int i6 = (int) (j2 >>> 32);
        bArr[i4] = (byte) (i6 >>> 24);
        bArr[i4 + 1] = (byte) (i6 >>> 16);
        bArr[i4 + 2] = (byte) (i6 >>> 8);
        bArr[i4 + 3] = (byte) i6;
        int i7 = (int) j2;
        bArr[i4 + 4] = (byte) (i7 >>> 24);
        bArr[i4 + 5] = (byte) (i7 >>> 16);
        bArr[i4 + 6] = (byte) (i7 >>> 8);
        bArr[i4 + 7] = (byte) i7;
        byteVector.length = i5;
        this.constantPoolCount += 2;
        Entry entry2 = new Entry(i3, i2, j2, iHash);
        put(entry2);
        return entry2;
    }

    public final Entry addConstantMemberReference(int i2, String str, String str2, String str3) {
        int iHash = hash(i2, str, str2, str3);
        for (Entry entry = get(iHash); entry != null; entry = entry.next) {
            if (entry.tag == i2 && entry.hashCode == iHash && entry.owner.equals(str) && entry.name.equals(str2) && entry.value.equals(str3)) {
                return entry;
            }
        }
        this.constantPool.put122(i2, addConstantUtf8Reference(7, str).index, addConstantNameAndType(str2, str3));
        int i3 = this.constantPoolCount;
        this.constantPoolCount = i3 + 1;
        Entry entry2 = new Entry(i3, i2, str, str2, str3, 0L, iHash);
        put(entry2);
        return entry2;
    }

    public final Entry addConstantMethodHandle(String str, int i2, String str2, String str3, boolean z2) {
        int iHash = hash(15, str, str2, str3, i2);
        for (Entry entry = get(iHash); entry != null; entry = entry.next) {
            if (entry.tag == 15 && entry.hashCode == iHash && entry.data == i2 && entry.owner.equals(str) && entry.name.equals(str2) && entry.value.equals(str3)) {
                return entry;
            }
        }
        ByteVector byteVector = this.constantPool;
        if (i2 <= 4) {
            byteVector.put112(i2, addConstantMemberReference(9, str, str2, str3).index);
        } else {
            byteVector.put112(i2, addConstantMemberReference(z2 ? 11 : 10, str, str2, str3).index);
        }
        int i3 = this.constantPoolCount;
        this.constantPoolCount = i3 + 1;
        Entry entry2 = new Entry(i3, 15, str, str2, str3, i2, iHash);
        put(entry2);
        return entry2;
    }

    public final int addConstantNameAndType(String str, String str2) {
        int iHash = hash(12, str, str2);
        for (Entry entry = get(iHash); entry != null; entry = entry.next) {
            if (entry.tag == 12 && entry.hashCode == iHash && entry.name.equals(str) && entry.value.equals(str2)) {
                return entry.index;
            }
        }
        this.constantPool.put122(12, addConstantUtf8(str), addConstantUtf8(str2));
        int i2 = this.constantPoolCount;
        this.constantPoolCount = i2 + 1;
        put(new Entry(i2, str, str2, iHash));
        return i2;
    }

    public final int addConstantUtf8(String str) {
        int iHash = hash(1, str);
        for (Entry entry = get(iHash); entry != null; entry = entry.next) {
            if (entry.tag == 1 && entry.hashCode == iHash && entry.value.equals(str)) {
                return entry.index;
            }
        }
        ByteVector byteVector = this.constantPool;
        byteVector.putByte(1);
        int length = str.length();
        if (length > 65535) {
            throw new IllegalArgumentException("UTF8 string too large");
        }
        int i2 = byteVector.length;
        int i3 = i2 + 2;
        if (i3 + length > byteVector.data.length) {
            byteVector.enlarge(length + 2);
        }
        byte[] bArr = byteVector.data;
        bArr[i2] = (byte) (length >>> 8);
        bArr[i2 + 1] = (byte) length;
        int i4 = 0;
        while (i4 < length) {
            char cCharAt = str.charAt(i4);
            if (cCharAt < 1 || cCharAt > 127) {
                byteVector.length = i3;
                byteVector.encodeUtf8(i4, 65535, str);
                int i5 = this.constantPoolCount;
                this.constantPoolCount = i5 + 1;
                put(new Entry(i5, 1, str, iHash));
                return i5;
            }
            bArr[i3] = (byte) cCharAt;
            i4++;
            i3++;
        }
        byteVector.length = i3;
        int i6 = this.constantPoolCount;
        this.constantPoolCount = i6 + 1;
        put(new Entry(i6, 1, str, iHash));
        return i6;
    }

    public final Entry addConstantUtf8Reference(int i2, String str) {
        int iHash = hash(i2, str);
        for (Entry entry = get(iHash); entry != null; entry = entry.next) {
            if (entry.tag == i2 && entry.hashCode == iHash && entry.value.equals(str)) {
                return entry;
            }
        }
        this.constantPool.put12(i2, addConstantUtf8(str));
        int i3 = this.constantPoolCount;
        this.constantPoolCount = i3 + 1;
        Entry entry2 = new Entry(i3, i2, str, iHash);
        put(entry2);
        return entry2;
    }

    public final int addMergedType(int i2, int i3) {
        long j2;
        long j3;
        if (i2 < i3) {
            j2 = i2;
            j3 = i3;
        } else {
            j2 = i3;
            j3 = i2;
        }
        long j4 = j2 | (j3 << 32);
        int iHash = hash(130, i2 + i3);
        for (Entry entry = get(iHash); entry != null; entry = entry.next) {
            if (entry.tag == 130 && entry.hashCode == iHash && entry.data == j4) {
                return entry.info;
            }
        }
        Entry[] entryArr = this.typeTable;
        String strReplace = entryArr[i2].value;
        String str = entryArr[i3].value;
        ClassLoader classLoader = ClassWriter.class.getClassLoader();
        try {
            Class<?> cls = Class.forName(strReplace.replace('/', '.'), false, classLoader);
            try {
                Class<?> cls2 = Class.forName(str.replace('/', '.'), false, classLoader);
                if (!cls.isAssignableFrom(cls2)) {
                    if (cls2.isAssignableFrom(cls)) {
                        strReplace = str;
                    } else if (cls.isInterface() || cls2.isInterface()) {
                        strReplace = "java/lang/Object";
                    } else {
                        do {
                            cls = cls.getSuperclass();
                        } while (!cls.isAssignableFrom(cls2));
                        strReplace = cls.getName().replace('.', '/');
                    }
                }
                int iAddType = addType(strReplace);
                Entry entry2 = new Entry(this.typeCount, 130, j4, iHash);
                put(entry2);
                entry2.info = iAddType;
                return iAddType;
            } catch (ClassNotFoundException e2) {
                throw new TypeNotPresentException(str, e2);
            }
        } catch (ClassNotFoundException e3) {
            throw new TypeNotPresentException(strReplace, e3);
        }
    }

    public final int addType(String str) {
        int iHash = hash(128, str);
        for (Entry entry = get(iHash); entry != null; entry = entry.next) {
            if (entry.tag == 128 && entry.hashCode == iHash && entry.value.equals(str)) {
                return entry.index;
            }
        }
        return addTypeInternal(new Entry(this.typeCount, 128, str, iHash));
    }

    public final int addTypeInternal(Entry entry) {
        if (this.typeTable == null) {
            this.typeTable = new Entry[16];
        }
        int i2 = this.typeCount;
        Entry[] entryArr = this.typeTable;
        if (i2 == entryArr.length) {
            Entry[] entryArr2 = new Entry[entryArr.length * 2];
            System.arraycopy(entryArr, 0, entryArr2, 0, entryArr.length);
            this.typeTable = entryArr2;
        }
        Entry[] entryArr3 = this.typeTable;
        int i3 = this.typeCount;
        this.typeCount = i3 + 1;
        entryArr3[i3] = entry;
        put(entry);
        return entry.index;
    }

    public final int addUninitializedType(int i2, String str) {
        int iHash = hash(129, str, i2);
        for (Entry entry = get(iHash); entry != null; entry = entry.next) {
            if (entry.tag == 129 && entry.hashCode == iHash && entry.data == i2 && entry.value.equals(str)) {
                return entry.index;
            }
        }
        return addTypeInternal(new Entry(i2, str, this.typeCount, iHash));
    }

    public final Entry get(int i2) {
        Entry[] entryArr = this.entries;
        return entryArr[i2 % entryArr.length];
    }

    public final void put(Entry entry) {
        int i2 = this.entryCount;
        Entry[] entryArr = this.entries;
        if (i2 > (entryArr.length * 3) / 4) {
            int length = entryArr.length;
            int i3 = (length * 2) + 1;
            Entry[] entryArr2 = new Entry[i3];
            for (int i4 = length - 1; i4 >= 0; i4--) {
                Entry entry2 = this.entries[i4];
                while (entry2 != null) {
                    int i5 = entry2.hashCode % i3;
                    Entry entry3 = entry2.next;
                    entry2.next = entryArr2[i5];
                    entryArr2[i5] = entry2;
                    entry2 = entry3;
                }
            }
            this.entries = entryArr2;
        }
        this.entryCount++;
        int i6 = entry.hashCode;
        Entry[] entryArr3 = this.entries;
        int length2 = i6 % entryArr3.length;
        entry.next = entryArr3[length2];
        entryArr3[length2] = entry;
    }
}
