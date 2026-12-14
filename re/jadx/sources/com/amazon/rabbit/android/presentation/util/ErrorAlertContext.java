package com.amazon.rabbit.android.presentation.util;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ErrorAlertContextUtils.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/presentation/util/ErrorAlertContext;", "", "<init>", "()V", "Medium", "Large", "Lcom/amazon/rabbit/android/presentation/util/ErrorAlertContext$Large;", "Lcom/amazon/rabbit/android/presentation/util/ErrorAlertContext$Medium;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ErrorAlertContext {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: ErrorAlertContextUtils.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J5\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/android/presentation/util/ErrorAlertContext$Large;", "Lcom/amazon/rabbit/android/presentation/util/ErrorAlertContext;", "errorTitle", "", "errorMessage", "callToActionButtonText", "ctaButtonClickCallbackMetadata", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "getErrorTitle", "()Ljava/lang/String;", "getErrorMessage", "getCallToActionButtonText", "getCtaButtonClickCallbackMetadata", "()Ljava/lang/Object;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Large extends ErrorAlertContext {
        public static final int $stable = 8;
        private final String callToActionButtonText;
        private final Object ctaButtonClickCallbackMetadata;
        private final String errorMessage;
        private final String errorTitle;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Large(String errorTitle, String str, String str2, Object ctaButtonClickCallbackMetadata) {
            super(null);
            Intrinsics.checkNotNullParameter(errorTitle, "errorTitle");
            Intrinsics.checkNotNullParameter(ctaButtonClickCallbackMetadata, "ctaButtonClickCallbackMetadata");
            this.errorTitle = errorTitle;
            this.errorMessage = str;
            this.callToActionButtonText = str2;
            this.ctaButtonClickCallbackMetadata = ctaButtonClickCallbackMetadata;
        }

        public /* synthetic */ Large(String str, String str2, String str3, Object obj, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, obj);
        }

        public static /* synthetic */ Large copy$default(Large large, String str, String str2, String str3, Object obj, int i2, Object obj2) {
            if ((i2 & 1) != 0) {
                str = large.errorTitle;
            }
            if ((i2 & 2) != 0) {
                str2 = large.errorMessage;
            }
            if ((i2 & 4) != 0) {
                str3 = large.callToActionButtonText;
            }
            if ((i2 & 8) != 0) {
                obj = large.ctaButtonClickCallbackMetadata;
            }
            return large.copy(str, str2, str3, obj);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getErrorTitle() {
            return this.errorTitle;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getErrorMessage() {
            return this.errorMessage;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getCallToActionButtonText() {
            return this.callToActionButtonText;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Object getCtaButtonClickCallbackMetadata() {
            return this.ctaButtonClickCallbackMetadata;
        }

        public final Large copy(String errorTitle, String errorMessage, String callToActionButtonText, Object ctaButtonClickCallbackMetadata) {
            Intrinsics.checkNotNullParameter(errorTitle, "errorTitle");
            Intrinsics.checkNotNullParameter(ctaButtonClickCallbackMetadata, "ctaButtonClickCallbackMetadata");
            return new Large(errorTitle, errorMessage, callToActionButtonText, ctaButtonClickCallbackMetadata);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Large)) {
                return false;
            }
            Large large = (Large) other;
            return Intrinsics.areEqual(this.errorTitle, large.errorTitle) && Intrinsics.areEqual(this.errorMessage, large.errorMessage) && Intrinsics.areEqual(this.callToActionButtonText, large.callToActionButtonText) && Intrinsics.areEqual(this.ctaButtonClickCallbackMetadata, large.ctaButtonClickCallbackMetadata);
        }

        public final String getCallToActionButtonText() {
            return this.callToActionButtonText;
        }

        public final Object getCtaButtonClickCallbackMetadata() {
            return this.ctaButtonClickCallbackMetadata;
        }

        public final String getErrorMessage() {
            return this.errorMessage;
        }

        public final String getErrorTitle() {
            return this.errorTitle;
        }

        public int hashCode() {
            int iHashCode = this.errorTitle.hashCode() * 31;
            String str = this.errorMessage;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.callToActionButtonText;
            return this.ctaButtonClickCallbackMetadata.hashCode() + ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31);
        }

        public String toString() {
            String str = this.errorTitle;
            String str2 = this.errorMessage;
            String str3 = this.callToActionButtonText;
            Object obj = this.ctaButtonClickCallbackMetadata;
            StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("Large(errorTitle=", str, ", errorMessage=", str2, ", callToActionButtonText=");
            sbM.append(str3);
            sbM.append(", ctaButtonClickCallbackMetadata=");
            sbM.append(obj);
            sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
            return sbM.toString();
        }
    }

    /* JADX INFO: compiled from: ErrorAlertContextUtils.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/presentation/util/ErrorAlertContext$Medium;", "Lcom/amazon/rabbit/android/presentation/util/ErrorAlertContext;", "errorMessage", "", "<init>", "(Ljava/lang/String;)V", "getErrorMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Medium extends ErrorAlertContext {
        public static final int $stable = 0;
        private final String errorMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Medium(String errorMessage) {
            super(null);
            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
            this.errorMessage = errorMessage;
        }

        public static /* synthetic */ Medium copy$default(Medium medium, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = medium.errorMessage;
            }
            return medium.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getErrorMessage() {
            return this.errorMessage;
        }

        public final Medium copy(String errorMessage) {
            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
            return new Medium(errorMessage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Medium) && Intrinsics.areEqual(this.errorMessage, ((Medium) other).errorMessage);
        }

        public final String getErrorMessage() {
            return this.errorMessage;
        }

        public int hashCode() {
            return this.errorMessage.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Medium(errorMessage=", this.errorMessage, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private ErrorAlertContext() {
    }

    public /* synthetic */ ErrorAlertContext(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
