package com.amazon.rabbit.returns.business.endofroutesummary.business;

import kotlin.Metadata;

/* JADX INFO: compiled from: RTSStationInformationProvider.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0003H&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/returns/business/endofroutesummary/business/RTSStationInformationProvider;", "", "setDelegate", "", "delegate", "Lcom/amazon/rabbit/returns/business/endofroutesummary/business/RTSDeferredStationInformationDelegate;", "getStationCode", "getStationAwayDistance", "getStationAwayTime", "notifyRingDoorbell", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RTSStationInformationProvider {
    void getStationAwayDistance();

    void getStationAwayTime();

    void getStationCode();

    void notifyRingDoorbell();

    void setDelegate(RTSDeferredStationInformationDelegate delegate);
}
