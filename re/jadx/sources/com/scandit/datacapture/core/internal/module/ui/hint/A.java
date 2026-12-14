package com.scandit.datacapture.core.internal.module.ui.hint;

import com.scandit.datacapture.core.internal.module.ui.NativeHintAlignment;
import com.scandit.datacapture.core.internal.module.ui.NativeHintIcon;

/* JADX INFO: loaded from: classes19.dex */
public abstract /* synthetic */ class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f6845a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int[] f6846b;

    static {
        int[] iArr = new int[NativeHintAlignment.values().length];
        try {
            iArr[NativeHintAlignment.START.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[NativeHintAlignment.CENTER.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[NativeHintAlignment.END.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f6845a = iArr;
        int[] iArr2 = new int[NativeHintIcon.values().length];
        try {
            iArr2[NativeHintIcon.NONE.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[NativeHintIcon.RESOURCE.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        f6846b = iArr2;
    }
}
