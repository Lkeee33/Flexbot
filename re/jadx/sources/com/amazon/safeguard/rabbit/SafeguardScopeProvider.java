package com.amazon.safeguard.rabbit;

import kotlin.Metadata;
import kotlinx.coroutines.flow.StateFlow;
import software.amazon.app.platform.scope.Scope;

/* JADX INFO: compiled from: SafeguardScopeProvider.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\n\u0010\u0007\u001a\u0004\u0018\u00010\u0004H&R\u001a\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/safeguard/rabbit/SafeguardScopeProvider;", "", "onDutySessionScope", "Lkotlinx/coroutines/flow/StateFlow;", "Lsoftware/amazon/app/platform/scope/Scope;", "getOnDutySessionScope", "()Lkotlinx/coroutines/flow/StateFlow;", "loggedInScope", "at-stop_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SafeguardScopeProvider {
    StateFlow<Scope> getOnDutySessionScope();

    Scope loggedInScope();
}
