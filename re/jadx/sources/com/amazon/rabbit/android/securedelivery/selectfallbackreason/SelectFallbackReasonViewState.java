package com.amazon.rabbit.android.securedelivery.selectfallbackreason;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectFallbackReasonInteractor.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/selectfallbackreason/SelectFallbackReasonViewState;", "", "<init>", "()V", "Setup", "PrimaryButtonEnable", "Lcom/amazon/rabbit/android/securedelivery/selectfallbackreason/SelectFallbackReasonViewState$PrimaryButtonEnable;", "Lcom/amazon/rabbit/android/securedelivery/selectfallbackreason/SelectFallbackReasonViewState$Setup;", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class SelectFallbackReasonViewState {

    /* JADX INFO: compiled from: SelectFallbackReasonInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/selectfallbackreason/SelectFallbackReasonViewState$PrimaryButtonEnable;", "Lcom/amazon/rabbit/android/securedelivery/selectfallbackreason/SelectFallbackReasonViewState;", "<init>", "()V", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class PrimaryButtonEnable extends SelectFallbackReasonViewState {
        public static final PrimaryButtonEnable INSTANCE = new PrimaryButtonEnable();

        private PrimaryButtonEnable() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: SelectFallbackReasonInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/selectfallbackreason/SelectFallbackReasonViewState$Setup;", "Lcom/amazon/rabbit/android/securedelivery/selectfallbackreason/SelectFallbackReasonViewState;", "title", "", "message", "primaryButtonTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getMessage", "getPrimaryButtonTitle", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Setup extends SelectFallbackReasonViewState {
        private final String message;
        private final String primaryButtonTitle;
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Setup(String title, String message, String primaryButtonTitle) {
            super(null);
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(primaryButtonTitle, "primaryButtonTitle");
            this.title = title;
            this.message = message;
            this.primaryButtonTitle = primaryButtonTitle;
        }

        public static /* synthetic */ Setup copy$default(Setup setup, String str, String str2, String str3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = setup.title;
            }
            if ((i2 & 2) != 0) {
                str2 = setup.message;
            }
            if ((i2 & 4) != 0) {
                str3 = setup.primaryButtonTitle;
            }
            return setup.copy(str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getPrimaryButtonTitle() {
            return this.primaryButtonTitle;
        }

        public final Setup copy(String title, String message, String primaryButtonTitle) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(primaryButtonTitle, "primaryButtonTitle");
            return new Setup(title, message, primaryButtonTitle);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Setup)) {
                return false;
            }
            Setup setup = (Setup) other;
            return Intrinsics.areEqual(this.title, setup.title) && Intrinsics.areEqual(this.message, setup.message) && Intrinsics.areEqual(this.primaryButtonTitle, setup.primaryButtonTitle);
        }

        public final String getMessage() {
            return this.message;
        }

        public final String getPrimaryButtonTitle() {
            return this.primaryButtonTitle;
        }

        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            return this.primaryButtonTitle.hashCode() + c$$ExternalSyntheticOutline0.m(this.title.hashCode() * 31, 31, this.message);
        }

        public String toString() {
            String str = this.title;
            String str2 = this.message;
            return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("Setup(title=", str, ", message=", str2, ", primaryButtonTitle="), this.primaryButtonTitle, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private SelectFallbackReasonViewState() {
    }

    public /* synthetic */ SelectFallbackReasonViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
