package com.apollographql.apollo3.api;

import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BooleanExpression.kt */
/* JADX INFO: loaded from: classes26.dex */
public final class BLabel extends BTerm {
    public final String label;

    public BLabel(String str) {
        super(0);
        this.label = str;
    }

    public static BLabel copy$default(BLabel bLabel, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = bLabel.label;
        }
        bLabel.getClass();
        return new BLabel(str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof BLabel) && Intrinsics.areEqual(this.label, ((BLabel) obj).label);
    }

    public final int hashCode() {
        String str = this.label;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return TwilightCalculator$$ExternalSyntheticOutline0.m(')', this.label, new StringBuilder("BLabel(label="));
    }
}
