package com.amazon.rabbit.android.darkmode.business;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.core.app.AppLaunchChecker$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.data.preferences.RabbitPreferences;
import com.amazon.rabbit.android.data.preferences.Scope;
import com.amazon.rabbitkirchhoff.consumers.rapidclassification.RAPIDClassification;
import com.google.android.gms.internal.clearcut.zzaz$$ExternalSyntheticOutline0;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RabbitDarkModeStore.kt */
/* JADX INFO: loaded from: classes3.dex */
@Singleton
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\nJ\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u000fJ\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\fH\u0016R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/darkmode/business/RabbitDarkModeStore;", "Lcom/amazon/rabbit/android/data/preferences/RabbitPreferences;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "sharedPreferences", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "getDarkModeBehaviour", "", "setDarkModeBehaviour", "", "behaviour", "getAllowListFlag", "", "setAllowListFlag", "enable", "getScope", "Lcom/amazon/rabbit/android/data/preferences/Scope;", "clear", "Companion", "RabbitAndroidDarkMode_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RabbitDarkModeStore implements RabbitPreferences {
    public static final String ALLOW_LIST_FLAG_KEY = "ALLOW_LIST_FLAG";
    public static final String DARK_MODE_BEHAVIOUR_KEY = "DARK_MODE_BEHAVIOUR";
    public static final String PREFERENCES_NAME = "com.amazon.rabbit.android.darkmode.business.RabbitDarkModeDao";
    private final SharedPreferences sharedPreferences;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Map<Integer, String> BEHAVIOUR_PREF_MAPPING = MapsKt__MapsKt.mapOf(TuplesKt.to(-100, "unspecified"), TuplesKt.to(1, RAPIDClassification.LIGHT_FLOW_NAME), TuplesKt.to(2, "Dark"), TuplesKt.to(-1, "System"));

    /* JADX INFO: compiled from: RabbitDarkModeStore.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/darkmode/business/RabbitDarkModeStore$Companion;", "", "<init>", "()V", "PREFERENCES_NAME", "", "DARK_MODE_BEHAVIOUR_KEY", "ALLOW_LIST_FLAG_KEY", "BEHAVIOUR_PREF_MAPPING", "", "", "getBEHAVIOUR_PREF_MAPPING", "()Ljava/util/Map;", "RabbitAndroidDarkMode_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Map<Integer, String> getBEHAVIOUR_PREF_MAPPING() {
            return RabbitDarkModeStore.BEHAVIOUR_PREF_MAPPING;
        }
    }

    @Inject
    public RabbitDarkModeStore(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.sharedPreferences = context.getSharedPreferences(PREFERENCES_NAME, 0);
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public void clear() {
        zzaz$$ExternalSyntheticOutline0.m(this.sharedPreferences);
    }

    public final boolean getAllowListFlag() {
        return this.sharedPreferences.getBoolean(ALLOW_LIST_FLAG_KEY, true);
    }

    public final int getDarkModeBehaviour() {
        String string = this.sharedPreferences.getString(DARK_MODE_BEHAVIOUR_KEY, null);
        if (string == null) {
            return -1;
        }
        Map<Integer, String> map = BEHAVIOUR_PREF_MAPPING;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            if (Intrinsics.areEqual(entry.getValue(), string)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return ((Number) CollectionsKt___CollectionsKt.first(linkedHashMap.keySet())).intValue();
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public Scope getScope() {
        return Scope.TRANSPORTER;
    }

    public final void setAllowListFlag(boolean enable) {
        AppLaunchChecker$$ExternalSyntheticOutline0.m(this.sharedPreferences, ALLOW_LIST_FLAG_KEY, enable);
    }

    public final void setDarkModeBehaviour(int behaviour) {
        this.sharedPreferences.edit().putString(DARK_MODE_BEHAVIOUR_KEY, BEHAVIOUR_PREF_MAPPING.get(Integer.valueOf(behaviour))).apply();
    }
}
