package com.amazon.rabbit.android.presentation.loadingscreen;

import a.F$$ExternalSyntheticOutline0;
import androidx.camera.camera2.internal.Camera2CapturePipeline$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LoadingScreenContract.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0006HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/android/presentation/loadingscreen/LoadingScreenContract;", "", "timeoutInSecs", "", "progressIntervalInSecs", "loadingScreenMessage", "", "backgroundStyle", "Lcom/amazon/rabbit/android/presentation/loadingscreen/LoadingScreenBackground;", "<init>", "(IILjava/lang/String;Lcom/amazon/rabbit/android/presentation/loadingscreen/LoadingScreenBackground;)V", "getTimeoutInSecs", "()I", "getProgressIntervalInSecs", "getLoadingScreenMessage", "()Ljava/lang/String;", "getBackgroundStyle", "()Lcom/amazon/rabbit/android/presentation/loadingscreen/LoadingScreenBackground;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LoadingScreenContract {
    public static final int $stable = 0;
    private final LoadingScreenBackground backgroundStyle;
    private final String loadingScreenMessage;
    private final int progressIntervalInSecs;
    private final int timeoutInSecs;

    public LoadingScreenContract() {
        this(0, 0, null, null, 15, null);
    }

    public LoadingScreenContract(int i2, int i3, String str, LoadingScreenBackground backgroundStyle) {
        Intrinsics.checkNotNullParameter(backgroundStyle, "backgroundStyle");
        this.timeoutInSecs = i2;
        this.progressIntervalInSecs = i3;
        this.loadingScreenMessage = str;
        this.backgroundStyle = backgroundStyle;
    }

    public /* synthetic */ LoadingScreenContract(int i2, int i3, String str, LoadingScreenBackground loadingScreenBackground, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0 : i2, (i4 & 2) != 0 ? 1 : i3, (i4 & 4) != 0 ? null : str, (i4 & 8) != 0 ? LoadingScreenBackground.SOLID : loadingScreenBackground);
    }

    public static /* synthetic */ LoadingScreenContract copy$default(LoadingScreenContract loadingScreenContract, int i2, int i3, String str, LoadingScreenBackground loadingScreenBackground, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = loadingScreenContract.timeoutInSecs;
        }
        if ((i4 & 2) != 0) {
            i3 = loadingScreenContract.progressIntervalInSecs;
        }
        if ((i4 & 4) != 0) {
            str = loadingScreenContract.loadingScreenMessage;
        }
        if ((i4 & 8) != 0) {
            loadingScreenBackground = loadingScreenContract.backgroundStyle;
        }
        return loadingScreenContract.copy(i2, i3, str, loadingScreenBackground);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getTimeoutInSecs() {
        return this.timeoutInSecs;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getProgressIntervalInSecs() {
        return this.progressIntervalInSecs;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLoadingScreenMessage() {
        return this.loadingScreenMessage;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final LoadingScreenBackground getBackgroundStyle() {
        return this.backgroundStyle;
    }

    public final LoadingScreenContract copy(int timeoutInSecs, int progressIntervalInSecs, String loadingScreenMessage, LoadingScreenBackground backgroundStyle) {
        Intrinsics.checkNotNullParameter(backgroundStyle, "backgroundStyle");
        return new LoadingScreenContract(timeoutInSecs, progressIntervalInSecs, loadingScreenMessage, backgroundStyle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoadingScreenContract)) {
            return false;
        }
        LoadingScreenContract loadingScreenContract = (LoadingScreenContract) other;
        return this.timeoutInSecs == loadingScreenContract.timeoutInSecs && this.progressIntervalInSecs == loadingScreenContract.progressIntervalInSecs && Intrinsics.areEqual(this.loadingScreenMessage, loadingScreenContract.loadingScreenMessage) && this.backgroundStyle == loadingScreenContract.backgroundStyle;
    }

    public final LoadingScreenBackground getBackgroundStyle() {
        return this.backgroundStyle;
    }

    public final String getLoadingScreenMessage() {
        return this.loadingScreenMessage;
    }

    public final int getProgressIntervalInSecs() {
        return this.progressIntervalInSecs;
    }

    public final int getTimeoutInSecs() {
        return this.timeoutInSecs;
    }

    public int hashCode() {
        int iM = F$$ExternalSyntheticOutline0.m(this.progressIntervalInSecs, Integer.hashCode(this.timeoutInSecs) * 31, 31);
        String str = this.loadingScreenMessage;
        return this.backgroundStyle.hashCode() + ((iM + (str == null ? 0 : str.hashCode())) * 31);
    }

    public String toString() {
        int i2 = this.timeoutInSecs;
        int i3 = this.progressIntervalInSecs;
        String str = this.loadingScreenMessage;
        LoadingScreenBackground loadingScreenBackground = this.backgroundStyle;
        StringBuilder sbM = Camera2CapturePipeline$$ExternalSyntheticOutline0.m("LoadingScreenContract(timeoutInSecs=", i2, ", progressIntervalInSecs=", i3, ", loadingScreenMessage=");
        sbM.append(str);
        sbM.append(", backgroundStyle=");
        sbM.append(loadingScreenBackground);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
