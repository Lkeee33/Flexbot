package com.amazon.nebulasdk.core.result;

import a.c$$ExternalSyntheticOutline0;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface;
import com.amazon.coral.profiler.ProfilerCategory;
import com.amazon.rabbit.android.communication.business.CommunicationMetricFailedReason;
import com.amazon.rabbit.android.data.gateway.GatewayException;
import com.amazon.rabbit.android.data.gateway.NetworkFailureException;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.android.datatransport.runtime.TransportImpl$$ExternalSyntheticLambda0;
import com.google.crypto.tink.mac.AesCmacKeyManager$$ExternalSyntheticLambda0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NebulaResult.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002:\u0002\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0001\u0002\u0007\b¨\u0006\t"}, d2 = {"Lcom/amazon/nebulasdk/core/result/NebulaResult;", ExifInterface.GPS_DIRECTION_TRUE, "", "<init>", "()V", CommunicationMetricFailedReason.SUCCESS, "Failure", "Lcom/amazon/nebulasdk/core/result/NebulaResult$Failure;", "Lcom/amazon/nebulasdk/core/result/NebulaResult$Success;", "NebulaSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class NebulaResult<T> {

    /* JADX INFO: compiled from: NebulaResult.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\t\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u0006X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0003\f\r\u000e¨\u0006\u000f"}, d2 = {"Lcom/amazon/nebulasdk/core/result/NebulaResult$Failure;", "Lcom/amazon/nebulasdk/core/result/NebulaResult;", "", "<init>", "()V", "exception", "", "getException", "()Ljava/lang/Throwable;", "Network", "Gateway", ProfilerCategory.OTHER, "Lcom/amazon/nebulasdk/core/result/NebulaResult$Failure$Gateway;", "Lcom/amazon/nebulasdk/core/result/NebulaResult$Failure$Network;", "Lcom/amazon/nebulasdk/core/result/NebulaResult$Failure$Other;", "NebulaSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static abstract class Failure extends NebulaResult {

        /* JADX INFO: compiled from: NebulaResult.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\nHÆ\u0003JF\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0014\u0010\u001d\u001a\u00020\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0083\u0004J\n\u0010 \u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010!\u001a\u00020\u0005HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0015¨\u0006\""}, d2 = {"Lcom/amazon/nebulasdk/core/result/NebulaResult$Failure$Gateway;", "Lcom/amazon/nebulasdk/core/result/NebulaResult$Failure;", "exception", "Lcom/amazon/rabbit/android/data/gateway/GatewayException;", "apiUrl", "", "errorCode", "", "serverMessage", "isRetriable", "", "<init>", "(Lcom/amazon/rabbit/android/data/gateway/GatewayException;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Z)V", "getException", "()Lcom/amazon/rabbit/android/data/gateway/GatewayException;", "getApiUrl", "()Ljava/lang/String;", "getErrorCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getServerMessage", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "(Lcom/amazon/rabbit/android/data/gateway/GatewayException;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Z)Lcom/amazon/nebulasdk/core/result/NebulaResult$Failure$Gateway;", "equals", "other", "", "hashCode", "toString", "NebulaSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class Gateway extends Failure {
            private final String apiUrl;
            private final Integer errorCode;
            private final GatewayException exception;
            private final boolean isRetriable;
            private final String serverMessage;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Gateway(GatewayException exception, String str, Integer num, String str2, boolean z2) {
                super(null);
                Intrinsics.checkNotNullParameter(exception, "exception");
                this.exception = exception;
                this.apiUrl = str;
                this.errorCode = num;
                this.serverMessage = str2;
                this.isRetriable = z2;
            }

            public static /* synthetic */ Gateway copy$default(Gateway gateway, GatewayException gatewayException, String str, Integer num, String str2, boolean z2, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    gatewayException = gateway.exception;
                }
                if ((i2 & 2) != 0) {
                    str = gateway.apiUrl;
                }
                if ((i2 & 4) != 0) {
                    num = gateway.errorCode;
                }
                if ((i2 & 8) != 0) {
                    str2 = gateway.serverMessage;
                }
                if ((i2 & 16) != 0) {
                    z2 = gateway.isRetriable;
                }
                boolean z3 = z2;
                Integer num2 = num;
                return gateway.copy(gatewayException, str, num2, str2, z3);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final GatewayException getException() {
                return this.exception;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getApiUrl() {
                return this.apiUrl;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final Integer getErrorCode() {
                return this.errorCode;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getServerMessage() {
                return this.serverMessage;
            }

            /* JADX INFO: renamed from: component5, reason: from getter */
            public final boolean getIsRetriable() {
                return this.isRetriable;
            }

            public final Gateway copy(GatewayException exception, String apiUrl, Integer errorCode, String serverMessage, boolean isRetriable) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                return new Gateway(exception, apiUrl, errorCode, serverMessage, isRetriable);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Gateway)) {
                    return false;
                }
                Gateway gateway = (Gateway) other;
                return Intrinsics.areEqual(this.exception, gateway.exception) && Intrinsics.areEqual(this.apiUrl, gateway.apiUrl) && Intrinsics.areEqual(this.errorCode, gateway.errorCode) && Intrinsics.areEqual(this.serverMessage, gateway.serverMessage) && this.isRetriable == gateway.isRetriable;
            }

            public final String getApiUrl() {
                return this.apiUrl;
            }

            public final Integer getErrorCode() {
                return this.errorCode;
            }

            @Override // com.amazon.nebulasdk.core.result.NebulaResult.Failure
            public GatewayException getException() {
                return this.exception;
            }

            public final String getServerMessage() {
                return this.serverMessage;
            }

            public int hashCode() {
                int iHashCode = this.exception.hashCode() * 31;
                String str = this.apiUrl;
                int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                Integer num = this.errorCode;
                int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
                String str2 = this.serverMessage;
                return Boolean.hashCode(this.isRetriable) + ((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31);
            }

            public final boolean isRetriable() {
                return this.isRetriable;
            }

            public String toString() {
                GatewayException gatewayException = this.exception;
                String str = this.apiUrl;
                Integer num = this.errorCode;
                String str2 = this.serverMessage;
                boolean z2 = this.isRetriable;
                StringBuilder sb = new StringBuilder("Gateway(exception=");
                sb.append(gatewayException);
                sb.append(", apiUrl=");
                sb.append(str);
                sb.append(", errorCode=");
                TransportImpl$$ExternalSyntheticLambda0.m(num, ", serverMessage=", str2, ", isRetriable=", sb);
                return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, z2, CrashDetailKeys.CLOSED_PARENTHESIS);
            }
        }

        /* JADX INFO: compiled from: NebulaResult.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0005HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/nebulasdk/core/result/NebulaResult$Failure$Network;", "Lcom/amazon/nebulasdk/core/result/NebulaResult$Failure;", "exception", "Lcom/amazon/rabbit/android/data/gateway/NetworkFailureException;", "apiUrl", "", "<init>", "(Lcom/amazon/rabbit/android/data/gateway/NetworkFailureException;Ljava/lang/String;)V", "getException", "()Lcom/amazon/rabbit/android/data/gateway/NetworkFailureException;", "getApiUrl", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "NebulaSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class Network extends Failure {
            private final String apiUrl;
            private final NetworkFailureException exception;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Network(NetworkFailureException exception, String str) {
                super(null);
                Intrinsics.checkNotNullParameter(exception, "exception");
                this.exception = exception;
                this.apiUrl = str;
            }

            public static /* synthetic */ Network copy$default(Network network, NetworkFailureException networkFailureException, String str, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    networkFailureException = network.exception;
                }
                if ((i2 & 2) != 0) {
                    str = network.apiUrl;
                }
                return network.copy(networkFailureException, str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final NetworkFailureException getException() {
                return this.exception;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getApiUrl() {
                return this.apiUrl;
            }

            public final Network copy(NetworkFailureException exception, String apiUrl) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                return new Network(exception, apiUrl);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Network)) {
                    return false;
                }
                Network network = (Network) other;
                return Intrinsics.areEqual(this.exception, network.exception) && Intrinsics.areEqual(this.apiUrl, network.apiUrl);
            }

            public final String getApiUrl() {
                return this.apiUrl;
            }

            @Override // com.amazon.nebulasdk.core.result.NebulaResult.Failure
            public NetworkFailureException getException() {
                return this.exception;
            }

            public int hashCode() {
                int iHashCode = this.exception.hashCode() * 31;
                String str = this.apiUrl;
                return iHashCode + (str == null ? 0 : str.hashCode());
            }

            public String toString() {
                return "Network(exception=" + this.exception + ", apiUrl=" + this.apiUrl + CrashDetailKeys.CLOSED_PARENTHESIS;
            }
        }

        /* JADX INFO: compiled from: NebulaResult.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J)\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0005HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/amazon/nebulasdk/core/result/NebulaResult$Failure$Other;", "Lcom/amazon/nebulasdk/core/result/NebulaResult$Failure;", "exception", "", "message", "", "isRetriable", "", "<init>", "(Ljava/lang/Throwable;Ljava/lang/String;Z)V", "getException", "()Ljava/lang/Throwable;", "getMessage", "()Ljava/lang/String;", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "NebulaSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class Other extends Failure {
            private final Throwable exception;
            private final boolean isRetriable;
            private final String message;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Other(Throwable th, String message, boolean z2) {
                super(null);
                Intrinsics.checkNotNullParameter(message, "message");
                this.exception = th;
                this.message = message;
                this.isRetriable = z2;
            }

            public /* synthetic */ Other(Throwable th, String str, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(th, str, (i2 & 4) != 0 ? false : z2);
            }

            public static /* synthetic */ Other copy$default(Other other, Throwable th, String str, boolean z2, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    th = other.exception;
                }
                if ((i2 & 2) != 0) {
                    str = other.message;
                }
                if ((i2 & 4) != 0) {
                    z2 = other.isRetriable;
                }
                return other.copy(th, str, z2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Throwable getException() {
                return this.exception;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getMessage() {
                return this.message;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final boolean getIsRetriable() {
                return this.isRetriable;
            }

            public final Other copy(Throwable exception, String message, boolean isRetriable) {
                Intrinsics.checkNotNullParameter(message, "message");
                return new Other(exception, message, isRetriable);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Other)) {
                    return false;
                }
                Other other2 = (Other) other;
                return Intrinsics.areEqual(this.exception, other2.exception) && Intrinsics.areEqual(this.message, other2.message) && this.isRetriable == other2.isRetriable;
            }

            @Override // com.amazon.nebulasdk.core.result.NebulaResult.Failure
            public Throwable getException() {
                return this.exception;
            }

            public final String getMessage() {
                return this.message;
            }

            public int hashCode() {
                Throwable th = this.exception;
                return Boolean.hashCode(this.isRetriable) + c$$ExternalSyntheticOutline0.m((th == null ? 0 : th.hashCode()) * 31, 31, this.message);
            }

            public final boolean isRetriable() {
                return this.isRetriable;
            }

            public String toString() {
                Throwable th = this.exception;
                String str = this.message;
                boolean z2 = this.isRetriable;
                StringBuilder sb = new StringBuilder("Other(exception=");
                sb.append(th);
                sb.append(", message=");
                sb.append(str);
                sb.append(", isRetriable=");
                return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, z2, CrashDetailKeys.CLOSED_PARENTHESIS);
            }
        }

        private Failure() {
            super(null);
        }

        public /* synthetic */ Failure(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public abstract Throwable getException();
    }

    /* JADX INFO: compiled from: NebulaResult.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\t\u001a\u00028\u0001HÆ\u0003¢\u0006\u0002\u0010\u0007J\u001e\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u0001HÆ\u0001¢\u0006\u0002\u0010\u000bJ\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0013\u0010\u0003\u001a\u00028\u0001¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/amazon/nebulasdk/core/result/NebulaResult$Success;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/amazon/nebulasdk/core/result/NebulaResult;", "data", "<init>", "(Ljava/lang/Object;)V", "getData", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "copy", "(Ljava/lang/Object;)Lcom/amazon/nebulasdk/core/result/NebulaResult$Success;", "equals", "", "other", "", "hashCode", "", "toString", "", "NebulaSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Success<T> extends NebulaResult<T> {
        private final T data;

        public Success(T t2) {
            super(null);
            this.data = t2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Success copy$default(Success success, Object obj, int i2, Object obj2) {
            if ((i2 & 1) != 0) {
                obj = success.data;
            }
            return success.copy(obj);
        }

        public final T component1() {
            return this.data;
        }

        public final Success<T> copy(T data) {
            return new Success<>(data);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Success) && Intrinsics.areEqual(this.data, ((Success) other).data);
        }

        public final T getData() {
            return this.data;
        }

        public int hashCode() {
            T t2 = this.data;
            if (t2 == null) {
                return 0;
            }
            return t2.hashCode();
        }

        public String toString() {
            return AesCmacKeyManager$$ExternalSyntheticLambda0.m(this.data, "Success(data=", CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private NebulaResult() {
    }

    public /* synthetic */ NebulaResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
