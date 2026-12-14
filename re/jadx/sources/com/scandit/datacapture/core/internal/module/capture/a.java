package com.scandit.datacapture.core.internal.module.capture;

import androidx.compose.material3.DatePickerDefaults$$ExternalSyntheticOutline0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes19.dex */
public final class a extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f5891a = new a();

    public a() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return DatePickerDefaults$$ExternalSyntheticOutline0.m("%02x", "format(...)", 1, new Object[]{Byte.valueOf(((Number) obj).byteValue())});
    }
}
