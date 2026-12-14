package com.amazon.lastmile.criticalnotifications.sync;

import com.amazon.lastmile.mobile.services.Service;
import com.amazon.lastmile.mobile.services.ServiceDefinition;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: TedpCriticalNotificationSyncServiceDefinition.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u00060\u0003H\u0017¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/criticalnotifications/sync/TedpCriticalNotificationSyncServiceComponent;", "", "providesTedpCriticalNotificationSyncServiceComponent", "Lkotlin/Pair;", "Lkotlin/reflect/KClass;", "Lcom/amazon/lastmile/mobile/services/Service;", "Lcom/amazon/lastmile/mobile/services/ServiceDefinition;", "critical-notifications-sync-service-internal.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface TedpCriticalNotificationSyncServiceComponent {

    /* JADX INFO: compiled from: TedpCriticalNotificationSyncServiceDefinition.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static Pair<KClass<? extends Service>, ServiceDefinition<? extends Service>> providesTedpCriticalNotificationSyncServiceComponent(TedpCriticalNotificationSyncServiceComponent tedpCriticalNotificationSyncServiceComponent) {
            return TedpCriticalNotificationSyncServiceComponent.super.providesTedpCriticalNotificationSyncServiceComponent();
        }
    }

    default Pair<KClass<? extends Service>, ServiceDefinition<? extends Service>> providesTedpCriticalNotificationSyncServiceComponent() {
        return TuplesKt.to(Reflection.getOrCreateKotlinClass(TedpCriticalNotificationSyncService.class), TedpCriticalNotificationSyncServiceDefinitionKt.getTedpCriticalNotificationSyncServiceDefinition());
    }
}
