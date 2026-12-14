package com.amazon.rabbit.android.presentation.promptfornetworkconnectivity;

import android.content.Intent;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.firebase.FirebaseCommonRegistrar$$ExternalSyntheticLambda0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PromptForNetworkConnectivityInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/presentation/promptfornetworkconnectivity/PromptForNetworkConnectivityCommand;", "", "<init>", "()V", "Complete", "OpenDeviceSettings", "Lcom/amazon/rabbit/android/presentation/promptfornetworkconnectivity/PromptForNetworkConnectivityCommand$Complete;", "Lcom/amazon/rabbit/android/presentation/promptfornetworkconnectivity/PromptForNetworkConnectivityCommand$OpenDeviceSettings;", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class PromptForNetworkConnectivityCommand {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: PromptForNetworkConnectivityInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/presentation/promptfornetworkconnectivity/PromptForNetworkConnectivityCommand$Complete;", "Lcom/amazon/rabbit/android/presentation/promptfornetworkconnectivity/PromptForNetworkConnectivityCommand;", "isNetworkConnected", "", "<init>", "(Z)V", "isNetworkConnected$RabbitAndroidCommon_release", "()Z", "component1", "component1$RabbitAndroidCommon_release", "copy", "equals", "other", "", "hashCode", "", "toString", "", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Complete extends PromptForNetworkConnectivityCommand {
        public static final int $stable = 0;
        private final boolean isNetworkConnected;

        public Complete(boolean z2) {
            super(null);
            this.isNetworkConnected = z2;
        }

        public static /* synthetic */ Complete copy$default(Complete complete, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = complete.isNetworkConnected;
            }
            return complete.copy(z2);
        }

        /* JADX INFO: renamed from: component1$RabbitAndroidCommon_release, reason: from getter */
        public final boolean getIsNetworkConnected() {
            return this.isNetworkConnected;
        }

        public final Complete copy(boolean isNetworkConnected) {
            return new Complete(isNetworkConnected);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Complete) && this.isNetworkConnected == ((Complete) other).isNetworkConnected;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isNetworkConnected);
        }

        public final boolean isNetworkConnected$RabbitAndroidCommon_release() {
            return this.isNetworkConnected;
        }

        public String toString() {
            return FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m("Complete(isNetworkConnected=", CrashDetailKeys.CLOSED_PARENTHESIS, this.isNetworkConnected);
        }
    }

    /* JADX INFO: compiled from: PromptForNetworkConnectivityInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/presentation/promptfornetworkconnectivity/PromptForNetworkConnectivityCommand$OpenDeviceSettings;", "Lcom/amazon/rabbit/android/presentation/promptfornetworkconnectivity/PromptForNetworkConnectivityCommand;", "intent", "Landroid/content/Intent;", "<init>", "(Landroid/content/Intent;)V", "getIntent$RabbitAndroidCommon_release", "()Landroid/content/Intent;", "component1", "component1$RabbitAndroidCommon_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class OpenDeviceSettings extends PromptForNetworkConnectivityCommand {
        public static final int $stable = 8;
        private final Intent intent;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OpenDeviceSettings(Intent intent) {
            super(null);
            Intrinsics.checkNotNullParameter(intent, "intent");
            this.intent = intent;
        }

        public static /* synthetic */ OpenDeviceSettings copy$default(OpenDeviceSettings openDeviceSettings, Intent intent, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                intent = openDeviceSettings.intent;
            }
            return openDeviceSettings.copy(intent);
        }

        /* JADX INFO: renamed from: component1$RabbitAndroidCommon_release, reason: from getter */
        public final Intent getIntent() {
            return this.intent;
        }

        public final OpenDeviceSettings copy(Intent intent) {
            Intrinsics.checkNotNullParameter(intent, "intent");
            return new OpenDeviceSettings(intent);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OpenDeviceSettings) && Intrinsics.areEqual(this.intent, ((OpenDeviceSettings) other).intent);
        }

        public final Intent getIntent$RabbitAndroidCommon_release() {
            return this.intent;
        }

        public int hashCode() {
            return this.intent.hashCode();
        }

        public String toString() {
            return "OpenDeviceSettings(intent=" + this.intent + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private PromptForNetworkConnectivityCommand() {
    }

    public /* synthetic */ PromptForNetworkConnectivityCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
