package com.apollographql.apollo3.api.json;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JsonNumber.kt */
/* JADX INFO: loaded from: classes26.dex */
public final class JsonNumber {
    public final String value;

    public JsonNumber(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.value = value;
    }
}
