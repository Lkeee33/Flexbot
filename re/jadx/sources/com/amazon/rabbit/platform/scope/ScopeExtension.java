package com.amazon.rabbit.platform.scope;

import kotlin.Metadata;

/* JADX INFO: compiled from: Scope.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\tJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/platform/scope/ScopeExtension;", "", "enterScope", "", "scope", "Lcom/amazon/rabbit/platform/scope/Scope;", "exitScope", "reason", "Lcom/amazon/rabbit/platform/scope/ScopeExtension$ExitReason;", "ExitReason", "RabbitPlatform-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ScopeExtension {

    /* JADX INFO: compiled from: Scope.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/platform/scope/ScopeExtension$ExitReason;", "", "RabbitPlatform-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface ExitReason {
    }

    void enterScope(Scope scope);

    void exitScope(Scope scope, ExitReason reason);
}
