package com.apollographql.apollo3.api;

import androidx.appcompat.widget.SuggestionsAdapter$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BooleanExpression.kt */
/* JADX INFO: loaded from: classes26.dex */
public final class BVariable extends BTerm {
    public final Boolean defaultValue;
    public final String name;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BVariable(String name, Boolean bool) {
        super(0);
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.defaultValue = bool;
    }

    public static BVariable copy$default(BVariable bVariable, String name, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            name = bVariable.name;
        }
        bVariable.getClass();
        Intrinsics.checkNotNullParameter(name, "name");
        return new BVariable(name, bVariable.defaultValue);
    }

    public static BVariable copy$default(BVariable bVariable, String name, Boolean bool, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            name = bVariable.name;
        }
        if ((i2 & 2) != 0) {
            bool = bVariable.defaultValue;
        }
        bVariable.getClass();
        Intrinsics.checkNotNullParameter(name, "name");
        return new BVariable(name, bool);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BVariable)) {
            return false;
        }
        BVariable bVariable = (BVariable) obj;
        return Intrinsics.areEqual(this.name, bVariable.name) && Intrinsics.areEqual(this.defaultValue, bVariable.defaultValue);
    }

    public final int hashCode() {
        int iHashCode = this.name.hashCode() * 31;
        Boolean bool = this.defaultValue;
        return iHashCode + (bool == null ? 0 : bool.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BVariable(name=");
        sb.append(this.name);
        sb.append(", defaultValue=");
        return SuggestionsAdapter$$ExternalSyntheticOutline0.m(sb, this.defaultValue, ')');
    }
}
