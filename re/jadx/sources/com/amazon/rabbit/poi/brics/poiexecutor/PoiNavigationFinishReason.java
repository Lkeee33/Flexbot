package com.amazon.rabbit.poi.brics.poiexecutor;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PoiExecutorContract.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/poi/brics/poiexecutor/PoiNavigationFinishReason;", "", "<init>", "()V", "Successful", "RoutingCancelled", "RoutingFailed", "NavigationCancelled", "Lcom/amazon/rabbit/poi/brics/poiexecutor/PoiNavigationFinishReason$NavigationCancelled;", "Lcom/amazon/rabbit/poi/brics/poiexecutor/PoiNavigationFinishReason$RoutingCancelled;", "Lcom/amazon/rabbit/poi/brics/poiexecutor/PoiNavigationFinishReason$RoutingFailed;", "Lcom/amazon/rabbit/poi/brics/poiexecutor/PoiNavigationFinishReason$Successful;", "RabbitPOI-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class PoiNavigationFinishReason {

    /* JADX INFO: compiled from: PoiExecutorContract.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/poi/brics/poiexecutor/PoiNavigationFinishReason$NavigationCancelled;", "Lcom/amazon/rabbit/poi/brics/poiexecutor/PoiNavigationFinishReason;", "<init>", "()V", "RabbitPOI-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class NavigationCancelled extends PoiNavigationFinishReason {
        public static final NavigationCancelled INSTANCE = new NavigationCancelled();

        private NavigationCancelled() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: PoiExecutorContract.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/poi/brics/poiexecutor/PoiNavigationFinishReason$RoutingCancelled;", "Lcom/amazon/rabbit/poi/brics/poiexecutor/PoiNavigationFinishReason;", "<init>", "()V", "RabbitPOI-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class RoutingCancelled extends PoiNavigationFinishReason {
        public static final RoutingCancelled INSTANCE = new RoutingCancelled();

        private RoutingCancelled() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: PoiExecutorContract.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\t\u001a\u00060\u0003j\u0002`\u0004HÆ\u0003J\u0017\u0010\n\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/poi/brics/poiexecutor/PoiNavigationFinishReason$RoutingFailed;", "Lcom/amazon/rabbit/poi/brics/poiexecutor/PoiNavigationFinishReason;", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "(Ljava/lang/Exception;)V", "getException", "()Ljava/lang/Exception;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitPOI-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class RoutingFailed extends PoiNavigationFinishReason {
        private final Exception exception;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RoutingFailed(Exception exception) {
            super(null);
            Intrinsics.checkNotNullParameter(exception, "exception");
            this.exception = exception;
        }

        public static /* synthetic */ RoutingFailed copy$default(RoutingFailed routingFailed, Exception exc, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                exc = routingFailed.exception;
            }
            return routingFailed.copy(exc);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Exception getException() {
            return this.exception;
        }

        public final RoutingFailed copy(Exception exception) {
            Intrinsics.checkNotNullParameter(exception, "exception");
            return new RoutingFailed(exception);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RoutingFailed) && Intrinsics.areEqual(this.exception, ((RoutingFailed) other).exception);
        }

        public final Exception getException() {
            return this.exception;
        }

        public int hashCode() {
            return this.exception.hashCode();
        }

        public String toString() {
            return "RoutingFailed(exception=" + this.exception + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: PoiExecutorContract.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/poi/brics/poiexecutor/PoiNavigationFinishReason$Successful;", "Lcom/amazon/rabbit/poi/brics/poiexecutor/PoiNavigationFinishReason;", "<init>", "()V", "RabbitPOI-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Successful extends PoiNavigationFinishReason {
        public static final Successful INSTANCE = new Successful();

        private Successful() {
            super(null);
        }
    }

    private PoiNavigationFinishReason() {
    }

    public /* synthetic */ PoiNavigationFinishReason(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
