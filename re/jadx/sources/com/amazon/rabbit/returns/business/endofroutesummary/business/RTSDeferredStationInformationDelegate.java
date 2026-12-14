package com.amazon.rabbit.returns.business.endofroutesummary.business;

import com.amazon.geo.mapsv2.internal.ActionJournalCrashListener;
import com.amazon.rabbit.android.payment.ezetap.EzetapConstants;
import kotlin.Metadata;

/* JADX INFO: compiled from: RTSDeferredStationInformationDelegate.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0005H&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0005H&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/returns/business/endofroutesummary/business/RTSDeferredStationInformationDelegate;", "", "onGetStationCode", "", EzetapConstants.CODE, "", "onGetStationAwayDistance", "distance", "onGetStationAwayTime", ActionJournalCrashListener.ACTION_JOURNAL_LOG_TIME, "onRingDoorbell", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RTSDeferredStationInformationDelegate {
    void onGetStationAwayDistance(String distance);

    void onGetStationAwayTime(String time);

    void onGetStationCode(String code);

    void onRingDoorbell(String time);
}
