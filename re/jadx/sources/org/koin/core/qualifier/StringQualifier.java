package org.koin.core.qualifier;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StringQualifier.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class StringQualifier implements Qualifier {
    public final String value;

    public StringQualifier(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.value = value;
    }

    public static StringQualifier copy$default(StringQualifier stringQualifier, String value, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            value = stringQualifier.value;
        }
        stringQualifier.getClass();
        Intrinsics.checkNotNullParameter(value, "value");
        return new StringQualifier(value);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof StringQualifier) && Intrinsics.areEqual(this.value, ((StringQualifier) obj).value);
    }

    @Override // org.koin.core.qualifier.Qualifier
    public final String getValue() {
        return this.value;
    }

    public final int hashCode() {
        return this.value.hashCode();
    }

    public final String toString() {
        return this.value;
    }
}
