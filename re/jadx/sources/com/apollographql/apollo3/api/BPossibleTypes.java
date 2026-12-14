package com.apollographql.apollo3.api;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BooleanExpression.kt */
/* JADX INFO: loaded from: classes26.dex */
public final class BPossibleTypes extends BTerm {
    public final Set<String> possibleTypes;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BPossibleTypes(Set<String> possibleTypes) {
        super(0);
        Intrinsics.checkNotNullParameter(possibleTypes, "possibleTypes");
        this.possibleTypes = possibleTypes;
    }

    public static BPossibleTypes copy$default(BPossibleTypes bPossibleTypes, Set possibleTypes, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            possibleTypes = bPossibleTypes.possibleTypes;
        }
        bPossibleTypes.getClass();
        Intrinsics.checkNotNullParameter(possibleTypes, "possibleTypes");
        return new BPossibleTypes(possibleTypes);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof BPossibleTypes) && Intrinsics.areEqual(this.possibleTypes, ((BPossibleTypes) obj).possibleTypes);
    }

    public final int hashCode() {
        return this.possibleTypes.hashCode();
    }

    public final String toString() {
        return "BPossibleTypes(possibleTypes=" + this.possibleTypes + ')';
    }
}
