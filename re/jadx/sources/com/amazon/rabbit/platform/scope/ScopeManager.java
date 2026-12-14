package com.amazon.rabbit.platform.scope;

import kotlin.Metadata;

/* JADX INFO: compiled from: ScopeManager.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\"\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H&J\u0012\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003H&J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H&J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\f\u001a\u00020\nH&J \u0010\r\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000fH&¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/platform/scope/ScopeManager;", "", "createScope", "Lcom/amazon/rabbit/platform/scope/Scope;", "parent", "identifier", "", "name", "id", "destroyScope", "", "scope", "destroyAllScopes", "exitScope", "exitReason", "Lcom/amazon/rabbit/platform/scope/ScopeExtension$ExitReason;", "RabbitPlatformInternal-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ScopeManager {
    Scope createScope(Scope parent, String identifier);

    Scope createScope(Scope parent, String name, String id);

    void destroyAllScopes();

    void destroyScope(Scope scope);

    void destroyScope(String identifier);

    void destroyScope(String name, String id);

    void exitScope(String name, String id, ScopeExtension.ExitReason exitReason);
}
