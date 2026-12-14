package com.amazon.rabbit.android.onroad.stops.skipstatus.update;

import android.os.Bundle;
import com.amazon.rabbit.android.data.stops.MagicStopsDaoConstants;
import com.amazon.rabbit.android.onroad.core.stops.Stops;
import com.amazon.rabbit.android.shared.deeplinking.DeeplinkManagerKt;
import com.amazon.rabbit.brics.Interactor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UpdateLegacyStopsSkipStatusInteractor.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0014B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0014J\r\u0010\u0012\u001a\u00020\u000fH\u0000¢\u0006\u0002\b\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u00020\tX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/onroad/stops/skipstatus/update/UpdateLegacyStopsSkipStatusInteractor;", "Lcom/amazon/rabbit/brics/Interactor;", "contract", "Lcom/amazon/rabbit/android/onroad/stops/skipstatus/update/UpdateLegacyStopsSkipStatusContract;", MagicStopsDaoConstants.TABLE_STOPS, "Lcom/amazon/rabbit/android/onroad/core/stops/Stops;", "<init>", "(Lcom/amazon/rabbit/android/onroad/stops/skipstatus/update/UpdateLegacyStopsSkipStatusContract;Lcom/amazon/rabbit/android/onroad/core/stops/Stops;)V", DeeplinkManagerKt.QUERY_PARAM_CALLBACK, "Lcom/amazon/rabbit/android/onroad/stops/skipstatus/update/UpdateLegacyStopsSkipStatusInteractor$UpdateLegacyStopStatusCallback;", "getCallback", "()Lcom/amazon/rabbit/android/onroad/stops/skipstatus/update/UpdateLegacyStopsSkipStatusInteractor$UpdateLegacyStopStatusCallback;", "setCallback", "(Lcom/amazon/rabbit/android/onroad/stops/skipstatus/update/UpdateLegacyStopsSkipStatusInteractor$UpdateLegacyStopStatusCallback;)V", "onAttach", "", "savedState", "Landroid/os/Bundle;", "initiate", "initiate$RabbitAndroidOnRoad_release", "UpdateLegacyStopStatusCallback", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class UpdateLegacyStopsSkipStatusInteractor extends Interactor {
    public UpdateLegacyStopStatusCallback callback;
    private final UpdateLegacyStopsSkipStatusContract contract;
    private final Stops stops;

    /* JADX INFO: compiled from: UpdateLegacyStopsSkipStatusInteractor.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/onroad/stops/skipstatus/update/UpdateLegacyStopsSkipStatusInteractor$UpdateLegacyStopStatusCallback;", "", "onComplete", "", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface UpdateLegacyStopStatusCallback {
        void onComplete();
    }

    public UpdateLegacyStopsSkipStatusInteractor(UpdateLegacyStopsSkipStatusContract contract, Stops stops) {
        Intrinsics.checkNotNullParameter(contract, "contract");
        Intrinsics.checkNotNullParameter(stops, "stops");
        this.contract = contract;
        this.stops = stops;
    }

    public final UpdateLegacyStopStatusCallback getCallback() {
        UpdateLegacyStopStatusCallback updateLegacyStopStatusCallback = this.callback;
        if (updateLegacyStopStatusCallback != null) {
            return updateLegacyStopStatusCallback;
        }
        Intrinsics.throwUninitializedPropertyAccessException(DeeplinkManagerKt.QUERY_PARAM_CALLBACK);
        return null;
    }

    public final void initiate$RabbitAndroidOnRoad_release() {
        this.stops.markPreviousStopsAsSkipped(this.contract.getStopId$RabbitAndroidOnRoad_release());
        getCallback().onComplete();
    }

    @Override // com.amazon.rabbit.brics.Interactor
    public void onAttach(Bundle savedState) {
        super.onAttach(savedState);
        initiate$RabbitAndroidOnRoad_release();
    }

    public final void setCallback(UpdateLegacyStopStatusCallback updateLegacyStopStatusCallback) {
        Intrinsics.checkNotNullParameter(updateLegacyStopStatusCallback, "<set-?>");
        this.callback = updateLegacyStopStatusCallback;
    }
}
