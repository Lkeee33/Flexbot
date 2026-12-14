package org.objectweb.asm;

/* JADX INFO: loaded from: classes21.dex */
public final class Attribute {
    public byte[] content;
    public Attribute nextAttribute;
    public final String type;

    public static final class Set {
        private static final int SIZE_INCREMENT = 6;
        public Attribute[] data = new Attribute[6];
        public int size;

        public final void addAttributes(Attribute attribute) {
            while (attribute != null) {
                int i2 = 0;
                while (true) {
                    int i3 = this.size;
                    if (i2 >= i3) {
                        Attribute[] attributeArr = this.data;
                        if (i3 >= attributeArr.length) {
                            Attribute[] attributeArr2 = new Attribute[attributeArr.length + 6];
                            System.arraycopy(attributeArr, 0, attributeArr2, 0, i3);
                            this.data = attributeArr2;
                        }
                        Attribute[] attributeArr3 = this.data;
                        int i4 = this.size;
                        this.size = i4 + 1;
                        attributeArr3[i4] = attribute;
                        break;
                    }
                    if (this.data[i2].type.equals(attribute.type)) {
                        break;
                    } else {
                        i2++;
                    }
                }
                attribute = attribute.nextAttribute;
            }
        }
    }

    public Attribute(String str) {
        this.type = str;
    }

    public static int computeAttributesSize(SymbolTable symbolTable, int i2, int i3) {
        int i4;
        if ((i2 & 4096) == 0 || symbolTable.majorVersion >= 49) {
            i4 = 0;
        } else {
            symbolTable.addConstantUtf8("Synthetic");
            i4 = 6;
        }
        if (i3 != 0) {
            symbolTable.addConstantUtf8("Signature");
            i4 += 8;
        }
        if ((i2 & 131072) == 0) {
            return i4;
        }
        symbolTable.addConstantUtf8("Deprecated");
        return i4 + 6;
    }

    public static void putAttributes(SymbolTable symbolTable, int i2, int i3, ByteVector byteVector) {
        if ((i2 & 4096) != 0 && symbolTable.majorVersion < 49) {
            byteVector.putShort(symbolTable.addConstantUtf8("Synthetic"));
            byteVector.putInt(0);
        }
        if (i3 != 0) {
            byteVector.putShort(symbolTable.addConstantUtf8("Signature"));
            byteVector.putInt(2);
            byteVector.putShort(i3);
        }
        if ((i2 & 131072) != 0) {
            byteVector.putShort(symbolTable.addConstantUtf8("Deprecated"));
            byteVector.putInt(0);
        }
    }
}
