package com.amazon.rabbit.android.guidance.spotlight.bric;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShowSpotlightInteractor.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/guidance/spotlight/bric/ShowSpotlightEvent;", "", "<init>", "()V", "ErrorRenderingSpotlight", "SpotlightButtonClicked", "SpotlightGuidanceShown", "Lcom/amazon/rabbit/android/guidance/spotlight/bric/ShowSpotlightEvent$ErrorRenderingSpotlight;", "Lcom/amazon/rabbit/android/guidance/spotlight/bric/ShowSpotlightEvent$SpotlightButtonClicked;", "Lcom/amazon/rabbit/android/guidance/spotlight/bric/ShowSpotlightEvent$SpotlightGuidanceShown;", "RabbitAndroidGuidance_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ShowSpotlightEvent {

    /* JADX INFO: compiled from: ShowSpotlightInteractor.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\t\u001a\u00060\u0003j\u0002`\u0004HÆ\u0003J\u0017\u0010\n\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/guidance/spotlight/bric/ShowSpotlightEvent$ErrorRenderingSpotlight;", "Lcom/amazon/rabbit/android/guidance/spotlight/bric/ShowSpotlightEvent;", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "(Ljava/lang/Exception;)V", "getException", "()Ljava/lang/Exception;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidGuidance_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ErrorRenderingSpotlight extends ShowSpotlightEvent {
        private final Exception exception;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ErrorRenderingSpotlight(Exception exception) {
            super(null);
            Intrinsics.checkNotNullParameter(exception, "exception");
            this.exception = exception;
        }

        public static /* synthetic */ ErrorRenderingSpotlight copy$default(ErrorRenderingSpotlight errorRenderingSpotlight, Exception exc, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                exc = errorRenderingSpotlight.exception;
            }
            return errorRenderingSpotlight.copy(exc);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Exception getException() {
            return this.exception;
        }

        public final ErrorRenderingSpotlight copy(Exception exception) {
            Intrinsics.checkNotNullParameter(exception, "exception");
            return new ErrorRenderingSpotlight(exception);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ErrorRenderingSpotlight) && Intrinsics.areEqual(this.exception, ((ErrorRenderingSpotlight) other).exception);
        }

        public final Exception getException() {
            return this.exception;
        }

        public int hashCode() {
            return this.exception.hashCode();
        }

        public String toString() {
            return "ErrorRenderingSpotlight(exception=" + this.exception + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ShowSpotlightInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/guidance/spotlight/bric/ShowSpotlightEvent$SpotlightButtonClicked;", "Lcom/amazon/rabbit/android/guidance/spotlight/bric/ShowSpotlightEvent;", "<init>", "()V", "RabbitAndroidGuidance_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SpotlightButtonClicked extends ShowSpotlightEvent {
        public static final SpotlightButtonClicked INSTANCE = new SpotlightButtonClicked();

        private SpotlightButtonClicked() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ShowSpotlightInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/guidance/spotlight/bric/ShowSpotlightEvent$SpotlightGuidanceShown;", "Lcom/amazon/rabbit/android/guidance/spotlight/bric/ShowSpotlightEvent;", "<init>", "()V", "RabbitAndroidGuidance_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SpotlightGuidanceShown extends ShowSpotlightEvent {
        public static final SpotlightGuidanceShown INSTANCE = new SpotlightGuidanceShown();

        private SpotlightGuidanceShown() {
            super(null);
        }
    }

    private ShowSpotlightEvent() {
    }

    public /* synthetic */ ShowSpotlightEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
