package com.amazon.rabbit.android.app.platform;

import kotlin.Metadata;
import software.amazon.app.platform.scope.coroutine.CoroutineScopeScoped;

/* JADX INFO: compiled from: RabbitOnDutySessionComponent.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001R\u001a\u0010\u0002\u001a\u00020\u00038&X§\u0004¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/app/platform/RabbitOnDutySessionComponent;", "", "onDutySessionScopeCoroutineScope", "Lsoftware/amazon/app/platform/scope/coroutine/CoroutineScopeScoped;", "getOnDutySessionScopeCoroutineScope$annotations", "()V", "getOnDutySessionScopeCoroutineScope", "()Lsoftware/amazon/app/platform/scope/coroutine/CoroutineScopeScoped;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RabbitOnDutySessionComponent {

    /* JADX INFO: compiled from: RabbitOnDutySessionComponent.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void getOnDutySessionScopeCoroutineScope$annotations() {
        }
    }

    CoroutineScopeScoped getOnDutySessionScopeCoroutineScope();
}
