package org.objectweb.asm;

/* JADX INFO: loaded from: classes21.dex */
public abstract class MethodVisitor {
    private static final String REQUIRES_ASM5 = "This feature requires ASM5";
    public MethodWriter mv;

    public abstract void visitMethodInsn(String str, int i2, String str2, String str3, boolean z2);

    public abstract void visitTypeInsn(int i2, String str);
}
