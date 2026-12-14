package com.amazon.rabbit.android.presentation.promptfornetworkconnectivity;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PromptForNetworkConnectivityContract.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J&\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0005HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/presentation/promptfornetworkconnectivity/PromptForNetworkConnectivityContract;", "", "maxRetryAttempts", "", "networkUnavailableMessage", "", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;)V", "getMaxRetryAttempts", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getNetworkUnavailableMessage", "()Ljava/lang/String;", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/lang/String;)Lcom/amazon/rabbit/android/presentation/promptfornetworkconnectivity/PromptForNetworkConnectivityContract;", "equals", "", "other", "hashCode", "toString", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PromptForNetworkConnectivityContract {
    public static final int $stable = 0;
    private final Integer maxRetryAttempts;
    private final String networkUnavailableMessage;

    public PromptForNetworkConnectivityContract(Integer num, String str) {
        this.maxRetryAttempts = num;
        this.networkUnavailableMessage = str;
    }

    public static /* synthetic */ PromptForNetworkConnectivityContract copy$default(PromptForNetworkConnectivityContract promptForNetworkConnectivityContract, Integer num, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            num = promptForNetworkConnectivityContract.maxRetryAttempts;
        }
        if ((i2 & 2) != 0) {
            str = promptForNetworkConnectivityContract.networkUnavailableMessage;
        }
        return promptForNetworkConnectivityContract.copy(num, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getMaxRetryAttempts() {
        return this.maxRetryAttempts;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNetworkUnavailableMessage() {
        return this.networkUnavailableMessage;
    }

    public final PromptForNetworkConnectivityContract copy(Integer maxRetryAttempts, String networkUnavailableMessage) {
        return new PromptForNetworkConnectivityContract(maxRetryAttempts, networkUnavailableMessage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PromptForNetworkConnectivityContract)) {
            return false;
        }
        PromptForNetworkConnectivityContract promptForNetworkConnectivityContract = (PromptForNetworkConnectivityContract) other;
        return Intrinsics.areEqual(this.maxRetryAttempts, promptForNetworkConnectivityContract.maxRetryAttempts) && Intrinsics.areEqual(this.networkUnavailableMessage, promptForNetworkConnectivityContract.networkUnavailableMessage);
    }

    public final Integer getMaxRetryAttempts() {
        return this.maxRetryAttempts;
    }

    public final String getNetworkUnavailableMessage() {
        return this.networkUnavailableMessage;
    }

    public int hashCode() {
        Integer num = this.maxRetryAttempts;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.networkUnavailableMessage;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "PromptForNetworkConnectivityContract(maxRetryAttempts=" + this.maxRetryAttempts + ", networkUnavailableMessage=" + this.networkUnavailableMessage + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
