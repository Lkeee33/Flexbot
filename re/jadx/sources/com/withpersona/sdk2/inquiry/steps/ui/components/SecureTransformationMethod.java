package com.withpersona.sdk2.inquiry.steps.ui.components;

import android.text.method.PasswordTransformationMethod;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InputMaskedTextComponent.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class SecureTransformationMethod extends PasswordTransformationMethod {
    public final String mask;

    /* JADX INFO: compiled from: InputMaskedTextComponent.kt */
    public static final class SecureCharSequence implements CharSequence {
        public final String mask;
        public final CharSequence source;

        public SecureCharSequence(String mask, CharSequence source) {
            Intrinsics.checkNotNullParameter(mask, "mask");
            Intrinsics.checkNotNullParameter(source, "source");
            this.mask = mask;
            this.source = source;
        }

        @Override // java.lang.CharSequence
        public final char charAt(int i2) {
            String str = this.mask;
            if (i2 >= str.length()) {
                return (char) 8226;
            }
            MaskChar.Companion companion = MaskChar.INSTANCE;
            char cCharAt = str.charAt(i2);
            companion.getClass();
            MaskChar maskCharFromChar = MaskChar.Companion.fromChar(cCharAt);
            if (maskCharFromChar instanceof MaskChar.Literal) {
                return ((MaskChar.Literal) maskCharFromChar).f158char;
            }
            return (char) 8226;
        }

        @Override // java.lang.CharSequence
        public final int length() {
            return this.source.length();
        }

        @Override // java.lang.CharSequence
        public final CharSequence subSequence(int i2, int i3) {
            return this.source.subSequence(i2, i3);
        }
    }

    public SecureTransformationMethod(String mask) {
        Intrinsics.checkNotNullParameter(mask, "mask");
        this.mask = mask;
    }

    @Override // android.text.method.PasswordTransformationMethod, android.text.method.TransformationMethod
    public final CharSequence getTransformation(CharSequence charSequence, View view) {
        return charSequence == null ? "" : new SecureCharSequence(this.mask, charSequence);
    }
}
