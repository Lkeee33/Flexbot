package com.amazon.rabbit.android.waitforactivityupdate;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WaitForActivityUpdateInteractor.kt */
/* JADX INFO: loaded from: classes14.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/waitforactivityupdate/WaitForActivityUpdateEvent;", "", "<init>", "()V", "Initialize", "RefreshItinerary", "PostErrorNotification", "Lcom/amazon/rabbit/android/waitforactivityupdate/WaitForActivityUpdateEvent$Initialize;", "Lcom/amazon/rabbit/android/waitforactivityupdate/WaitForActivityUpdateEvent$PostErrorNotification;", "Lcom/amazon/rabbit/android/waitforactivityupdate/WaitForActivityUpdateEvent$RefreshItinerary;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class WaitForActivityUpdateEvent {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: WaitForActivityUpdateInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/waitforactivityupdate/WaitForActivityUpdateEvent$Initialize;", "Lcom/amazon/rabbit/android/waitforactivityupdate/WaitForActivityUpdateEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Initialize extends WaitForActivityUpdateEvent {
        public static final int $stable = 0;
        public static final Initialize INSTANCE = new Initialize();

        private Initialize() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: WaitForActivityUpdateInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\nJ$\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0014\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/waitforactivityupdate/WaitForActivityUpdateEvent$PostErrorNotification;", "Lcom/amazon/rabbit/android/waitforactivityupdate/WaitForActivityUpdateEvent;", "isNetworkError", "", "errorCode", "", "<init>", "(ZLjava/lang/Integer;)V", "()Z", "getErrorCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "copy", "(ZLjava/lang/Integer;)Lcom/amazon/rabbit/android/waitforactivityupdate/WaitForActivityUpdateEvent$PostErrorNotification;", "equals", "other", "", "hashCode", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class PostErrorNotification extends WaitForActivityUpdateEvent {
        public static final int $stable = 0;
        private final Integer errorCode;
        private final boolean isNetworkError;

        public PostErrorNotification(boolean z2, Integer num) {
            super(null);
            this.isNetworkError = z2;
            this.errorCode = num;
        }

        public static /* synthetic */ PostErrorNotification copy$default(PostErrorNotification postErrorNotification, boolean z2, Integer num, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = postErrorNotification.isNetworkError;
            }
            if ((i2 & 2) != 0) {
                num = postErrorNotification.errorCode;
            }
            return postErrorNotification.copy(z2, num);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getIsNetworkError() {
            return this.isNetworkError;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Integer getErrorCode() {
            return this.errorCode;
        }

        public final PostErrorNotification copy(boolean isNetworkError, Integer errorCode) {
            return new PostErrorNotification(isNetworkError, errorCode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PostErrorNotification)) {
                return false;
            }
            PostErrorNotification postErrorNotification = (PostErrorNotification) other;
            return this.isNetworkError == postErrorNotification.isNetworkError && Intrinsics.areEqual(this.errorCode, postErrorNotification.errorCode);
        }

        public final Integer getErrorCode() {
            return this.errorCode;
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.isNetworkError) * 31;
            Integer num = this.errorCode;
            return iHashCode + (num == null ? 0 : num.hashCode());
        }

        public final boolean isNetworkError() {
            return this.isNetworkError;
        }

        public String toString() {
            return "PostErrorNotification(isNetworkError=" + this.isNetworkError + ", errorCode=" + this.errorCode + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: WaitForActivityUpdateInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/waitforactivityupdate/WaitForActivityUpdateEvent$RefreshItinerary;", "Lcom/amazon/rabbit/android/waitforactivityupdate/WaitForActivityUpdateEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class RefreshItinerary extends WaitForActivityUpdateEvent {
        public static final int $stable = 0;
        public static final RefreshItinerary INSTANCE = new RefreshItinerary();

        private RefreshItinerary() {
            super(null);
        }
    }

    private WaitForActivityUpdateEvent() {
    }

    public /* synthetic */ WaitForActivityUpdateEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
