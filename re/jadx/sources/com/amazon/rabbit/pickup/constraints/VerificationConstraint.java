package com.amazon.rabbit.pickup.constraints;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VerificationConstraint.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0006HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/pickup/constraints/VerificationConstraint;", "", "type", "Lcom/amazon/rabbit/pickup/constraints/VerificationType;", "associatedItemIds", "", "", "<init>", "(Lcom/amazon/rabbit/pickup/constraints/VerificationType;Ljava/util/List;)V", "getType", "()Lcom/amazon/rabbit/pickup/constraints/VerificationType;", "getAssociatedItemIds", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VerificationConstraint {
    private final List<String> associatedItemIds;
    private final VerificationType type;

    public VerificationConstraint(VerificationType type, List<String> associatedItemIds) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(associatedItemIds, "associatedItemIds");
        this.type = type;
        this.associatedItemIds = associatedItemIds;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VerificationConstraint copy$default(VerificationConstraint verificationConstraint, VerificationType verificationType, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            verificationType = verificationConstraint.type;
        }
        if ((i2 & 2) != 0) {
            list = verificationConstraint.associatedItemIds;
        }
        return verificationConstraint.copy(verificationType, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final VerificationType getType() {
        return this.type;
    }

    public final List<String> component2() {
        return this.associatedItemIds;
    }

    public final VerificationConstraint copy(VerificationType type, List<String> associatedItemIds) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(associatedItemIds, "associatedItemIds");
        return new VerificationConstraint(type, associatedItemIds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VerificationConstraint)) {
            return false;
        }
        VerificationConstraint verificationConstraint = (VerificationConstraint) other;
        return this.type == verificationConstraint.type && Intrinsics.areEqual(this.associatedItemIds, verificationConstraint.associatedItemIds);
    }

    public final List<String> getAssociatedItemIds() {
        return this.associatedItemIds;
    }

    public final VerificationType getType() {
        return this.type;
    }

    public int hashCode() {
        return this.associatedItemIds.hashCode() + (this.type.hashCode() * 31);
    }

    public String toString() {
        return "VerificationConstraint(type=" + this.type + ", associatedItemIds=" + this.associatedItemIds + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
