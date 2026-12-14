package com.amazon.flex.rabbit.sentinel.statemachine.states.takeSelfieManual.bric;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TakeSelfieSMContract.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u001a\u0010\u0013\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000f¨\u0006\u0016"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/statemachine/states/takeSelfieManual/bric/TakeSelfieSMContract;", "", "<init>", "()V", "requiredWidth", "", "getRequiredWidth", "()I", "requiredHeight", "getRequiredHeight", "takePhotoButtonText", "", "getTakePhotoButtonText", "()Ljava/lang/String;", "setTakePhotoButtonText", "(Ljava/lang/String;)V", "instructionsTitle", "getInstructionsTitle", "setInstructionsTitle", "tipsTitle", "getTipsTitle", "setTipsTitle", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TakeSelfieSMContract {
    public static final int $stable = 8;
    private final int requiredWidth = 640;
    private final int requiredHeight = 480;
    private String takePhotoButtonText = "";
    private String instructionsTitle = "";
    private String tipsTitle = "";

    public final String getInstructionsTitle() {
        return this.instructionsTitle;
    }

    public final int getRequiredHeight() {
        return this.requiredHeight;
    }

    public final int getRequiredWidth() {
        return this.requiredWidth;
    }

    public final String getTakePhotoButtonText() {
        return this.takePhotoButtonText;
    }

    public final String getTipsTitle() {
        return this.tipsTitle;
    }

    public final void setInstructionsTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.instructionsTitle = str;
    }

    public final void setTakePhotoButtonText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.takePhotoButtonText = str;
    }

    public final void setTipsTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tipsTitle = str;
    }
}
