package com.amazon.rabbit.android.payment.ezetap;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.eze.api.EzeAPIConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EzetapDataClass.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/payment/ezetap/Result;", "", EzeAPIConstants.KEY_TRANSACTION, "Lcom/amazon/rabbit/android/payment/ezetap/Txn;", "references", "Lcom/amazon/rabbit/android/payment/ezetap/References;", "<init>", "(Lcom/amazon/rabbit/android/payment/ezetap/Txn;Lcom/amazon/rabbit/android/payment/ezetap/References;)V", "getTxn", "()Lcom/amazon/rabbit/android/payment/ezetap/Txn;", "getReferences", "()Lcom/amazon/rabbit/android/payment/ezetap/References;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "MposProvider_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Result {
    private final References references;
    private final Txn txn;

    public Result(Txn txn, References references) {
        Intrinsics.checkNotNullParameter(txn, "txn");
        Intrinsics.checkNotNullParameter(references, "references");
        this.txn = txn;
        this.references = references;
    }

    public static /* synthetic */ Result copy$default(Result result, Txn txn, References references, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            txn = result.txn;
        }
        if ((i2 & 2) != 0) {
            references = result.references;
        }
        return result.copy(txn, references);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Txn getTxn() {
        return this.txn;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final References getReferences() {
        return this.references;
    }

    public final Result copy(Txn txn, References references) {
        Intrinsics.checkNotNullParameter(txn, "txn");
        Intrinsics.checkNotNullParameter(references, "references");
        return new Result(txn, references);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Result)) {
            return false;
        }
        Result result = (Result) other;
        return Intrinsics.areEqual(this.txn, result.txn) && Intrinsics.areEqual(this.references, result.references);
    }

    public final References getReferences() {
        return this.references;
    }

    public final Txn getTxn() {
        return this.txn;
    }

    public int hashCode() {
        return this.references.hashCode() + (this.txn.hashCode() * 31);
    }

    public String toString() {
        return "Result(txn=" + this.txn + ", references=" + this.references + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
