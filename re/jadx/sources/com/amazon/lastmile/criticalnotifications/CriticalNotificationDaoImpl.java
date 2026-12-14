package com.amazon.lastmile.criticalnotifications;

import com.amazon.lastmile.criticalnotifications.models.CriticalNotification;
import com.russhwolf.settings.Settings;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MagicApiIntrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.modules.SerializersModule;

/* JADX INFO: compiled from: CriticalNotificationDaoImpl.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\nH\u0016J\n\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0016J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\bH\u0016J\b\u0010\u000f\u001a\u00020\rH\u0016J\u0018\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/amazon/lastmile/criticalnotifications/CriticalNotificationDaoImpl;", "Lcom/amazon/lastmile/criticalnotifications/CriticalNotificationDao;", "settings", "Lcom/russhwolf/settings/Settings;", "<init>", "(Lcom/russhwolf/settings/Settings;)V", "notificationFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/amazon/lastmile/criticalnotifications/models/CriticalNotification;", "criticalNotificationUpdates", "Lkotlinx/coroutines/flow/Flow;", "criticalNotification", "storeCriticalNotification", "", "notification", "deleteCriticalNotification", "updateCriticalNotification", "id", "", "state", "Lcom/amazon/lastmile/criticalnotifications/PresentationState;", "Companion", "critical-notifications-repository-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CriticalNotificationDaoImpl implements CriticalNotificationDao {
    private static final String CRITICAL_NOTIFICATIONS_KEY = "CriticalNotificationsKey";
    private static final String EMPTY_JSON_STRING;
    private final MutableStateFlow<CriticalNotification> notificationFlow;
    private final Settings settings;

    static {
        Json.Companion companion = Json.INSTANCE;
        List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        SerializersModule serializersModule = companion.serializersModule;
        KTypeProjection.Companion companion2 = KTypeProjection.Companion;
        KType kTypeTypeOf = Reflection.typeOf(CriticalNotification.class);
        companion2.getClass();
        KType kTypeTypeOf2 = Reflection.typeOf(List.class, KTypeProjection.Companion.invariant(kTypeTypeOf));
        MagicApiIntrinsics.voidMagicApiCall("kotlinx.serialization.serializer.withModule");
        EMPTY_JSON_STRING = companion.encodeToString(SerializersKt.serializer(serializersModule, kTypeTypeOf2), listEmptyList);
    }

    public CriticalNotificationDaoImpl(Settings settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        this.settings = settings;
        String string = settings.getString(CRITICAL_NOTIFICATIONS_KEY, EMPTY_JSON_STRING);
        Json.Companion companion = Json.INSTANCE;
        SerializersModule serializersModule = companion.serializersModule;
        KTypeProjection.Companion companion2 = KTypeProjection.Companion;
        KType kTypeTypeOf = Reflection.typeOf(CriticalNotification.class);
        companion2.getClass();
        KType kTypeTypeOf2 = Reflection.typeOf(List.class, KTypeProjection.Companion.invariant(kTypeTypeOf));
        MagicApiIntrinsics.voidMagicApiCall("kotlinx.serialization.serializer.withModule");
        this.notificationFlow = StateFlowKt.MutableStateFlow(CollectionsKt___CollectionsKt.firstOrNull((List) companion.decodeFromString(SerializersKt.serializer(serializersModule, kTypeTypeOf2), string)));
    }

    @Override // com.amazon.lastmile.criticalnotifications.CriticalNotificationDao
    public CriticalNotification criticalNotification() {
        return this.notificationFlow.getValue();
    }

    @Override // com.amazon.lastmile.criticalnotifications.CriticalNotificationDao
    public Flow<CriticalNotification> criticalNotificationUpdates() {
        return this.notificationFlow;
    }

    @Override // com.amazon.lastmile.criticalnotifications.CriticalNotificationDao
    public void deleteCriticalNotification() {
        this.settings.remove();
        this.notificationFlow.setValue(null);
    }

    @Override // com.amazon.lastmile.criticalnotifications.CriticalNotificationDao
    public void storeCriticalNotification(CriticalNotification notification) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        Settings settings = this.settings;
        Json.Companion companion = Json.INSTANCE;
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(notification);
        SerializersModule serializersModule = companion.serializersModule;
        KTypeProjection.Companion companion2 = KTypeProjection.Companion;
        KType kTypeTypeOf = Reflection.typeOf(CriticalNotification.class);
        companion2.getClass();
        KType kTypeTypeOf2 = Reflection.typeOf(List.class, KTypeProjection.Companion.invariant(kTypeTypeOf));
        MagicApiIntrinsics.voidMagicApiCall("kotlinx.serialization.serializer.withModule");
        settings.putString(CRITICAL_NOTIFICATIONS_KEY, companion.encodeToString(SerializersKt.serializer(serializersModule, kTypeTypeOf2), listListOf));
        this.notificationFlow.setValue(notification);
    }

    @Override // com.amazon.lastmile.criticalnotifications.CriticalNotificationDao
    public void updateCriticalNotification(String id, PresentationState state) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(state, "state");
        CriticalNotification value = this.notificationFlow.getValue();
        if (value == null || !Intrinsics.areEqual(value.getId(), id)) {
            return;
        }
        storeCriticalNotification(CriticalNotification.copy$default(value, null, null, null, state, 7, null));
    }
}
