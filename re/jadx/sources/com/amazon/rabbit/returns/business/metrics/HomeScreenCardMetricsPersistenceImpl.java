package com.amazon.rabbit.returns.business.metrics;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.media3.common.audio.DefaultGainProvider$$ExternalSyntheticLambda3;
import com.amazon.visualnav.internal.ui.NavigationViewV2$$ExternalSyntheticLambda9;
import e.w0$$ExternalSyntheticLambda0;
import java.util.Calendar;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HomeScreenCardMetricsPersistence.kt */
/* JADX INFO: loaded from: classes17.dex */
@Singleton
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bB\u0011\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\tJ\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016J\u0016\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016J\b\u0010\u0012\u001a\u00020\u0010H\u0016J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0006H\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/returns/business/metrics/HomeScreenCardMetricsPersistenceImpl;", "Lcom/amazon/rabbit/returns/business/metrics/HomeScreenCardMetricsPersistence;", "context", "Landroid/content/Context;", "clock", "Lkotlin/Function0;", "", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;)V", "(Landroid/content/Context;)V", "prefs", "Landroid/content/SharedPreferences;", "getEmittedHomeScreenCardTRIds", "", "", "setEmittedHomeScreenCardTRIds", "", "ids", "clear", "isToday", "", "timeMillis", "Companion", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class HomeScreenCardMetricsPersistenceImpl implements HomeScreenCardMetricsPersistence {
    private static final String KEY_EMITTED_TR_IDS = "emitted_tr_ids";
    private static final String KEY_METRIC_DATE = "metric_date";
    private static final String PREFS_NAME = "com.amazon.rabbit.returns.homeScreenCardMetrics";
    private final Function0<Long> clock;
    private final SharedPreferences prefs;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Inject
    public HomeScreenCardMetricsPersistenceImpl(Context context) {
        this(context, new w0$$ExternalSyntheticLambda0(6));
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public HomeScreenCardMetricsPersistenceImpl(Context context, Function0<Long> clock) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.clock = clock;
        SharedPreferences sharedPreferences = context.getSharedPreferences(PREFS_NAME, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this.prefs = sharedPreferences;
    }

    public /* synthetic */ HomeScreenCardMetricsPersistenceImpl(Context context, Function0 function0, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? new NavigationViewV2$$ExternalSyntheticLambda9(5) : function0);
    }

    private final boolean isToday(long timeMillis) {
        if (timeMillis == 0) {
            return false;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(timeMillis);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(this.clock.invoke().longValue());
        return calendar.get(1) == calendar2.get(1) && calendar.get(6) == calendar2.get(6);
    }

    @Override // com.amazon.rabbit.returns.business.metrics.HomeScreenCardMetricsPersistence
    public void clear() {
        DefaultGainProvider$$ExternalSyntheticLambda3.m(this.prefs);
    }

    @Override // com.amazon.rabbit.returns.business.metrics.HomeScreenCardMetricsPersistence
    public Set<String> getEmittedHomeScreenCardTRIds() {
        Set<String> set;
        if (!isToday(this.prefs.getLong(KEY_METRIC_DATE, 0L))) {
            return SetsKt__SetsKt.emptySet();
        }
        Set<String> stringSet = this.prefs.getStringSet(KEY_EMITTED_TR_IDS, SetsKt__SetsKt.emptySet());
        return (stringSet == null || (set = CollectionsKt___CollectionsKt.toSet(stringSet)) == null) ? SetsKt__SetsKt.emptySet() : set;
    }

    @Override // com.amazon.rabbit.returns.business.metrics.HomeScreenCardMetricsPersistence
    public void setEmittedHomeScreenCardTRIds(Set<String> ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        editorEdit.putStringSet(KEY_EMITTED_TR_IDS, CollectionsKt___CollectionsKt.toSet(ids)).putLong(KEY_METRIC_DATE, this.clock.invoke().longValue());
        editorEdit.apply();
    }
}
