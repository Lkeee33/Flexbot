package com.amazon.rabbit.android.communication.business;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.business.tasks.Callback;
import com.amazon.rabbit.android.data.tcs.EligibilityStatus;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IsCustomerOptedOutChatCallBack.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B=\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\f\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000e\u001a\u00020\u0003H\u0016¢\u0006\u0002\u0010\u000fJ\b\u0010\u0010\u001a\u00020\u0006H\u0016J\u0010\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0002H\u0016J\b\u0010\u0013\u001a\u00020\u0006H\u0016R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/communication/business/IsCustomerOptedOutChatCallBack;", "Lcom/amazon/rabbit/android/business/tasks/Callback;", "Lcom/amazon/rabbit/android/data/tcs/EligibilityStatus;", "", "failedCallback", "Lkotlin/Function1;", "", "networkErrorCallback", "Lkotlin/Function0;", "successCallback", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "onRequestFailed", "errorAttribute", "errorCode", "(Ljava/lang/Integer;I)V", "onNetworkFailure", "onSuccess", "arg", "onExecutionStart", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class IsCustomerOptedOutChatCallBack implements Callback<EligibilityStatus, Integer> {
    public static final int $stable = 0;
    private final Function1<Integer, Unit> failedCallback;
    private final Function0<Unit> networkErrorCallback;
    private final Function1<EligibilityStatus, Unit> successCallback;

    /* JADX WARN: Multi-variable type inference failed */
    public IsCustomerOptedOutChatCallBack(Function1<? super Integer, Unit> failedCallback, Function0<Unit> networkErrorCallback, Function1<? super EligibilityStatus, Unit> successCallback) {
        Intrinsics.checkNotNullParameter(failedCallback, "failedCallback");
        Intrinsics.checkNotNullParameter(networkErrorCallback, "networkErrorCallback");
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        this.failedCallback = failedCallback;
        this.networkErrorCallback = networkErrorCallback;
        this.successCallback = successCallback;
    }

    @Override // com.amazon.rabbit.android.business.tasks.Callback
    public void onExecutionStart() {
    }

    @Override // com.amazon.rabbit.android.business.tasks.Callback
    public void onNetworkFailure() {
        this.networkErrorCallback.invoke();
    }

    @Override // com.amazon.rabbit.android.business.tasks.Callback
    public void onRequestFailed(Integer errorAttribute, int errorCode) {
        this.failedCallback.invoke(Integer.valueOf(errorCode));
    }

    @Override // com.amazon.rabbit.android.business.tasks.Callback
    public void onSuccess(EligibilityStatus arg) {
        Intrinsics.checkNotNullParameter(arg, "arg");
        this.successCallback.invoke(arg);
    }
}
