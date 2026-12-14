package com.amazon.rabbit.remoteconfig.context;

import com.amazon.mobile.attestation.AttestationMetricValue;
import com.amazon.rabbit.remoteconfig.model.EvaluationContext;
import com.amazon.rabbit.remoteconfig.model.EvaluationContextKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.atomicfu.AtomicFU;
import kotlinx.atomicfu.AtomicRef;

/* JADX INFO: compiled from: EvaluationContextTracker.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0018\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u0006J\u0006\u0010\u000e\u001a\u00020\u000fR\u0016\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/remoteconfig/context/EvaluationContextTracker;", "", "<init>", "()V", "committedFingerprint", "Lkotlinx/atomicfu/AtomicRef;", "", "snapshotCommitted", "hasChanged", "", "context", "Lcom/amazon/rabbit/remoteconfig/model/EvaluationContext;", "commit", "fetchedAgainst", AttestationMetricValue.FLOW_RESET, "", "appconfig-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EvaluationContextTracker {
    private final AtomicRef<String> committedFingerprint = AtomicFU.atomic((Object) null);

    public final boolean commit(EvaluationContext context, String fetchedAgainst) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.committedFingerprint.compareAndSet(fetchedAgainst, EvaluationContextKt.contextFingerprint(context));
    }

    public final boolean hasChanged(EvaluationContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return !Intrinsics.areEqual(EvaluationContextKt.contextFingerprint(context), this.committedFingerprint.getValue());
    }

    public final void reset() {
        this.committedFingerprint.setValue(null);
    }

    public final String snapshotCommitted() {
        return this.committedFingerprint.getValue();
    }
}
