package com.scandit.datacapture.core.ui.style;

import androidx.annotation.ColorInt;
import com.amazon.nav.triprequest.GraphLocation$$ExternalSyntheticOutline0;
import com.scandit.datacapture.core.internal.module.extensions.a;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes19.dex */
public final class Brush {
    public static final Companion Companion = new Companion();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7558b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f7559c;

    public static final class Companion {
        @JvmStatic
        public static Brush transparent() {
            return new Brush(0, 0, 0.0f);
        }
    }

    public Brush(@ColorInt int i2, @ColorInt int i3, float f2) {
        this.f7557a = i2;
        this.f7558b = i3;
        this.f7559c = f2;
    }

    @JvmStatic
    public static final Brush transparent() {
        Companion.getClass();
        return Companion.transparent();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(Brush.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.scandit.datacapture.core.ui.style.Brush");
        Brush brush = (Brush) obj;
        return this.f7557a == brush.f7557a && this.f7558b == brush.f7558b && this.f7559c == brush.f7559c;
    }

    public final int hashCode() {
        return Float.hashCode(this.f7559c) + (((this.f7557a * 31) + this.f7558b) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Brush{fillColor=");
        char[] cArr = new char[9];
        int i2 = this.f7557a;
        for (int i3 = 8; i3 > 0; i3--) {
            cArr[i3] = a.f6266a[i2 & 15].charValue();
            i2 >>>= 4;
        }
        cArr[0] = '#';
        sb.append(new String(cArr));
        sb.append(", strokeColor=");
        char[] cArr2 = new char[9];
        int i4 = this.f7558b;
        for (int i5 = 8; i5 > 0; i5--) {
            cArr2[i5] = a.f6266a[i4 & 15].charValue();
            i4 >>>= 4;
        }
        cArr2[0] = '#';
        sb.append(new String(cArr2));
        sb.append(", strokeWidth=");
        return GraphLocation$$ExternalSyntheticOutline0.m(sb, this.f7559c, AbstractJsonLexerKt.END_OBJ);
    }
}
