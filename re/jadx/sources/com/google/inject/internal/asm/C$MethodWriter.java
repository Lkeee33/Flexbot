package com.google.inject.internal.asm;

import e.V1;

/* JADX INFO: renamed from: com.google.inject.internal.asm.$MethodWriter, reason: invalid class name */
/* JADX INFO: compiled from: MethodWriter.java */
/* JADX INFO: loaded from: classes15.dex */
public final class C$MethodWriter extends C$MethodVisitor {
    static final int COMPUTE_ALL_FRAMES = 4;
    static final int COMPUTE_INSERTED_FRAMES = 3;
    static final int COMPUTE_MAX_STACK_AND_LOCAL = 1;
    static final int COMPUTE_MAX_STACK_AND_LOCAL_FROM_FRAMES = 2;
    static final int COMPUTE_NOTHING = 0;
    private static final int NA = 0;
    private static final int[] STACK_SIZE_DELTA = {0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 1, 1, 1, 2, 2, 1, 1, 1, 0, 0, 1, 2, 1, 2, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, 0, -1, 0, -1, -1, -1, -1, -1, -2, -1, -2, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -3, -4, -3, -4, -3, -3, -3, -3, -1, -2, 1, 1, 1, 2, 2, 2, 0, -1, -2, -1, -2, -1, -2, -1, -2, -1, -2, -1, -2, -1, -2, -1, -2, -1, -2, -1, -2, 0, 0, 0, 0, -1, -1, -1, -1, -1, -1, -1, -2, -1, -2, -1, -2, 0, 1, 0, 1, -1, -1, 0, 0, 1, 1, -1, 0, -1, 0, 0, 0, -3, -1, -1, -3, -3, -1, -1, -1, -1, -1, -1, -2, -2, -2, -2, -2, -2, -2, -2, 0, 1, 0, -1, -1, -1, -2, -1, -2, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, -1, -1, 0, 0, -1, -1, 0, 0};

    @Override // com.google.inject.internal.asm.C$MethodVisitor
    public final V1 visitInsnAnnotation(int i2, C$TypePath c$TypePath, String str, boolean z2) {
        if (z2) {
            throw null;
        }
        throw null;
    }

    @Override // com.google.inject.internal.asm.C$MethodVisitor
    public final void visitInvokeDynamicInsn(String str, String str2, C$Handle c$Handle, Object... objArr) {
        throw null;
    }

    @Override // com.google.inject.internal.asm.C$MethodVisitor
    public final void visitLdcInsn(Object obj) {
        throw null;
    }

    @Override // com.google.inject.internal.asm.C$MethodVisitor
    public final V1 visitLocalVariableAnnotation(int i2, C$TypePath c$TypePath, C$Label[] c$LabelArr, C$Label[] c$LabelArr2, int[] iArr, String str, boolean z2) {
        C$ByteVector c$ByteVector = new C$ByteVector();
        c$ByteVector.putByte(i2 >>> 24);
        c$ByteVector.putShort(c$LabelArr.length);
        for (int i3 = 0; i3 < c$LabelArr.length; i3++) {
            c$LabelArr[i3].getClass();
            c$ByteVector.putShort(0);
            c$LabelArr2[i3].getClass();
            c$LabelArr[i3].getClass();
            c$ByteVector.putShort(0);
            c$ByteVector.putShort(iArr[i3]);
        }
        C$TypePath.put(c$TypePath, c$ByteVector);
        throw null;
    }

    @Override // com.google.inject.internal.asm.C$MethodVisitor
    public final void visitMethodInsn(String str, int i2, String str2, String str3, boolean z2) {
        throw null;
    }

    @Override // com.google.inject.internal.asm.C$MethodVisitor
    public final void visitParameter(int i2, String str) {
        str.getClass();
        throw null;
    }

    @Override // com.google.inject.internal.asm.C$MethodVisitor
    public final V1 visitTryCatchAnnotation(int i2, C$TypePath c$TypePath, String str, boolean z2) {
        return z2 ? C$AnnotationWriter.create(null, i2, c$TypePath, str, null) : C$AnnotationWriter.create(null, i2, c$TypePath, str, null);
    }

    @Override // com.google.inject.internal.asm.C$MethodVisitor
    public final V1 visitTypeAnnotation(int i2, C$TypePath c$TypePath, String str, boolean z2) {
        return z2 ? C$AnnotationWriter.create(null, i2, c$TypePath, str, null) : C$AnnotationWriter.create(null, i2, c$TypePath, str, null);
    }
}
