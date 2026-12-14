package org.objectweb.asm;

/* JADX INFO: loaded from: classes21.dex */
public final class AnnotationWriter {
    public final ByteVector annotation;
    public final AnnotationWriter nextAnnotation;
    public int numElementValuePairs;
    public final int numElementValuePairsOffset;
    public final AnnotationWriter previousAnnotation;
    public final SymbolTable symbolTable;
    public final boolean useNamedValues;

    public AnnotationWriter(SymbolTable symbolTable, boolean z2, ByteVector byteVector, AnnotationWriter annotationWriter) {
        this.symbolTable = symbolTable;
        this.useNamedValues = z2;
        this.annotation = byteVector;
        int i2 = byteVector.length;
        this.numElementValuePairsOffset = i2 == 0 ? -1 : i2 - 2;
        this.previousAnnotation = annotationWriter;
        if (annotationWriter != null) {
            annotationWriter.nextAnnotation = this;
        }
    }

    public static int computeAnnotationsSize(AnnotationWriter annotationWriter, AnnotationWriter annotationWriter2, AnnotationWriter annotationWriter3, AnnotationWriter annotationWriter4) {
        int iComputeAnnotationsSize = annotationWriter != null ? annotationWriter.computeAnnotationsSize("RuntimeVisibleAnnotations") : 0;
        if (annotationWriter2 != null) {
            iComputeAnnotationsSize += annotationWriter2.computeAnnotationsSize("RuntimeInvisibleAnnotations");
        }
        if (annotationWriter3 != null) {
            iComputeAnnotationsSize += annotationWriter3.computeAnnotationsSize("RuntimeVisibleTypeAnnotations");
        }
        return annotationWriter4 != null ? annotationWriter4.computeAnnotationsSize("RuntimeInvisibleTypeAnnotations") + iComputeAnnotationsSize : iComputeAnnotationsSize;
    }

    public static int computeParameterAnnotationsSize(String str, AnnotationWriter[] annotationWriterArr, int i2) {
        int iComputeAnnotationsSize = (i2 * 2) + 7;
        for (int i3 = 0; i3 < i2; i3++) {
            AnnotationWriter annotationWriter = annotationWriterArr[i3];
            iComputeAnnotationsSize += annotationWriter == null ? 0 : annotationWriter.computeAnnotationsSize(str) - 8;
        }
        return iComputeAnnotationsSize;
    }

    public static AnnotationWriter create(SymbolTable symbolTable, int i2, TypePath typePath, String str, AnnotationWriter annotationWriter) {
        ByteVector byteVector = new ByteVector();
        TypeReference.putTarget(i2, byteVector);
        TypePath.put(typePath, byteVector);
        byteVector.putShort(symbolTable.addConstantUtf8(str));
        byteVector.putShort(0);
        return new AnnotationWriter(symbolTable, true, byteVector, annotationWriter);
    }

    public static AnnotationWriter create(SymbolTable symbolTable, String str, AnnotationWriter annotationWriter) {
        ByteVector byteVector = new ByteVector();
        byteVector.putShort(symbolTable.addConstantUtf8(str));
        byteVector.putShort(0);
        return new AnnotationWriter(symbolTable, true, byteVector, annotationWriter);
    }

    public static void putAnnotations(SymbolTable symbolTable, AnnotationWriter annotationWriter, AnnotationWriter annotationWriter2, AnnotationWriter annotationWriter3, AnnotationWriter annotationWriter4, ByteVector byteVector) {
        if (annotationWriter != null) {
            annotationWriter.putAnnotations(symbolTable.addConstantUtf8("RuntimeVisibleAnnotations"), byteVector);
        }
        if (annotationWriter2 != null) {
            annotationWriter2.putAnnotations(symbolTable.addConstantUtf8("RuntimeInvisibleAnnotations"), byteVector);
        }
        if (annotationWriter3 != null) {
            annotationWriter3.putAnnotations(symbolTable.addConstantUtf8("RuntimeVisibleTypeAnnotations"), byteVector);
        }
        if (annotationWriter4 != null) {
            annotationWriter4.putAnnotations(symbolTable.addConstantUtf8("RuntimeInvisibleTypeAnnotations"), byteVector);
        }
    }

    public static void putParameterAnnotations(int i2, AnnotationWriter[] annotationWriterArr, int i3, ByteVector byteVector) {
        int iComputeAnnotationsSize = (i3 * 2) + 1;
        for (int i4 = 0; i4 < i3; i4++) {
            AnnotationWriter annotationWriter = annotationWriterArr[i4];
            iComputeAnnotationsSize += annotationWriter == null ? 0 : annotationWriter.computeAnnotationsSize(null) - 8;
        }
        byteVector.putShort(i2);
        byteVector.putInt(iComputeAnnotationsSize);
        byteVector.putByte(i3);
        for (int i5 = 0; i5 < i3; i5++) {
            int i6 = 0;
            AnnotationWriter annotationWriter2 = null;
            for (AnnotationWriter annotationWriter3 = annotationWriterArr[i5]; annotationWriter3 != null; annotationWriter3 = annotationWriter3.previousAnnotation) {
                annotationWriter3.visitEnd();
                i6++;
                annotationWriter2 = annotationWriter3;
            }
            byteVector.putShort(i6);
            while (annotationWriter2 != null) {
                ByteVector byteVector2 = annotationWriter2.annotation;
                byteVector.putByteArray(0, byteVector2.length, byteVector2.data);
                annotationWriter2 = annotationWriter2.nextAnnotation;
            }
        }
    }

    public final int computeAnnotationsSize(String str) {
        if (str != null) {
            this.symbolTable.addConstantUtf8(str);
        }
        int i2 = 8;
        while (this != null) {
            i2 += this.annotation.length;
            this = this.previousAnnotation;
        }
        return i2;
    }

    public final void putAnnotations(int i2, ByteVector byteVector) {
        int i3 = 2;
        AnnotationWriter annotationWriter = null;
        int i4 = 0;
        while (this != null) {
            this.visitEnd();
            i3 += this.annotation.length;
            i4++;
            annotationWriter = this;
            this = this.previousAnnotation;
        }
        byteVector.putShort(i2);
        byteVector.putInt(i3);
        byteVector.putShort(i4);
        while (annotationWriter != null) {
            ByteVector byteVector2 = annotationWriter.annotation;
            byteVector.putByteArray(0, byteVector2.length, byteVector2.data);
            annotationWriter = annotationWriter.nextAnnotation;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void visit(Object obj, String str) {
        this.numElementValuePairs++;
        boolean z2 = this.useNamedValues;
        SymbolTable symbolTable = this.symbolTable;
        ByteVector byteVector = this.annotation;
        if (z2) {
            byteVector.putShort(symbolTable.addConstantUtf8(str));
        }
        if (obj instanceof String) {
            byteVector.put12(115, symbolTable.addConstantUtf8((String) obj));
            return;
        }
        if (obj instanceof Byte) {
            byteVector.put12(66, symbolTable.addConstantIntegerOrFloat(3, ((Byte) obj).byteValue()).index);
            return;
        }
        if (obj instanceof Boolean) {
            byteVector.put12(90, symbolTable.addConstantIntegerOrFloat(3, ((Boolean) obj).booleanValue() ? 1 : 0).index);
            return;
        }
        if (obj instanceof Character) {
            byteVector.put12(67, symbolTable.addConstantIntegerOrFloat(3, ((Character) obj).charValue()).index);
            return;
        }
        if (obj instanceof Short) {
            byteVector.put12(83, symbolTable.addConstantIntegerOrFloat(3, ((Short) obj).shortValue()).index);
            return;
        }
        if (obj instanceof Type) {
            byteVector.put12(99, symbolTable.addConstantUtf8(((Type) obj).getDescriptor()));
            return;
        }
        int i2 = 0;
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            byteVector.put12(91, bArr.length);
            int length = bArr.length;
            while (i2 < length) {
                byteVector.put12(66, symbolTable.addConstantIntegerOrFloat(3, bArr[i2]).index);
                i2++;
            }
            return;
        }
        if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            byteVector.put12(91, zArr.length);
            int length2 = zArr.length;
            while (i2 < length2) {
                byteVector.put12(90, symbolTable.addConstantIntegerOrFloat(3, zArr[i2] ? 1 : 0).index);
                i2++;
            }
            return;
        }
        if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            byteVector.put12(91, sArr.length);
            int length3 = sArr.length;
            while (i2 < length3) {
                byteVector.put12(83, symbolTable.addConstantIntegerOrFloat(3, sArr[i2]).index);
                i2++;
            }
            return;
        }
        if (obj instanceof char[]) {
            char[] cArr = (char[]) obj;
            byteVector.put12(91, cArr.length);
            int length4 = cArr.length;
            while (i2 < length4) {
                byteVector.put12(67, symbolTable.addConstantIntegerOrFloat(3, cArr[i2]).index);
                i2++;
            }
            return;
        }
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            byteVector.put12(91, iArr.length);
            int length5 = iArr.length;
            while (i2 < length5) {
                byteVector.put12(73, symbolTable.addConstantIntegerOrFloat(3, iArr[i2]).index);
                i2++;
            }
            return;
        }
        if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            byteVector.put12(91, jArr.length);
            int length6 = jArr.length;
            while (i2 < length6) {
                byteVector.put12(74, symbolTable.addConstantLongOrDouble(5, jArr[i2]).index);
                i2++;
            }
            return;
        }
        if (obj instanceof float[]) {
            float[] fArr = (float[]) obj;
            byteVector.put12(91, fArr.length);
            int length7 = fArr.length;
            while (i2 < length7) {
                float f2 = fArr[i2];
                symbolTable.getClass();
                byteVector.put12(70, symbolTable.addConstantIntegerOrFloat(4, Float.floatToRawIntBits(f2)).index);
                i2++;
            }
            return;
        }
        if (!(obj instanceof double[])) {
            SymbolTable.Entry entryAddConstant = symbolTable.addConstant(obj);
            byteVector.put12(".s.IFJDCS".charAt(entryAddConstant.tag), entryAddConstant.index);
            return;
        }
        double[] dArr = (double[]) obj;
        byteVector.put12(91, dArr.length);
        int length8 = dArr.length;
        while (i2 < length8) {
            double d2 = dArr[i2];
            symbolTable.getClass();
            byteVector.put12(68, symbolTable.addConstantLongOrDouble(6, Double.doubleToRawLongBits(d2)).index);
            i2++;
        }
    }

    public final AnnotationWriter visitArray(String str) {
        this.numElementValuePairs++;
        boolean z2 = this.useNamedValues;
        SymbolTable symbolTable = this.symbolTable;
        ByteVector byteVector = this.annotation;
        if (z2) {
            byteVector.putShort(symbolTable.addConstantUtf8(str));
        }
        byteVector.put12(91, 0);
        return new AnnotationWriter(symbolTable, false, byteVector, null);
    }

    public final void visitEnd() {
        int i2 = this.numElementValuePairsOffset;
        if (i2 != -1) {
            byte[] bArr = this.annotation.data;
            int i3 = this.numElementValuePairs;
            bArr[i2] = (byte) (i3 >>> 8);
            bArr[i2 + 1] = (byte) i3;
        }
    }
}
