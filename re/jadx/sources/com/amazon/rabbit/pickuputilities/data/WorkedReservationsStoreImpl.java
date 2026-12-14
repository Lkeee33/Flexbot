package com.amazon.rabbit.pickuputilities.data;

import android.content.Context;
import android.content.SharedPreferences;
import com.amazon.rabbit.android.data.preferences.RabbitPreferences;
import com.amazon.rabbit.android.data.preferences.Scope;
import com.amazon.rabbit.quickcommerce.QuickCommerceGatingManager;
import java.util.HashSet;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkedReservationsStore.kt */
/* JADX INFO: loaded from: classes16.dex */
@Singleton
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00162\u00020\u00012\u00020\u0002:\u0001\u0016B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u000eH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/pickuputilities/data/WorkedReservationsStoreImpl;", "Lcom/amazon/rabbit/pickuputilities/data/WorkedReservationsStore;", "Lcom/amazon/rabbit/android/data/preferences/RabbitPreferences;", "context", "Landroid/content/Context;", "quickCommerceGatingManager", "Lcom/amazon/rabbit/quickcommerce/QuickCommerceGatingManager;", "<init>", "(Landroid/content/Context;Lcom/amazon/rabbit/quickcommerce/QuickCommerceGatingManager;)V", "prefs", "Landroid/content/SharedPreferences;", "getPrefs", "()Landroid/content/SharedPreferences;", "addWorkedReservation", "", "scheduledAssignmentId", "", "hasWorkedReservation", "", "getScope", "Lcom/amazon/rabbit/android/data/preferences/Scope;", "clear", "Companion", "RabbitPickupUtilities-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkedReservationsStoreImpl implements WorkedReservationsStore, RabbitPreferences {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final String KEY_WORKED_IDS = "worked_reservation_ids";

    @Deprecated
    public static final String PREF_FILE = "worked_reservations_store";
    private final Context context;
    private final QuickCommerceGatingManager quickCommerceGatingManager;

    /* JADX INFO: compiled from: WorkedReservationsStore.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/pickuputilities/data/WorkedReservationsStoreImpl$Companion;", "", "<init>", "()V", "PREF_FILE", "", "KEY_WORKED_IDS", "RabbitPickupUtilities-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Inject
    public WorkedReservationsStoreImpl(Context context, QuickCommerceGatingManager quickCommerceGatingManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(quickCommerceGatingManager, "quickCommerceGatingManager");
        this.context = context;
        this.quickCommerceGatingManager = quickCommerceGatingManager;
    }

    private final SharedPreferences getPrefs() {
        SharedPreferences sharedPreferences = this.context.getSharedPreferences(PREF_FILE, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

    @Override // com.amazon.rabbit.pickuputilities.data.WorkedReservationsStore
    public synchronized void addWorkedReservation(String scheduledAssignmentId) {
        if (scheduledAssignmentId != null) {
            try {
                if (this.quickCommerceGatingManager.hidesWorkedReservationCards()) {
                    Set<String> stringSet = getPrefs().getStringSet(KEY_WORKED_IDS, SetsKt__SetsKt.emptySet());
                    if (stringSet == null) {
                        stringSet = SetsKt__SetsKt.emptySet();
                    }
                    HashSet hashSet = new HashSet(stringSet);
                    hashSet.add(scheduledAssignmentId);
                    getPrefs().edit().putStringSet(KEY_WORKED_IDS, hashSet).apply();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public synchronized void clear() {
        getPrefs().edit().clear().apply();
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public Scope getScope() {
        return Scope.LOGIN;
    }

    @Override // com.amazon.rabbit.pickuputilities.data.WorkedReservationsStore
    public synchronized boolean hasWorkedReservation(String scheduledAssignmentId) {
        Set<String> stringSet;
        try {
            Intrinsics.checkNotNullParameter(scheduledAssignmentId, "scheduledAssignmentId");
            stringSet = getPrefs().getStringSet(KEY_WORKED_IDS, SetsKt__SetsKt.emptySet());
            if (stringSet == null) {
                stringSet = SetsKt__SetsKt.emptySet();
            }
        } catch (Throwable th) {
            throw th;
        }
        return stringSet.contains(scheduledAssignmentId);
    }
}
