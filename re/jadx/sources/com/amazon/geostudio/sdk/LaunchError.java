package com.amazon.geostudio.sdk;

import a.F$$ExternalSyntheticOutline2;
import a.Q$$ExternalSyntheticOutline0;
import com.amazon.geostudio.sdk.renderer.TwaError;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazonaws.services.s3.internal.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LaunchError.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/geostudio/sdk/LaunchError;", "", "<init>", "()V", "NoNetwork", "TwaLaunchFailed", "WebViewLoadFailed", "WebViewRendererCrashed", "Unexpected", "Lcom/amazon/geostudio/sdk/LaunchError$NoNetwork;", "Lcom/amazon/geostudio/sdk/LaunchError$TwaLaunchFailed;", "Lcom/amazon/geostudio/sdk/LaunchError$Unexpected;", "Lcom/amazon/geostudio/sdk/LaunchError$WebViewLoadFailed;", "Lcom/amazon/geostudio/sdk/LaunchError$WebViewRendererCrashed;", "GeoStudioAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class LaunchError {

    /* JADX INFO: compiled from: LaunchError.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/geostudio/sdk/LaunchError$NoNetwork;", "Lcom/amazon/geostudio/sdk/LaunchError;", "<init>", "()V", "GeoStudioAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class NoNetwork extends LaunchError {
        public static final NoNetwork INSTANCE = new NoNetwork();

        private NoNetwork() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: LaunchError.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/geostudio/sdk/LaunchError$TwaLaunchFailed;", "Lcom/amazon/geostudio/sdk/LaunchError;", "twaError", "Lcom/amazon/geostudio/sdk/renderer/TwaError;", "<init>", "(Lcom/amazon/geostudio/sdk/renderer/TwaError;)V", "getTwaError", "()Lcom/amazon/geostudio/sdk/renderer/TwaError;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "GeoStudioAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class TwaLaunchFailed extends LaunchError {
        private final TwaError twaError;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TwaLaunchFailed(TwaError twaError) {
            super(null);
            Intrinsics.checkNotNullParameter(twaError, "twaError");
            this.twaError = twaError;
        }

        public static /* synthetic */ TwaLaunchFailed copy$default(TwaLaunchFailed twaLaunchFailed, TwaError twaError, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                twaError = twaLaunchFailed.twaError;
            }
            return twaLaunchFailed.copy(twaError);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TwaError getTwaError() {
            return this.twaError;
        }

        public final TwaLaunchFailed copy(TwaError twaError) {
            Intrinsics.checkNotNullParameter(twaError, "twaError");
            return new TwaLaunchFailed(twaError);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TwaLaunchFailed) && this.twaError == ((TwaLaunchFailed) other).twaError;
        }

        public final TwaError getTwaError() {
            return this.twaError;
        }

        public int hashCode() {
            return this.twaError.hashCode();
        }

        public String toString() {
            return "TwaLaunchFailed(twaError=" + this.twaError + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: LaunchError.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/geostudio/sdk/LaunchError$Unexpected;", "Lcom/amazon/geostudio/sdk/LaunchError;", "cause", "", "<init>", "(Ljava/lang/Throwable;)V", "getCause", "()Ljava/lang/Throwable;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "GeoStudioAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Unexpected extends LaunchError {
        private final Throwable cause;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Unexpected(Throwable cause) {
            super(null);
            Intrinsics.checkNotNullParameter(cause, "cause");
            this.cause = cause;
        }

        public static /* synthetic */ Unexpected copy$default(Unexpected unexpected, Throwable th, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                th = unexpected.cause;
            }
            return unexpected.copy(th);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Throwable getCause() {
            return this.cause;
        }

        public final Unexpected copy(Throwable cause) {
            Intrinsics.checkNotNullParameter(cause, "cause");
            return new Unexpected(cause);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Unexpected) && Intrinsics.areEqual(this.cause, ((Unexpected) other).cause);
        }

        public final Throwable getCause() {
            return this.cause;
        }

        public int hashCode() {
            return this.cause.hashCode();
        }

        public String toString() {
            return F$$ExternalSyntheticOutline2.m("Unexpected(cause=", this.cause, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: LaunchError.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/amazon/geostudio/sdk/LaunchError$WebViewLoadFailed;", "Lcom/amazon/geostudio/sdk/LaunchError;", Constants.URL_ENCODING, "", "details", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "getDetails", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "GeoStudioAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class WebViewLoadFailed extends LaunchError {
        private final String details;
        private final String url;

        /* JADX WARN: Multi-variable type inference failed */
        public WebViewLoadFailed() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public WebViewLoadFailed(String str, String str2) {
            super(null);
            this.url = str;
            this.details = str2;
        }

        public /* synthetic */ WebViewLoadFailed(String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2);
        }

        public static /* synthetic */ WebViewLoadFailed copy$default(WebViewLoadFailed webViewLoadFailed, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = webViewLoadFailed.url;
            }
            if ((i2 & 2) != 0) {
                str2 = webViewLoadFailed.details;
            }
            return webViewLoadFailed.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDetails() {
            return this.details;
        }

        public final WebViewLoadFailed copy(String url, String details) {
            return new WebViewLoadFailed(url, details);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof WebViewLoadFailed)) {
                return false;
            }
            WebViewLoadFailed webViewLoadFailed = (WebViewLoadFailed) other;
            return Intrinsics.areEqual(this.url, webViewLoadFailed.url) && Intrinsics.areEqual(this.details, webViewLoadFailed.details);
        }

        public final String getDetails() {
            return this.details;
        }

        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            String str = this.url;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.details;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return Q$$ExternalSyntheticOutline0.m("WebViewLoadFailed(url=", this.url, ", details=", this.details, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: LaunchError.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/geostudio/sdk/LaunchError$WebViewRendererCrashed;", "Lcom/amazon/geostudio/sdk/LaunchError;", "<init>", "()V", "GeoStudioAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class WebViewRendererCrashed extends LaunchError {
        public static final WebViewRendererCrashed INSTANCE = new WebViewRendererCrashed();

        private WebViewRendererCrashed() {
            super(null);
        }
    }

    private LaunchError() {
    }

    public /* synthetic */ LaunchError(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
