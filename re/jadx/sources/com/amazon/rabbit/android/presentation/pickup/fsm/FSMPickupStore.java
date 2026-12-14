package com.amazon.rabbit.android.presentation.pickup.fsm;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.preferences.RabbitPreferences;
import com.amazon.rabbit.android.data.preferences.Scope;
import com.google.android.gms.internal.clearcut.zzaz$$ExternalSyntheticOutline0;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FSMPickupStore.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\fJ\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u000fH\u0016R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/fsm/FSMPickupStore;", "Lcom/amazon/rabbit/android/data/preferences/RabbitPreferences;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "sharedPreferences", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "wasLastStateStillShopping", "", "clientOrderId", "", "wasLastStateOrderPending", "updateStateToStillShopping", "", "updateStateToOrderPending", "clearPreviousOrderIfAny", "getScope", "Lcom/amazon/rabbit/android/data/preferences/Scope;", "clear", "Companion", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Singleton
public final class FSMPickupStore implements RabbitPreferences {
    private static final String FSM_PICKUP_SHARED_PREF_FILE = "fsmPickupSharedPref";
    public static final int STATE_INVALID = -1;
    public static final int STATE_ORDER_PENDING = 2;
    public static final int STATE_STILL_SHOPPING = 1;
    private final SharedPreferences sharedPreferences;
    public static final int $stable = 8;

    @Inject
    public FSMPickupStore(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.sharedPreferences = context.getSharedPreferences(FSM_PICKUP_SHARED_PREF_FILE, 0);
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public void clear() {
        zzaz$$ExternalSyntheticOutline0.m(this.sharedPreferences);
    }

    public final void clearPreviousOrderIfAny(String clientOrderId) {
        Intrinsics.checkNotNullParameter(clientOrderId, "clientOrderId");
        Set<String> setKeySet = this.sharedPreferences.getAll().keySet();
        if ((setKeySet instanceof Collection) && setKeySet.isEmpty()) {
            return;
        }
        Iterator<T> it = setKeySet.iterator();
        while (it.hasNext()) {
            if (!Intrinsics.areEqual((String) it.next(), clientOrderId)) {
                clear();
                return;
            }
        }
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public Scope getScope() {
        return Scope.STOP;
    }

    public final void updateStateToOrderPending(String clientOrderId) {
        Intrinsics.checkNotNullParameter(clientOrderId, "clientOrderId");
        this.sharedPreferences.edit().putInt(clientOrderId, 2).apply();
    }

    public final void updateStateToStillShopping(String clientOrderId) {
        Intrinsics.checkNotNullParameter(clientOrderId, "clientOrderId");
        this.sharedPreferences.edit().putInt(clientOrderId, 1).apply();
    }

    public final boolean wasLastStateOrderPending(String clientOrderId) {
        Intrinsics.checkNotNullParameter(clientOrderId, "clientOrderId");
        return this.sharedPreferences.getInt(clientOrderId, -1) == 2;
    }

    public final boolean wasLastStateStillShopping(String clientOrderId) {
        Intrinsics.checkNotNullParameter(clientOrderId, "clientOrderId");
        return this.sharedPreferences.getInt(clientOrderId, -1) == 1;
    }
}
