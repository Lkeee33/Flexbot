package com.amazon.lastmile.mobile.network;

import a.F$$ExternalSyntheticOutline2;
import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import com.amazon.rabbit.android.accessinformation.citibox.CitiboxSdkWrapperImpl;
import com.amazon.rabbit.android.communication.business.CommunicationMetricFailedReason;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazonaws.services.s3.model.BucketLifecycleConfiguration;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: Transport.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0002\u001b\u001cJ\u001e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0003H&J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\tH¦@¢\u0006\u0002\u0010\u0014J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0013\u001a\u00020\tH&J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\tH&J\u0010\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\tH&R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u001e\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u0006¨\u0006\u001dÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/network/Transport;", "", "status", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/amazon/lastmile/mobile/network/Transport$TransportStatus;", "getStatus", "()Lkotlinx/coroutines/flow/StateFlow;", "listeningAddresses", "", "Lcom/amazon/lastmile/mobile/network/MultiAddress;", "getListeningAddresses", "start", "", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "endPoint", "Lcom/amazon/lastmile/mobile/network/Endpoint;", "connect", "Lcom/amazon/lastmile/mobile/network/Transport$ConnectionAttempt;", PlaceEnrichmentDaoImpl.COL_PLACE_ADDRESS, "(Lcom/amazon/lastmile/mobile/network/MultiAddress;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "accept", "Lkotlinx/coroutines/flow/Flow;", "Lcom/amazon/lastmile/mobile/network/Connection;", "canConnect", "", "canListen", "ConnectionAttempt", "TransportStatus", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface Transport {

    /* JADX INFO: compiled from: Transport.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/network/Transport$ConnectionAttempt;", "", CommunicationMetricFailedReason.SUCCESS, "ConnectionFailure", "Lcom/amazon/lastmile/mobile/network/Transport$ConnectionAttempt$ConnectionFailure;", "Lcom/amazon/lastmile/mobile/network/Transport$ConnectionAttempt$Success;", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ConnectionAttempt {

        /* JADX INFO: compiled from: Transport.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/network/Transport$ConnectionAttempt$ConnectionFailure;", "Lcom/amazon/lastmile/mobile/network/Transport$ConnectionAttempt;", CitiboxSdkWrapperImpl.TIMEOUT_REASON, "MaxRetriesReached", "ConnectionException", "Lcom/amazon/lastmile/mobile/network/Transport$ConnectionAttempt$ConnectionFailure$ConnectionException;", "Lcom/amazon/lastmile/mobile/network/Transport$ConnectionAttempt$ConnectionFailure$MaxRetriesReached;", "Lcom/amazon/lastmile/mobile/network/Transport$ConnectionAttempt$ConnectionFailure$Timeout;", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public interface ConnectionFailure extends ConnectionAttempt {

            /* JADX INFO: compiled from: Transport.kt */
            @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/lastmile/mobile/network/Transport$ConnectionAttempt$ConnectionFailure$ConnectionException;", "Lcom/amazon/lastmile/mobile/network/Transport$ConnectionAttempt$ConnectionFailure;", "exception", "", "<init>", "(Ljava/lang/Throwable;)V", "getException", "()Ljava/lang/Throwable;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class ConnectionException implements ConnectionFailure {
                private final Throwable exception;

                public ConnectionException(Throwable exception) {
                    Intrinsics.checkNotNullParameter(exception, "exception");
                    this.exception = exception;
                }

                public static /* synthetic */ ConnectionException copy$default(ConnectionException connectionException, Throwable th, int i2, Object obj) {
                    if ((i2 & 1) != 0) {
                        th = connectionException.exception;
                    }
                    return connectionException.copy(th);
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final Throwable getException() {
                    return this.exception;
                }

                public final ConnectionException copy(Throwable exception) {
                    Intrinsics.checkNotNullParameter(exception, "exception");
                    return new ConnectionException(exception);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof ConnectionException) && Intrinsics.areEqual(this.exception, ((ConnectionException) other).exception);
                }

                public final Throwable getException() {
                    return this.exception;
                }

                public int hashCode() {
                    return this.exception.hashCode();
                }

                public String toString() {
                    return F$$ExternalSyntheticOutline2.m("ConnectionException(exception=", this.exception, CrashDetailKeys.CLOSED_PARENTHESIS);
                }
            }

            /* JADX INFO: compiled from: Transport.kt */
            @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/lastmile/mobile/network/Transport$ConnectionAttempt$ConnectionFailure$MaxRetriesReached;", "Lcom/amazon/lastmile/mobile/network/Transport$ConnectionAttempt$ConnectionFailure;", "retries", "", "<init>", "(I)V", "getRetries", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class MaxRetriesReached implements ConnectionFailure {
                private final int retries;

                public MaxRetriesReached(int i2) {
                    this.retries = i2;
                }

                public static /* synthetic */ MaxRetriesReached copy$default(MaxRetriesReached maxRetriesReached, int i2, int i3, Object obj) {
                    if ((i3 & 1) != 0) {
                        i2 = maxRetriesReached.retries;
                    }
                    return maxRetriesReached.copy(i2);
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final int getRetries() {
                    return this.retries;
                }

                public final MaxRetriesReached copy(int retries) {
                    return new MaxRetriesReached(retries);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof MaxRetriesReached) && this.retries == ((MaxRetriesReached) other).retries;
                }

                public final int getRetries() {
                    return this.retries;
                }

                public int hashCode() {
                    return Integer.hashCode(this.retries);
                }

                public String toString() {
                    return Transition$$ExternalSyntheticLambda2.m(this.retries, "MaxRetriesReached(retries=", CrashDetailKeys.CLOSED_PARENTHESIS);
                }
            }

            /* JADX INFO: compiled from: Transport.kt */
            @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/lastmile/mobile/network/Transport$ConnectionAttempt$ConnectionFailure$Timeout;", "Lcom/amazon/lastmile/mobile/network/Transport$ConnectionAttempt$ConnectionFailure;", "message", "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class Timeout implements ConnectionFailure {
                private final String message;

                /* JADX WARN: Multi-variable type inference failed */
                public Timeout() {
                    this(null, 1, 0 == true ? 1 : 0);
                }

                public Timeout(String str) {
                    this.message = str;
                }

                public /* synthetic */ Timeout(String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i2 & 1) != 0 ? null : str);
                }

                public static /* synthetic */ Timeout copy$default(Timeout timeout, String str, int i2, Object obj) {
                    if ((i2 & 1) != 0) {
                        str = timeout.message;
                    }
                    return timeout.copy(str);
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getMessage() {
                    return this.message;
                }

                public final Timeout copy(String message) {
                    return new Timeout(message);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof Timeout) && Intrinsics.areEqual(this.message, ((Timeout) other).message);
                }

                public final String getMessage() {
                    return this.message;
                }

                public int hashCode() {
                    String str = this.message;
                    if (str == null) {
                        return 0;
                    }
                    return str.hashCode();
                }

                public String toString() {
                    return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Timeout(message=", this.message, CrashDetailKeys.CLOSED_PARENTHESIS);
                }
            }
        }

        /* JADX INFO: compiled from: Transport.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/lastmile/mobile/network/Transport$ConnectionAttempt$Success;", "Lcom/amazon/lastmile/mobile/network/Transport$ConnectionAttempt;", "connection", "Lcom/amazon/lastmile/mobile/network/Connection;", "<init>", "(Lcom/amazon/lastmile/mobile/network/Connection;)V", "getConnection", "()Lcom/amazon/lastmile/mobile/network/Connection;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Success implements ConnectionAttempt {
            private final Connection connection;

            public Success(Connection connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                this.connection = connection;
            }

            public static /* synthetic */ Success copy$default(Success success, Connection connection, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    connection = success.connection;
                }
                return success.copy(connection);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Connection getConnection() {
                return this.connection;
            }

            public final Success copy(Connection connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                return new Success(connection);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Success) && Intrinsics.areEqual(this.connection, ((Success) other).connection);
            }

            public final Connection getConnection() {
                return this.connection;
            }

            public int hashCode() {
                return this.connection.hashCode();
            }

            public String toString() {
                return "Success(connection=" + this.connection + CrashDetailKeys.CLOSED_PARENTHESIS;
            }
        }
    }

    /* JADX INFO: compiled from: Transport.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/network/Transport$TransportStatus;", "", "Enabled", BucketLifecycleConfiguration.DISABLED, "Lcom/amazon/lastmile/mobile/network/Transport$TransportStatus$Disabled;", "Lcom/amazon/lastmile/mobile/network/Transport$TransportStatus$Enabled;", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface TransportStatus {

        /* JADX INFO: compiled from: Transport.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/amazon/lastmile/mobile/network/Transport$TransportStatus$Disabled;", "Lcom/amazon/lastmile/mobile/network/Transport$TransportStatus;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Disabled implements TransportStatus {
            public static final Disabled INSTANCE = new Disabled();

            private Disabled() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof Disabled);
            }

            public int hashCode() {
                return -1619958758;
            }

            public String toString() {
                return BucketLifecycleConfiguration.DISABLED;
            }
        }

        /* JADX INFO: compiled from: Transport.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/amazon/lastmile/mobile/network/Transport$TransportStatus$Enabled;", "Lcom/amazon/lastmile/mobile/network/Transport$TransportStatus;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Enabled implements TransportStatus {
            public static final Enabled INSTANCE = new Enabled();

            private Enabled() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof Enabled);
            }

            public int hashCode() {
                return 269071843;
            }

            public String toString() {
                return "Enabled";
            }
        }
    }

    Flow<Connection> accept(MultiAddress address) throws CancellationException, IllegalArgumentException;

    boolean canConnect(MultiAddress address);

    boolean canListen(MultiAddress address);

    Object connect(MultiAddress multiAddress, Continuation<? super ConnectionAttempt> continuation) throws CancellationException, IllegalArgumentException;

    StateFlow<Set<MultiAddress>> getListeningAddresses();

    StateFlow<TransportStatus> getStatus();

    void start(CoroutineScope coroutineScope, StateFlow<Endpoint> endPoint);
}
