package com.amazon.lastmile.app.platform.scope.ondutysession;

import java.util.Set;
import kotlin.Metadata;
import software.amazon.app.platform.scope.Scoped;

/* JADX INFO: compiled from: OnDutySessionScopeComponent.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0007\bg\u0018\u00002\u00020\u0001:\u0001\nJ\b\u0010\t\u001a\u00020\u0004H\u0017R \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038&X§\u0004¢\u0006\f\u0012\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/app/platform/scope/ondutysession/OnDutySessionScopeComponent;", "", "onDutySessionScopedInstances", "", "Lsoftware/amazon/app/platform/scope/Scoped;", "getOnDutySessionScopedInstances$annotations", "()V", "getOnDutySessionScopedInstances", "()Ljava/util/Set;", "provideEmptyOnDutySessionScopeScoped", "Parent", "kotlin-inject-extensions-last-mile-scopes-public.release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OnDutySessionScopeComponent {

    /* JADX INFO: compiled from: OnDutySessionScopeComponent.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void getOnDutySessionScopedInstances$annotations() {
        }

        @Deprecated
        public static Scoped provideEmptyOnDutySessionScopeScoped(OnDutySessionScopeComponent onDutySessionScopeComponent) {
            return OnDutySessionScopeComponent.super.provideEmptyOnDutySessionScopeScoped();
        }
    }

    /* JADX INFO: compiled from: OnDutySessionScopeComponent.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/app/platform/scope/ondutysession/OnDutySessionScopeComponent$Parent;", "", "onDutySessionScopeComponent", "Lcom/amazon/lastmile/app/platform/scope/ondutysession/OnDutySessionScopeComponent;", "kotlin-inject-extensions-last-mile-scopes-public.release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Parent {
        OnDutySessionScopeComponent onDutySessionScopeComponent();
    }

    Set<Scoped> getOnDutySessionScopedInstances();

    default Scoped provideEmptyOnDutySessionScopeScoped() {
        Scoped.Companion.getClass();
        return Scoped.Companion.getNO_OP();
    }
}
