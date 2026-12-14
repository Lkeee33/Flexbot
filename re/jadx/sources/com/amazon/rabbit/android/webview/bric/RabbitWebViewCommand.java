package com.amazon.rabbit.android.webview.bric;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazonaws.services.s3.internal.Constants;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RabbitWebViewContract.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/webview/bric/RabbitWebViewCommand;", "", "<init>", "()V", "HandlePageStarted", "HandlePageFinished", "HandleErrorNotification", "HandleBackPressed", "DispatchBackPressToParent", "CancelReadyTimer", "Lcom/amazon/rabbit/android/webview/bric/RabbitWebViewCommand$CancelReadyTimer;", "Lcom/amazon/rabbit/android/webview/bric/RabbitWebViewCommand$DispatchBackPressToParent;", "Lcom/amazon/rabbit/android/webview/bric/RabbitWebViewCommand$HandleBackPressed;", "Lcom/amazon/rabbit/android/webview/bric/RabbitWebViewCommand$HandleErrorNotification;", "Lcom/amazon/rabbit/android/webview/bric/RabbitWebViewCommand$HandlePageFinished;", "Lcom/amazon/rabbit/android/webview/bric/RabbitWebViewCommand$HandlePageStarted;", "RabbitAndroidWebView_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class RabbitWebViewCommand {

    /* JADX INFO: compiled from: RabbitWebViewContract.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/webview/bric/RabbitWebViewCommand$CancelReadyTimer;", "Lcom/amazon/rabbit/android/webview/bric/RabbitWebViewCommand;", "<init>", "()V", "RabbitAndroidWebView_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class CancelReadyTimer extends RabbitWebViewCommand {
        public static final CancelReadyTimer INSTANCE = new CancelReadyTimer();

        private CancelReadyTimer() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: RabbitWebViewContract.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/webview/bric/RabbitWebViewCommand$DispatchBackPressToParent;", "Lcom/amazon/rabbit/android/webview/bric/RabbitWebViewCommand;", "default", "Lkotlin/Function0;", "", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "getDefault", "()Lkotlin/jvm/functions/Function0;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidWebView_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DispatchBackPressToParent extends RabbitWebViewCommand {
        private final Function0<Unit> default;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DispatchBackPressToParent(Function0<Unit> function0) {
            super(null);
            Intrinsics.checkNotNullParameter(function0, "default");
            this.default = function0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ DispatchBackPressToParent copy$default(DispatchBackPressToParent dispatchBackPressToParent, Function0 function0, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                function0 = dispatchBackPressToParent.default;
            }
            return dispatchBackPressToParent.copy(function0);
        }

        public final Function0<Unit> component1() {
            return this.default;
        }

        public final DispatchBackPressToParent copy(Function0<Unit> function0) {
            Intrinsics.checkNotNullParameter(function0, "default");
            return new DispatchBackPressToParent(function0);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DispatchBackPressToParent) && Intrinsics.areEqual(this.default, ((DispatchBackPressToParent) other).default);
        }

        public final Function0<Unit> getDefault() {
            return this.default;
        }

        public int hashCode() {
            return this.default.hashCode();
        }

        public String toString() {
            return "DispatchBackPressToParent(default=" + this.default + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: RabbitWebViewContract.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/webview/bric/RabbitWebViewCommand$HandleBackPressed;", "Lcom/amazon/rabbit/android/webview/bric/RabbitWebViewCommand;", "<init>", "()V", "RabbitAndroidWebView_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class HandleBackPressed extends RabbitWebViewCommand {
        public static final HandleBackPressed INSTANCE = new HandleBackPressed();

        private HandleBackPressed() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: RabbitWebViewContract.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/webview/bric/RabbitWebViewCommand$HandleErrorNotification;", "Lcom/amazon/rabbit/android/webview/bric/RabbitWebViewCommand;", Constants.URL_ENCODING, "", "errorCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "getErrorCode", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidWebView_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class HandleErrorNotification extends RabbitWebViewCommand {
        private final String errorCode;
        private final String url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HandleErrorNotification(String url, String errorCode) {
            super(null);
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(errorCode, "errorCode");
            this.url = url;
            this.errorCode = errorCode;
        }

        public static /* synthetic */ HandleErrorNotification copy$default(HandleErrorNotification handleErrorNotification, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = handleErrorNotification.url;
            }
            if ((i2 & 2) != 0) {
                str2 = handleErrorNotification.errorCode;
            }
            return handleErrorNotification.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getErrorCode() {
            return this.errorCode;
        }

        public final HandleErrorNotification copy(String url, String errorCode) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(errorCode, "errorCode");
            return new HandleErrorNotification(url, errorCode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HandleErrorNotification)) {
                return false;
            }
            HandleErrorNotification handleErrorNotification = (HandleErrorNotification) other;
            return Intrinsics.areEqual(this.url, handleErrorNotification.url) && Intrinsics.areEqual(this.errorCode, handleErrorNotification.errorCode);
        }

        public final String getErrorCode() {
            return this.errorCode;
        }

        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            return this.errorCode.hashCode() + (this.url.hashCode() * 31);
        }

        public String toString() {
            return Q$$ExternalSyntheticOutline0.m("HandleErrorNotification(url=", this.url, ", errorCode=", this.errorCode, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: RabbitWebViewContract.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/webview/bric/RabbitWebViewCommand$HandlePageFinished;", "Lcom/amazon/rabbit/android/webview/bric/RabbitWebViewCommand;", Constants.URL_ENCODING, "", "<init>", "(Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidWebView_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class HandlePageFinished extends RabbitWebViewCommand {
        private final String url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HandlePageFinished(String url) {
            super(null);
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
        }

        public static /* synthetic */ HandlePageFinished copy$default(HandlePageFinished handlePageFinished, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = handlePageFinished.url;
            }
            return handlePageFinished.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        public final HandlePageFinished copy(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            return new HandlePageFinished(url);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof HandlePageFinished) && Intrinsics.areEqual(this.url, ((HandlePageFinished) other).url);
        }

        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            return this.url.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("HandlePageFinished(url=", this.url, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: RabbitWebViewContract.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/webview/bric/RabbitWebViewCommand$HandlePageStarted;", "Lcom/amazon/rabbit/android/webview/bric/RabbitWebViewCommand;", Constants.URL_ENCODING, "", "<init>", "(Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidWebView_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class HandlePageStarted extends RabbitWebViewCommand {
        private final String url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HandlePageStarted(String url) {
            super(null);
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
        }

        public static /* synthetic */ HandlePageStarted copy$default(HandlePageStarted handlePageStarted, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = handlePageStarted.url;
            }
            return handlePageStarted.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        public final HandlePageStarted copy(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            return new HandlePageStarted(url);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof HandlePageStarted) && Intrinsics.areEqual(this.url, ((HandlePageStarted) other).url);
        }

        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            return this.url.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("HandlePageStarted(url=", this.url, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private RabbitWebViewCommand() {
    }

    public /* synthetic */ RabbitWebViewCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
