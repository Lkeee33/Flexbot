package com.google.inject.internal.asm;

import e.V1;

/* JADX INFO: renamed from: com.google.inject.internal.asm.$AnnotationWriter, reason: invalid class name */
/* JADX INFO: compiled from: AnnotationWriter.java */
/* JADX INFO: loaded from: classes15.dex */
public final class C$AnnotationWriter extends V1 {
    public static int computeAnnotationsSize(C$AnnotationWriter c$AnnotationWriter, C$AnnotationWriter c$AnnotationWriter2, C$AnnotationWriter c$AnnotationWriter3, C$AnnotationWriter c$AnnotationWriter4) {
        return 0;
    }

    public static int computeParameterAnnotationsSize(String str, C$AnnotationWriter[] c$AnnotationWriterArr, int i2) {
        int i3 = (i2 * 2) + 7;
        for (int i4 = 0; i4 < i2; i4++) {
            C$AnnotationWriter c$AnnotationWriter = c$AnnotationWriterArr[i4];
            i3 += 0;
        }
        return i3;
    }

    public static C$AnnotationWriter create(C$SymbolTable c$SymbolTable, int i2, C$TypePath c$TypePath, String str, C$AnnotationWriter c$AnnotationWriter) {
        C$ByteVector c$ByteVector = new C$ByteVector();
        C$TypeReference.putTarget(i2, c$ByteVector);
        C$TypePath.put(c$TypePath, c$ByteVector);
        throw null;
    }

    public static C$AnnotationWriter create(C$SymbolTable c$SymbolTable, String str, C$AnnotationWriter c$AnnotationWriter) {
        new C$ByteVector();
        throw null;
    }

    public static void putAnnotations(C$SymbolTable c$SymbolTable, C$AnnotationWriter c$AnnotationWriter, C$AnnotationWriter c$AnnotationWriter2, C$AnnotationWriter c$AnnotationWriter3, C$AnnotationWriter c$AnnotationWriter4, C$ByteVector c$ByteVector) {
    }

    public static void putParameterAnnotations(int i2, C$AnnotationWriter[] c$AnnotationWriterArr, int i3, C$ByteVector c$ByteVector) {
        int i4 = (i3 * 2) + 1;
        for (int i5 = 0; i5 < i3; i5++) {
            C$AnnotationWriter c$AnnotationWriter = c$AnnotationWriterArr[i5];
            i4 += 0;
        }
        c$ByteVector.putShort(i2);
        c$ByteVector.putInt(i4);
        c$ByteVector.putByte(i3);
        for (int i6 = 0; i6 < i3; i6++) {
            C$AnnotationWriter c$AnnotationWriter2 = c$AnnotationWriterArr[i6];
            c$ByteVector.putShort(0);
        }
    }

    public final int computeAnnotationsSize(String str) {
        throw null;
    }

    @Override // e.V1
    public final void visitEnd() {
        throw null;
    }
}
