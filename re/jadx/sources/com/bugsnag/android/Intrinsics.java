package com.bugsnag.android;

/* JADX INFO: loaded from: classes27.dex */
public class Intrinsics {
    public static boolean isEmpty(CharSequence charSequence) {
        return charSequence == null || charSequence.length() == 0;
    }
}
