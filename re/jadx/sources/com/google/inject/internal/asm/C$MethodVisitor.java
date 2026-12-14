package com.google.inject.internal.asm;

import e.V1;

/* JADX INFO: renamed from: com.google.inject.internal.asm.$MethodVisitor, reason: invalid class name */
/* JADX INFO: compiled from: MethodVisitor.java */
/* JADX INFO: loaded from: classes15.dex */
public abstract class C$MethodVisitor {
    private static final String REQUIRES_ASM5 = "This feature requires ASM5";
    public final int api = 589824;

    public V1 visitInsnAnnotation(int i2, C$TypePath c$TypePath, String str, boolean z2) {
        if (this.api >= 327680) {
            return null;
        }
        throw new UnsupportedOperationException(REQUIRES_ASM5);
    }

    public void visitInvokeDynamicInsn(String str, String str2, C$Handle c$Handle, Object... objArr) {
        if (this.api < 327680) {
            throw new UnsupportedOperationException(REQUIRES_ASM5);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001b, code lost:
    
        if (r0 != 11) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void visitLdcInsn(java.lang.Object r3) {
        /*
            r2 = this;
            r0 = 327680(0x50000, float:4.59177E-40)
            int r2 = r2.api
            if (r2 >= r0) goto L26
            boolean r0 = r3 instanceof com.google.inject.internal.asm.C$Handle
            if (r0 != 0) goto L1e
            boolean r0 = r3 instanceof com.google.inject.internal.asm.C$Type
            if (r0 == 0) goto L26
            r0 = r3
            com.google.inject.internal.asm.$Type r0 = (com.google.inject.internal.asm.C$Type) r0
            int r0 = r0.sort
            r1 = 12
            if (r0 != r1) goto L19
            r0 = 10
        L19:
            r1 = 11
            if (r0 == r1) goto L1e
            goto L26
        L1e:
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r3 = "This feature requires ASM5"
            r2.<init>(r3)
            throw r2
        L26:
            r0 = 458752(0x70000, float:6.42848E-40)
            if (r2 >= r0) goto L37
            boolean r2 = r3 instanceof com.google.inject.internal.asm.C$ConstantDynamic
            if (r2 != 0) goto L2f
            goto L37
        L2f:
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r3 = "This feature requires ASM7"
            r2.<init>(r3)
            throw r2
        L37:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.inject.internal.asm.C$MethodVisitor.visitLdcInsn(java.lang.Object):void");
    }

    public V1 visitLocalVariableAnnotation(int i2, C$TypePath c$TypePath, C$Label[] c$LabelArr, C$Label[] c$LabelArr2, int[] iArr, String str, boolean z2) {
        if (this.api >= 327680) {
            return null;
        }
        throw new UnsupportedOperationException(REQUIRES_ASM5);
    }

    public void visitMethodInsn(String str, int i2, String str2, String str3, boolean z2) {
        int i3 = this.api;
        if (i3 >= 327680 || (i2 & 256) != 0) {
            return;
        }
        if (z2 != (i2 == 185)) {
            throw new UnsupportedOperationException("INVOKESPECIAL/STATIC on interfaces requires ASM5");
        }
        visitMethodInsn(str, (i3 < 327680 ? 256 : 0) | i2, str2, str3, i2 == 185);
    }

    public void visitParameter(int i2, String str) {
        if (this.api < 327680) {
            throw new UnsupportedOperationException(REQUIRES_ASM5);
        }
    }

    public V1 visitTryCatchAnnotation(int i2, C$TypePath c$TypePath, String str, boolean z2) {
        if (this.api >= 327680) {
            return null;
        }
        throw new UnsupportedOperationException(REQUIRES_ASM5);
    }

    public V1 visitTypeAnnotation(int i2, C$TypePath c$TypePath, String str, boolean z2) {
        if (this.api >= 327680) {
            return null;
        }
        throw new UnsupportedOperationException(REQUIRES_ASM5);
    }
}
