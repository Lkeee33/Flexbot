package com.amazon.rabbit.android.thirdpartylockers.presentation.guidednonamazonlocker;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GuidedNonAmazonLockerShimEvent.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/thirdpartylockers/presentation/guidednonamazonlocker/LoadFailureReason;", "", "<init>", "()V", "EmptyFulfillmentBundle", "Unexpected", "Lcom/amazon/rabbit/android/thirdpartylockers/presentation/guidednonamazonlocker/LoadFailureReason$EmptyFulfillmentBundle;", "Lcom/amazon/rabbit/android/thirdpartylockers/presentation/guidednonamazonlocker/LoadFailureReason$Unexpected;", "RabbitAndroid3PLockers_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class LoadFailureReason {

    /* JADX INFO: compiled from: GuidedNonAmazonLockerShimEvent.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/thirdpartylockers/presentation/guidednonamazonlocker/LoadFailureReason$EmptyFulfillmentBundle;", "Lcom/amazon/rabbit/android/thirdpartylockers/presentation/guidednonamazonlocker/LoadFailureReason;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroid3PLockers_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class EmptyFulfillmentBundle extends LoadFailureReason {
        public static final EmptyFulfillmentBundle INSTANCE = new EmptyFulfillmentBundle();

        private EmptyFulfillmentBundle() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof EmptyFulfillmentBundle);
        }

        public int hashCode() {
            return 103502706;
        }

        public String toString() {
            return "EmptyFulfillmentBundle";
        }
    }

    /* JADX INFO: compiled from: GuidedNonAmazonLockerShimEvent.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/thirdpartylockers/presentation/guidednonamazonlocker/LoadFailureReason$Unexpected;", "Lcom/amazon/rabbit/android/thirdpartylockers/presentation/guidednonamazonlocker/LoadFailureReason;", "message", "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroid3PLockers_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Unexpected extends LoadFailureReason {
        private final String message;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Unexpected(String message) {
            super(null);
            Intrinsics.checkNotNullParameter(message, "message");
            this.message = message;
        }

        public static /* synthetic */ Unexpected copy$default(Unexpected unexpected, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = unexpected.message;
            }
            return unexpected.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public final Unexpected copy(String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return new Unexpected(message);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Unexpected) && Intrinsics.areEqual(this.message, ((Unexpected) other).message);
        }

        public final String getMessage() {
            return this.message;
        }

        public int hashCode() {
            return this.message.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Unexpected(message=", this.message, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private LoadFailureReason() {
    }

    public /* synthetic */ LoadFailureReason(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
