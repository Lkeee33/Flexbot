package com.amazon.rabbit.android.lasthundredyards.presentation.lhyscan;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.media3.common.audio.DefaultGainProvider$$ExternalSyntheticLambda3;
import com.amazon.rabbit.android.data.preferences.RabbitPreferences;
import com.amazon.rabbit.android.data.preferences.Scope;
import com.amazon.rabbit.android.onroad.core.lhyscan.LHYScanGate;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: LHYScanFtuxStore.kt */
/* JADX INFO: loaded from: classes7.dex */
@Singleton
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010J\b\u0010\u0013\u001a\u00020\u0014H\u0002J\b\u0010\u0015\u001a\u00020\u0014H\u0002J\u000e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00100\u0017H\u0002J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u0012H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/presentation/lhyscan/LHYScanFtuxStore;", "Lcom/amazon/rabbit/android/data/preferences/RabbitPreferences;", "context", "Landroid/content/Context;", "lhyScanGate", "Lcom/amazon/rabbit/android/onroad/core/lhyscan/LHYScanGate;", "<init>", "(Landroid/content/Context;Lcom/amazon/rabbit/android/onroad/core/lhyscan/LHYScanGate;)V", "prefs", "Landroid/content/SharedPreferences;", "getPrefs", "()Landroid/content/SharedPreferences;", "canShow", "", "isMlsStop", "routeId", "", "recordAcknowledgement", "", "getRegularCount", "", "getMlsExtraCount", "shownRouteIds", "", "getScope", "Lcom/amazon/rabbit/android/data/preferences/Scope;", "clear", "Companion", "LastHundredYardsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LHYScanFtuxStore implements RabbitPreferences {
    private static final String KEY_MLS_EXTRA_COUNT = "mls_extra_count";
    private static final String KEY_REGULAR_COUNT = "presentation_count";
    private static final String KEY_SHOWN_ROUTE_IDS = "shown_route_ids";
    private static final String SHARED_PREF_FILE = "lhy_scan_label_in_view_banner_store";
    private final Context context;
    private final LHYScanGate lhyScanGate;

    @Inject
    public LHYScanFtuxStore(Context context, LHYScanGate lhyScanGate) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lhyScanGate, "lhyScanGate");
        this.context = context;
        this.lhyScanGate = lhyScanGate;
    }

    private final int getMlsExtraCount() {
        return getPrefs().getInt(KEY_MLS_EXTRA_COUNT, 0);
    }

    private final SharedPreferences getPrefs() {
        SharedPreferences sharedPreferences = this.context.getSharedPreferences(SHARED_PREF_FILE, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

    private final int getRegularCount() {
        return getPrefs().getInt(KEY_REGULAR_COUNT, 0);
    }

    private final Set<String> shownRouteIds() {
        Set<String> stringSet = getPrefs().getStringSet(KEY_SHOWN_ROUTE_IDS, SetsKt__SetsKt.emptySet());
        return stringSet == null ? SetsKt__SetsKt.emptySet() : stringSet;
    }

    public final boolean canShow(boolean isMlsStop, String routeId) {
        return !(routeId != null && !StringsKt__StringsKt.isBlank(routeId) && shownRouteIds().contains(routeId)) && ((getRegularCount() < this.lhyScanGate.getFtuxBannerMaxCountPerSession()) || (isMlsStop && getMlsExtraCount() < this.lhyScanGate.getFtuxBannerExtraCountForMls()));
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public void clear() {
        DefaultGainProvider$$ExternalSyntheticLambda3.m(getPrefs());
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public Scope getScope() {
        return Scope.LOGIN;
    }

    public final void recordAcknowledgement(boolean isMlsStop, String routeId) {
        int regularCount = getRegularCount();
        int mlsExtraCount = getMlsExtraCount();
        SharedPreferences.Editor editorEdit = getPrefs().edit();
        if (regularCount < this.lhyScanGate.getFtuxBannerMaxCountPerSession()) {
            editorEdit.putInt(KEY_REGULAR_COUNT, regularCount + 1);
        } else if (isMlsStop) {
            editorEdit.putInt(KEY_MLS_EXTRA_COUNT, mlsExtraCount + 1);
        }
        if (routeId != null && !StringsKt__StringsKt.isBlank(routeId)) {
            editorEdit.putStringSet(KEY_SHOWN_ROUTE_IDS, SetsKt___SetsKt.plus(shownRouteIds(), routeId));
        }
        editorEdit.apply();
    }
}
