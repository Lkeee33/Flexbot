package com.amazon.rabbit.android.onroad.core.hazardfeedback;

import android.content.Context;
import com.amazon.rabbit.android.shared.deeplinking.DeeplinkManagerKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: ReportHazardHandler.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J>\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u00072\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00030\fH&J\b\u0010\r\u001a\u00020\tH&J\b\u0010\u000e\u001a\u00020\u0003H&¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/hazardfeedback/ReportHazardHandler;", "", "startReportHazardFlow", "", "context", "Landroid/content/Context;", "reasonCodeSelected", "", "isLegacyFlow", "", "stopId", DeeplinkManagerKt.QUERY_PARAM_CALLBACK, "Lkotlin/Function1;", "getIsStateMachineRunning", "handleBackPress", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ReportHazardHandler {
    boolean getIsStateMachineRunning();

    void handleBackPress();

    void startReportHazardFlow(Context context, String reasonCodeSelected, boolean isLegacyFlow, String stopId, Function1<? super Boolean, Unit> callback);
}
