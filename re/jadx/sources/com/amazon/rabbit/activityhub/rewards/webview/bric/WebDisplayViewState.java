package com.amazon.rabbit.activityhub.rewards.webview.bric;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazonaws.services.s3.internal.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WebDisplayViewInteractor.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/activityhub/rewards/webview/bric/WebDisplayViewState;", "", "isVisible", "", Constants.URL_ENCODING, "", "<init>", "(ZLjava/lang/String;)V", "()Z", "getUrl", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WebDisplayViewState {
    public static final int $stable = 0;
    private final boolean isVisible;
    private final String url;

    public WebDisplayViewState(boolean z2, String str) {
        this.isVisible = z2;
        this.url = str;
    }

    public /* synthetic */ WebDisplayViewState(boolean z2, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(z2, (i2 & 2) != 0 ? null : str);
    }

    public static /* synthetic */ WebDisplayViewState copy$default(WebDisplayViewState webDisplayViewState, boolean z2, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = webDisplayViewState.isVisible;
        }
        if ((i2 & 2) != 0) {
            str = webDisplayViewState.url;
        }
        return webDisplayViewState.copy(z2, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsVisible() {
        return this.isVisible;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    public final WebDisplayViewState copy(boolean isVisible, String url) {
        return new WebDisplayViewState(isVisible, url);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WebDisplayViewState)) {
            return false;
        }
        WebDisplayViewState webDisplayViewState = (WebDisplayViewState) other;
        return this.isVisible == webDisplayViewState.isVisible && Intrinsics.areEqual(this.url, webDisplayViewState.url);
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isVisible) * 31;
        String str = this.url;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final boolean isVisible() {
        return this.isVisible;
    }

    public String toString() {
        return "WebDisplayViewState(isVisible=" + this.isVisible + ", url=" + this.url + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
