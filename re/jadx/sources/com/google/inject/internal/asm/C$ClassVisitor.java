package com.google.inject.internal.asm;

import e.V1;

/* JADX INFO: renamed from: com.google.inject.internal.asm.$ClassVisitor, reason: invalid class name */
/* JADX INFO: compiled from: ClassVisitor.java */
/* JADX INFO: loaded from: classes15.dex */
public abstract class C$ClassVisitor {
    public final int api;

    public C$ClassVisitor() {
        this.api = 589824;
    }

    public C$ClassVisitor(int i2) {
        this.api = i2;
    }

    public V1 visitTypeAnnotation() {
        if (this.api >= 327680) {
            return null;
        }
        throw new UnsupportedOperationException("TypeAnnotation requires ASM5");
    }
}
