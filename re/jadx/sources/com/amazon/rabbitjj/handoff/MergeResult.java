package com.amazon.rabbitjj.handoff;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HandoffModels.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0004HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbitjj/handoff/MergeResult;", "", "scannedBarcodes", "", "", "wasCompacted", "", "<init>", "(Ljava/util/Set;Z)V", "getScannedBarcodes", "()Ljava/util/Set;", "getWasCompacted", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MergeResult {
    private final Set<String> scannedBarcodes;
    private final boolean wasCompacted;

    public MergeResult(Set<String> scannedBarcodes, boolean z2) {
        Intrinsics.checkNotNullParameter(scannedBarcodes, "scannedBarcodes");
        this.scannedBarcodes = scannedBarcodes;
        this.wasCompacted = z2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MergeResult copy$default(MergeResult mergeResult, Set set, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            set = mergeResult.scannedBarcodes;
        }
        if ((i2 & 2) != 0) {
            z2 = mergeResult.wasCompacted;
        }
        return mergeResult.copy(set, z2);
    }

    public final Set<String> component1() {
        return this.scannedBarcodes;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getWasCompacted() {
        return this.wasCompacted;
    }

    public final MergeResult copy(Set<String> scannedBarcodes, boolean wasCompacted) {
        Intrinsics.checkNotNullParameter(scannedBarcodes, "scannedBarcodes");
        return new MergeResult(scannedBarcodes, wasCompacted);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MergeResult)) {
            return false;
        }
        MergeResult mergeResult = (MergeResult) other;
        return Intrinsics.areEqual(this.scannedBarcodes, mergeResult.scannedBarcodes) && this.wasCompacted == mergeResult.wasCompacted;
    }

    public final Set<String> getScannedBarcodes() {
        return this.scannedBarcodes;
    }

    public final boolean getWasCompacted() {
        return this.wasCompacted;
    }

    public int hashCode() {
        return Boolean.hashCode(this.wasCompacted) + (this.scannedBarcodes.hashCode() * 31);
    }

    public String toString() {
        return "MergeResult(scannedBarcodes=" + this.scannedBarcodes + ", wasCompacted=" + this.wasCompacted + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
