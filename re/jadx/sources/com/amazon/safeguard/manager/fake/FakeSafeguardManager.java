package com.amazon.safeguard.manager.fake;

import com.amazon.safeguard.manager.api.SafeguardManagerProvider;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: FakeSafeguardManager.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\r\u001a\u00020\u000eH\u0016J\u000e\u0010\u000f\u001a\u00020\u000eH\u0096@¢\u0006\u0002\u0010\u0010J\u000e\u0010\u0011\u001a\u00020\u000eH\u0096@¢\u0006\u0002\u0010\u0010R\u001e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u001e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/amazon/safeguard/manager/fake/FakeSafeguardManager;", "Lcom/amazon/safeguard/manager/api/SafeguardManagerProvider;", "<init>", "()V", "value", "", "setupCalled", "getSetupCalled", "()Z", "showAtStopSummaryCalled", "getShowAtStopSummaryCalled", "onApproachingDestinationCalled", "getOnApproachingDestinationCalled", "setup", "", "showAtStopSummary", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onApproachingDestination", "safeguard-manager-testing.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FakeSafeguardManager implements SafeguardManagerProvider {
    private boolean onApproachingDestinationCalled;
    private boolean setupCalled;
    private boolean showAtStopSummaryCalled;

    public final boolean getOnApproachingDestinationCalled() {
        return this.onApproachingDestinationCalled;
    }

    public final boolean getSetupCalled() {
        return this.setupCalled;
    }

    public final boolean getShowAtStopSummaryCalled() {
        return this.showAtStopSummaryCalled;
    }

    @Override // com.amazon.safeguard.manager.api.SafeguardManagerProvider
    public Object onApproachingDestination(Continuation<? super Unit> continuation) {
        this.onApproachingDestinationCalled = true;
        return Unit.INSTANCE;
    }

    @Override // com.amazon.safeguard.manager.api.SafeguardManagerProvider
    public void setup() {
        this.setupCalled = true;
    }

    @Override // com.amazon.safeguard.manager.api.SafeguardManagerProvider
    public Object showAtStopSummary(Continuation<? super Unit> continuation) {
        this.showAtStopSummaryCalled = true;
        return Unit.INSTANCE;
    }
}
