package com.amazon.flex.rabbit.sentinel.statemachine.states.blockedScreen.bric;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BlockedScreenContract.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001a\u0010\u0010\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/statemachine/states/blockedScreen/bric/BlockedScreenContract;", "", "<init>", "()V", "screenTitle", "", "getScreenTitle", "()Ljava/lang/String;", "setScreenTitle", "(Ljava/lang/String;)V", "headerText", "getHeaderText", "setHeaderText", "secondaryText", "getSecondaryText", "setSecondaryText", "buttonText", "getButtonText", "setButtonText", "buttonAction", "Lcom/amazon/flex/rabbit/sentinel/statemachine/states/blockedScreen/bric/ButtonAction;", "getButtonAction", "()Lcom/amazon/flex/rabbit/sentinel/statemachine/states/blockedScreen/bric/ButtonAction;", "setButtonAction", "(Lcom/amazon/flex/rabbit/sentinel/statemachine/states/blockedScreen/bric/ButtonAction;)V", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BlockedScreenContract {
    public static final int $stable = 8;
    private String screenTitle = "";
    private String headerText = "";
    private String secondaryText = "";
    private String buttonText = "";
    private ButtonAction buttonAction = ButtonAction.CallSupport;

    public final ButtonAction getButtonAction() {
        return this.buttonAction;
    }

    public final String getButtonText() {
        return this.buttonText;
    }

    public final String getHeaderText() {
        return this.headerText;
    }

    public final String getScreenTitle() {
        return this.screenTitle;
    }

    public final String getSecondaryText() {
        return this.secondaryText;
    }

    public final void setButtonAction(ButtonAction buttonAction) {
        Intrinsics.checkNotNullParameter(buttonAction, "<set-?>");
        this.buttonAction = buttonAction;
    }

    public final void setButtonText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.buttonText = str;
    }

    public final void setHeaderText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.headerText = str;
    }

    public final void setScreenTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.screenTitle = str;
    }

    public final void setSecondaryText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.secondaryText = str;
    }
}
