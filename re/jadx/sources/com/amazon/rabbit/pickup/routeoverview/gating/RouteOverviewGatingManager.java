package com.amazon.rabbit.pickup.routeoverview.gating;

import androidx.appcompat.app.AppCompatActivity;
import com.amazon.rabbit.android.shared.deeplinking.DeeplinkManagerKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: RouteOverviewGatingManager.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J$\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00050\tH&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/pickup/routeoverview/gating/RouteOverviewGatingManager;", "", "isSeachangeEnabled", "", "shouldShowFullOverview", "", "activity", "Landroidx/appcompat/app/AppCompatActivity;", DeeplinkManagerKt.QUERY_PARAM_CALLBACK, "Lkotlin/Function1;", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RouteOverviewGatingManager {
    boolean isSeachangeEnabled();

    void shouldShowFullOverview(AppCompatActivity activity, Function1<? super Boolean, Unit> callback);
}
