package com.amazon.rabbit.android.presentation.alert.dialog;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.amazon.rabbit.android.presentation.itinerary.injection.RouteInjectionReconnectSyncTrigger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CallSupportAgentViewModel.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 %2\u00020\u0001:\u0001%B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0006J\u000e\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u0012J\u000e\u0010\u001f\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020\u0006J\u000e\u0010!\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020\u0006J\u000e\u0010#\u001a\u00020\u001b2\u0006\u0010$\u001a\u00020\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b8F¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\b8F¢\u0006\u0006\u001a\u0004\b\r\u0010\nR\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\b8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\nR\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\b8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\nR\u001c\u0010\u0015\u001a\u0010\u0012\f\u0012\n \u0017*\u0004\u0018\u00010\u00160\u00160\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00160\b8F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\n¨\u0006&"}, d2 = {"Lcom/amazon/rabbit/android/presentation/alert/dialog/CallSupportAgentViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "titleTextMutableLiveData", "Landroidx/lifecycle/MutableLiveData;", "", "titleTextLiveData", "Landroidx/lifecycle/LiveData;", "getTitleTextLiveData", "()Landroidx/lifecycle/LiveData;", "messageTextMutableLiveData", "messageTextLiveData", "getMessageTextLiveData", "callButtonTextMutableLiveData", "callButtonTextLiveData", "getCallButtonTextLiveData", "callWaitTimeMutableLiveData", "", "callWaitTimeLiveData", "getCallWaitTimeLiveData", "callToAgentRequestSucceededMutableLiveData", "", "kotlin.jvm.PlatformType", "callToAgentRequestSucceededLiveData", "getCallToAgentRequestSucceededLiveData", "setTitleText", "", "titleText", "setCallWaitTime", "waitTime", "setMessageText", "messageText", "setCallButtonText", "callButtonText", "setCallToAgentSucceeded", RouteInjectionReconnectSyncTrigger.RECONNECT_SUCCEEDED, "Companion", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CallSupportAgentViewModel extends ViewModel {
    public static final int $stable = 8;
    private static final String TAG = "CallSupportAgentViewModel";
    private final MutableLiveData<String> titleTextMutableLiveData = new MutableLiveData<>();
    private final MutableLiveData<String> messageTextMutableLiveData = new MutableLiveData<>();
    private final MutableLiveData<String> callButtonTextMutableLiveData = new MutableLiveData<>();
    private final MutableLiveData<Long> callWaitTimeMutableLiveData = new MutableLiveData<>();
    private final MutableLiveData<Boolean> callToAgentRequestSucceededMutableLiveData = new MutableLiveData<>(Boolean.FALSE);

    public final LiveData<String> getCallButtonTextLiveData() {
        return this.callButtonTextMutableLiveData;
    }

    public final LiveData<Boolean> getCallToAgentRequestSucceededLiveData() {
        return this.callToAgentRequestSucceededMutableLiveData;
    }

    public final LiveData<Long> getCallWaitTimeLiveData() {
        return this.callWaitTimeMutableLiveData;
    }

    public final LiveData<String> getMessageTextLiveData() {
        return this.messageTextMutableLiveData;
    }

    public final LiveData<String> getTitleTextLiveData() {
        return this.titleTextMutableLiveData;
    }

    public final void setCallButtonText(String callButtonText) {
        Intrinsics.checkNotNullParameter(callButtonText, "callButtonText");
        this.callButtonTextMutableLiveData.postValue(callButtonText);
    }

    public final void setCallToAgentSucceeded(boolean succeeded) {
        this.callToAgentRequestSucceededMutableLiveData.postValue(Boolean.valueOf(succeeded));
    }

    public final void setCallWaitTime(long waitTime) {
        this.callWaitTimeMutableLiveData.postValue(Long.valueOf(waitTime));
    }

    public final void setMessageText(String messageText) {
        Intrinsics.checkNotNullParameter(messageText, "messageText");
        this.messageTextMutableLiveData.postValue(messageText);
    }

    public final void setTitleText(String titleText) {
        Intrinsics.checkNotNullParameter(titleText, "titleText");
        this.titleTextMutableLiveData.postValue(titleText);
    }
}
