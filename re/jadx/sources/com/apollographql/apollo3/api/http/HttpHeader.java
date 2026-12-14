package com.apollographql.apollo3.api.http;

import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Http.kt */
/* JADX INFO: loaded from: classes26.dex */
public final class HttpHeader {
    public final String name;
    public final String value;

    public HttpHeader(String name, String value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        this.name = name;
        this.value = value;
    }

    public static HttpHeader copy$default(HttpHeader httpHeader, String name, String value, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            name = httpHeader.name;
        }
        if ((i2 & 2) != 0) {
            value = httpHeader.value;
        }
        httpHeader.getClass();
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        return new HttpHeader(name, value);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HttpHeader)) {
            return false;
        }
        HttpHeader httpHeader = (HttpHeader) obj;
        return Intrinsics.areEqual(this.name, httpHeader.name) && Intrinsics.areEqual(this.value, httpHeader.value);
    }

    public final int hashCode() {
        return this.value.hashCode() + (this.name.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HttpHeader(name=");
        sb.append(this.name);
        sb.append(", value=");
        return TwilightCalculator$$ExternalSyntheticOutline0.m(')', this.value, sb);
    }
}
