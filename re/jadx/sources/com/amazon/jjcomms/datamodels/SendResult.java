package com.amazon.jjcomms.datamodels;

import com.amazon.jackjack.datamodels.events;
import com.amazon.rabbit.android.accessinformation.citibox.CitiboxSdkWrapperImpl;
import com.amazon.rabbit.android.communication.business.CommunicationMetricFailedReason;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Results.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0007\b¨\u0006\t"}, d2 = {"Lcom/amazon/jjcomms/datamodels/SendResult;", "", "<init>", "()V", CommunicationMetricFailedReason.SUCCESS, "Failed", "TransportError", "Lcom/amazon/jjcomms/datamodels/SendResult$Failed;", "Lcom/amazon/jjcomms/datamodels/SendResult$Success;", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class SendResult {

    /* JADX INFO: compiled from: Results.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/jjcomms/datamodels/SendResult$Failed;", "Lcom/amazon/jjcomms/datamodels/SendResult;", "error", "Lcom/amazon/jjcomms/datamodels/SendResult$TransportError;", "<init>", "(Lcom/amazon/jjcomms/datamodels/SendResult$TransportError;)V", "getError", "()Lcom/amazon/jjcomms/datamodels/SendResult$TransportError;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Failed extends SendResult {
        private final TransportError error;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Failed(TransportError error) {
            super(null);
            Intrinsics.checkNotNullParameter(error, "error");
            this.error = error;
        }

        public static /* synthetic */ Failed copy$default(Failed failed, TransportError transportError, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                transportError = failed.error;
            }
            return failed.copy(transportError);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TransportError getError() {
            return this.error;
        }

        public final Failed copy(TransportError error) {
            Intrinsics.checkNotNullParameter(error, "error");
            return new Failed(error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Failed) && Intrinsics.areEqual(this.error, ((Failed) other).error);
        }

        public final TransportError getError() {
            return this.error;
        }

        public int hashCode() {
            return this.error.hashCode();
        }

        public String toString() {
            return "Failed(error=" + this.error + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: Results.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/jjcomms/datamodels/SendResult$Success;", "Lcom/amazon/jjcomms/datamodels/SendResult;", "response", "Lcom/amazon/jackjack/datamodels/events$Event$Response;", "<init>", "(Lcom/amazon/jackjack/datamodels/events$Event$Response;)V", "getResponse", "()Lcom/amazon/jackjack/datamodels/events$Event$Response;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Success extends SendResult {
        private final events.Event.Response response;

        /* JADX WARN: Multi-variable type inference failed */
        public Success() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public Success(events.Event.Response response) {
            super(null);
            this.response = response;
        }

        public /* synthetic */ Success(events.Event.Response response, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : response);
        }

        public static /* synthetic */ Success copy$default(Success success, events.Event.Response response, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                response = success.response;
            }
            return success.copy(response);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final events.Event.Response getResponse() {
            return this.response;
        }

        public final Success copy(events.Event.Response response) {
            return new Success(response);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Success) && Intrinsics.areEqual(this.response, ((Success) other).response);
        }

        public final events.Event.Response getResponse() {
            return this.response;
        }

        public int hashCode() {
            events.Event.Response response = this.response;
            if (response == null) {
                return 0;
            }
            return response.hashCode();
        }

        public String toString() {
            return "Success(response=" + this.response + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: Results.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0006\u0002\u0003\u0004\u0005\u0006\u0007\u0082\u0001\u0006\b\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/jjcomms/datamodels/SendResult$TransportError;", "", "NoConnection", CitiboxSdkWrapperImpl.TIMEOUT_REASON, "QueueFull", "UnsupportDevicePair", "Unknown", "UnsupportedRequestType", "Lcom/amazon/jjcomms/datamodels/SendResult$TransportError$NoConnection;", "Lcom/amazon/jjcomms/datamodels/SendResult$TransportError$QueueFull;", "Lcom/amazon/jjcomms/datamodels/SendResult$TransportError$Timeout;", "Lcom/amazon/jjcomms/datamodels/SendResult$TransportError$Unknown;", "Lcom/amazon/jjcomms/datamodels/SendResult$TransportError$UnsupportDevicePair;", "Lcom/amazon/jjcomms/datamodels/SendResult$TransportError$UnsupportedRequestType;", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface TransportError {

        /* JADX INFO: compiled from: Results.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/amazon/jjcomms/datamodels/SendResult$TransportError$NoConnection;", "Lcom/amazon/jjcomms/datamodels/SendResult$TransportError;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class NoConnection implements TransportError {
            public static final NoConnection INSTANCE = new NoConnection();

            private NoConnection() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof NoConnection);
            }

            public int hashCode() {
                return -1290039397;
            }

            public String toString() {
                return "NoConnection";
            }
        }

        /* JADX INFO: compiled from: Results.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/amazon/jjcomms/datamodels/SendResult$TransportError$QueueFull;", "Lcom/amazon/jjcomms/datamodels/SendResult$TransportError;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class QueueFull implements TransportError {
            public static final QueueFull INSTANCE = new QueueFull();

            private QueueFull() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof QueueFull);
            }

            public int hashCode() {
                return -493293404;
            }

            public String toString() {
                return "QueueFull";
            }
        }

        /* JADX INFO: compiled from: Results.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/amazon/jjcomms/datamodels/SendResult$TransportError$Timeout;", "Lcom/amazon/jjcomms/datamodels/SendResult$TransportError;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Timeout implements TransportError {
            public static final Timeout INSTANCE = new Timeout();

            private Timeout() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof Timeout);
            }

            public int hashCode() {
                return -1348368443;
            }

            public String toString() {
                return CitiboxSdkWrapperImpl.TIMEOUT_REASON;
            }
        }

        /* JADX INFO: compiled from: Results.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/amazon/jjcomms/datamodels/SendResult$TransportError$Unknown;", "Lcom/amazon/jjcomms/datamodels/SendResult$TransportError;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Unknown implements TransportError {
            public static final Unknown INSTANCE = new Unknown();

            private Unknown() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof Unknown);
            }

            public int hashCode() {
                return -319297874;
            }

            public String toString() {
                return "Unknown";
            }
        }

        /* JADX INFO: compiled from: Results.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/amazon/jjcomms/datamodels/SendResult$TransportError$UnsupportDevicePair;", "Lcom/amazon/jjcomms/datamodels/SendResult$TransportError;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class UnsupportDevicePair implements TransportError {
            public static final UnsupportDevicePair INSTANCE = new UnsupportDevicePair();

            private UnsupportDevicePair() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof UnsupportDevicePair);
            }

            public int hashCode() {
                return 1561565802;
            }

            public String toString() {
                return "UnsupportDevicePair";
            }
        }

        /* JADX INFO: compiled from: Results.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/amazon/jjcomms/datamodels/SendResult$TransportError$UnsupportedRequestType;", "Lcom/amazon/jjcomms/datamodels/SendResult$TransportError;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class UnsupportedRequestType implements TransportError {
            public static final UnsupportedRequestType INSTANCE = new UnsupportedRequestType();

            private UnsupportedRequestType() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof UnsupportedRequestType);
            }

            public int hashCode() {
                return 1914423824;
            }

            public String toString() {
                return "UnsupportedRequestType";
            }
        }
    }

    private SendResult() {
    }

    public /* synthetic */ SendResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
