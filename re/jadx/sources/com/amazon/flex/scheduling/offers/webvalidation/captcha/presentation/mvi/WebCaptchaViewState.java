package com.amazon.flex.scheduling.offers.webvalidation.captcha.presentation.mvi;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.mvi.ViewState;
import com.amazon.flex.scheduling.shared.models.DataFailure;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazonaws.services.s3.internal.Constants;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WebCaptchaViewState.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/offers/webvalidation/captcha/presentation/mvi/WebCaptchaViewState;", "Lcom/amazon/flex/scheduling/mvi/ViewState;", "LaunchCaptchaUrl", "WebCaptchaFailed", "WebCaptchaSuccess", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface WebCaptchaViewState extends ViewState {

    /* JADX INFO: compiled from: WebCaptchaViewState.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/flex/scheduling/offers/webvalidation/captcha/presentation/mvi/WebCaptchaViewState$LaunchCaptchaUrl;", "Lcom/amazon/flex/scheduling/offers/webvalidation/captcha/presentation/mvi/WebCaptchaViewState;", Constants.URL_ENCODING, "", "<init>", "(Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class LaunchCaptchaUrl implements WebCaptchaViewState {
        public static final int $stable = 0;
        private final String url;

        public LaunchCaptchaUrl(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
        }

        public static /* synthetic */ LaunchCaptchaUrl copy$default(LaunchCaptchaUrl launchCaptchaUrl, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = launchCaptchaUrl.url;
            }
            return launchCaptchaUrl.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        public final LaunchCaptchaUrl copy(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            return new LaunchCaptchaUrl(url);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LaunchCaptchaUrl) && Intrinsics.areEqual(this.url, ((LaunchCaptchaUrl) other).url);
        }

        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            return this.url.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("LaunchCaptchaUrl(url=", this.url, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: WebCaptchaViewState.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/flex/scheduling/offers/webvalidation/captcha/presentation/mvi/WebCaptchaViewState$WebCaptchaFailed;", "Lcom/amazon/flex/scheduling/offers/webvalidation/captcha/presentation/mvi/WebCaptchaViewState;", "failureReason", "Lcom/amazon/flex/scheduling/shared/models/DataFailure;", "<init>", "(Lcom/amazon/flex/scheduling/shared/models/DataFailure;)V", "getFailureReason", "()Lcom/amazon/flex/scheduling/shared/models/DataFailure;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class WebCaptchaFailed implements WebCaptchaViewState {
        public static final int $stable = 0;
        private final DataFailure failureReason;

        public WebCaptchaFailed(DataFailure failureReason) {
            Intrinsics.checkNotNullParameter(failureReason, "failureReason");
            this.failureReason = failureReason;
        }

        public static /* synthetic */ WebCaptchaFailed copy$default(WebCaptchaFailed webCaptchaFailed, DataFailure dataFailure, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                dataFailure = webCaptchaFailed.failureReason;
            }
            return webCaptchaFailed.copy(dataFailure);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final DataFailure getFailureReason() {
            return this.failureReason;
        }

        public final WebCaptchaFailed copy(DataFailure failureReason) {
            Intrinsics.checkNotNullParameter(failureReason, "failureReason");
            return new WebCaptchaFailed(failureReason);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof WebCaptchaFailed) && Intrinsics.areEqual(this.failureReason, ((WebCaptchaFailed) other).failureReason);
        }

        public final DataFailure getFailureReason() {
            return this.failureReason;
        }

        public int hashCode() {
            return this.failureReason.hashCode();
        }

        public String toString() {
            return "WebCaptchaFailed(failureReason=" + this.failureReason + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: WebCaptchaViewState.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/offers/webvalidation/captcha/presentation/mvi/WebCaptchaViewState$WebCaptchaSuccess;", "Lcom/amazon/flex/scheduling/offers/webvalidation/captcha/presentation/mvi/WebCaptchaViewState;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class WebCaptchaSuccess implements WebCaptchaViewState {
        public static final int $stable = 0;
        public static final WebCaptchaSuccess INSTANCE = new WebCaptchaSuccess();

        private WebCaptchaSuccess() {
        }
    }
}
