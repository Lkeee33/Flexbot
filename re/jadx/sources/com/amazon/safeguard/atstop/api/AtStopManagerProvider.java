package com.amazon.safeguard.atstop.api;

import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: AtStopManagerProvider.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004J\u0019\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bH&¢\u0006\u0002\u0010\tJ\u0010\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000bH\u0016¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/amazon/safeguard/atstop/api/AtStopManagerProvider;", "", "show", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchEnforcements", "acknowledged", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "", "(Ljava/lang/Long;)V", "observeShowSummaryViewModel", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/amazon/safeguard/atstop/api/AtStopViewModel;", "at-stop-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface AtStopManagerProvider {

    /* JADX INFO: compiled from: AtStopManagerProvider.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static StateFlow<AtStopViewModel> observeShowSummaryViewModel(AtStopManagerProvider atStopManagerProvider) {
            return AtStopManagerProvider.super.observeShowSummaryViewModel();
        }
    }

    static /* synthetic */ void acknowledged$default(AtStopManagerProvider atStopManagerProvider, Long l2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: acknowledged");
        }
        if ((i2 & 1) != 0) {
            l2 = null;
        }
        atStopManagerProvider.acknowledged(l2);
    }

    void acknowledged(Long timestamp);

    Object fetchEnforcements(Continuation<? super Unit> continuation);

    default StateFlow<AtStopViewModel> observeShowSummaryViewModel() {
        return StateFlowKt.MutableStateFlow(null);
    }

    Object show(Continuation<? super Unit> continuation);
}
