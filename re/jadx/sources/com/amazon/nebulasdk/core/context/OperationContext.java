package com.amazon.nebulasdk.core.context;

import a.B$$ExternalSyntheticOutline0;
import a.G$$ExternalSyntheticOutline0;
import a.J$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.collection.DoubleList$$ExternalSyntheticOutline0;
import androidx.compose.material.icons.automirrored.filled.ExitToAppKt$$ExternalSyntheticOutline0;
import androidx.core.app.FrameMetricsAggregator;
import androidx.media3.muxer.ByteBufferAllocator$$ExternalSyntheticLambda0;
import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline0;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import com.amazon.nebulasdk.gateways.model.ActionType;
import com.amazon.nebulasdk.gateways.online.GatewayServiceSyncManager;
import com.amazon.nebulasdk.gateways.online.IloqConfigurationRepositoryImpl;
import com.amazon.nebulasdk.operationmanagers.AccessPointOperationData;
import com.amazon.rabbit.android.accessinformation.sync.SecureAccessSynchronizerImpl;
import com.amazon.rabbit.android.data.cosmos.SecureDeliverySyncManager;
import com.amazon.rabbit.android.keyforbusiness.lockbox.common.HandleDeliveryExceptionTask;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.core.Extras;
import com.amazon.texmexconfig.models.Constants;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jmrtd.PassportService;

/* JADX INFO: compiled from: OperationContext.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\t\u0004\u0005\u0006\u0007\b\t\n\u000b\fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\r\u000e\u000f\u0010\u0011\u0012¨\u0006\u0013"}, d2 = {"Lcom/amazon/nebulasdk/core/context/OperationContext;", "", "<init>", "()V", "WithSessionId", "WithRetriableBuilder", "WithStatusResponseErrorCode", "Unlock", "Lock", "EndAccess", "Precheck", "CitiboxPayloadSync", "ImageDownload", "Lcom/amazon/nebulasdk/core/context/OperationContext$CitiboxPayloadSync;", "Lcom/amazon/nebulasdk/core/context/OperationContext$EndAccess;", "Lcom/amazon/nebulasdk/core/context/OperationContext$ImageDownload;", "Lcom/amazon/nebulasdk/core/context/OperationContext$Lock;", "Lcom/amazon/nebulasdk/core/context/OperationContext$Precheck;", "Lcom/amazon/nebulasdk/core/context/OperationContext$Unlock;", "NebulaSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class OperationContext {

    /* JADX INFO: compiled from: OperationContext.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\"B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000e\u0010\u0015\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\nJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\nHÆ\u0003J7\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020 HÖ\u0081\u0004J\n\u0010!\u001a\u00020\bHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006#"}, d2 = {"Lcom/amazon/nebulasdk/core/context/OperationContext$CitiboxPayloadSync;", "Lcom/amazon/nebulasdk/core/context/OperationContext;", Extras.INSTANT_OFFER_START_TIME, "", "operationData", "Lcom/amazon/nebulasdk/operationmanagers/AccessPointOperationData$SecureAccess;", "uniqueIds", "", "", "stage", "Lcom/amazon/nebulasdk/core/context/OperationContext$CitiboxPayloadSync$Stage;", "<init>", "(JLcom/amazon/nebulasdk/operationmanagers/AccessPointOperationData$SecureAccess;Ljava/util/List;Lcom/amazon/nebulasdk/core/context/OperationContext$CitiboxPayloadSync$Stage;)V", "getStartTime", "()J", "getOperationData", "()Lcom/amazon/nebulasdk/operationmanagers/AccessPointOperationData$SecureAccess;", "getUniqueIds", "()Ljava/util/List;", "getStage", "()Lcom/amazon/nebulasdk/core/context/OperationContext$CitiboxPayloadSync$Stage;", "withStage", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Stage", "NebulaSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class CitiboxPayloadSync extends OperationContext {
        private final AccessPointOperationData.SecureAccess operationData;
        private final Stage stage;
        private final long startTime;
        private final List<String> uniqueIds;

        /* JADX INFO: compiled from: OperationContext.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/nebulasdk/core/context/OperationContext$CitiboxPayloadSync$Stage;", "", "errorPrefix", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getErrorPrefix", "()Ljava/lang/String;", "ACCESS_SESSION", "CITIBOX_PAYLOAD", "NebulaSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public enum Stage {
            ACCESS_SESSION(IloqConfigurationRepositoryImpl.KGS_ACCESS_SESSION_ERROR_PREFIX),
            CITIBOX_PAYLOAD("KGS_CITIBOX_PAYLOAD_ERROR ");

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
            private final String errorPrefix;

            Stage(String str) {
                this.errorPrefix = str;
            }

            public static EnumEntries<Stage> getEntries() {
                return $ENTRIES;
            }

            public final String getErrorPrefix() {
                return this.errorPrefix;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CitiboxPayloadSync(long j2, AccessPointOperationData.SecureAccess operationData, List<String> uniqueIds, Stage stage) {
            super(null);
            Intrinsics.checkNotNullParameter(operationData, "operationData");
            Intrinsics.checkNotNullParameter(uniqueIds, "uniqueIds");
            Intrinsics.checkNotNullParameter(stage, "stage");
            this.startTime = j2;
            this.operationData = operationData;
            this.uniqueIds = uniqueIds;
            this.stage = stage;
        }

        public /* synthetic */ CitiboxPayloadSync(long j2, AccessPointOperationData.SecureAccess secureAccess, List list, Stage stage, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(j2, secureAccess, list, (i2 & 8) != 0 ? Stage.ACCESS_SESSION : stage);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CitiboxPayloadSync copy$default(CitiboxPayloadSync citiboxPayloadSync, long j2, AccessPointOperationData.SecureAccess secureAccess, List list, Stage stage, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                j2 = citiboxPayloadSync.startTime;
            }
            long j3 = j2;
            if ((i2 & 2) != 0) {
                secureAccess = citiboxPayloadSync.operationData;
            }
            AccessPointOperationData.SecureAccess secureAccess2 = secureAccess;
            if ((i2 & 4) != 0) {
                list = citiboxPayloadSync.uniqueIds;
            }
            List list2 = list;
            if ((i2 & 8) != 0) {
                stage = citiboxPayloadSync.stage;
            }
            return citiboxPayloadSync.copy(j3, secureAccess2, list2, stage);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getStartTime() {
            return this.startTime;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final AccessPointOperationData.SecureAccess getOperationData() {
            return this.operationData;
        }

        public final List<String> component3() {
            return this.uniqueIds;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Stage getStage() {
            return this.stage;
        }

        public final CitiboxPayloadSync copy(long startTime, AccessPointOperationData.SecureAccess operationData, List<String> uniqueIds, Stage stage) {
            Intrinsics.checkNotNullParameter(operationData, "operationData");
            Intrinsics.checkNotNullParameter(uniqueIds, "uniqueIds");
            Intrinsics.checkNotNullParameter(stage, "stage");
            return new CitiboxPayloadSync(startTime, operationData, uniqueIds, stage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CitiboxPayloadSync)) {
                return false;
            }
            CitiboxPayloadSync citiboxPayloadSync = (CitiboxPayloadSync) other;
            return this.startTime == citiboxPayloadSync.startTime && Intrinsics.areEqual(this.operationData, citiboxPayloadSync.operationData) && Intrinsics.areEqual(this.uniqueIds, citiboxPayloadSync.uniqueIds) && this.stage == citiboxPayloadSync.stage;
        }

        public final AccessPointOperationData.SecureAccess getOperationData() {
            return this.operationData;
        }

        public final Stage getStage() {
            return this.stage;
        }

        public final long getStartTime() {
            return this.startTime;
        }

        public final List<String> getUniqueIds() {
            return this.uniqueIds;
        }

        public int hashCode() {
            return this.stage.hashCode() + B$$ExternalSyntheticOutline0.m((this.operationData.hashCode() + (Long.hashCode(this.startTime) * 31)) * 31, 31, this.uniqueIds);
        }

        public String toString() {
            return "CitiboxPayloadSync(startTime=" + this.startTime + ", operationData=" + this.operationData + ", uniqueIds=" + this.uniqueIds + ", stage=" + this.stage + CrashDetailKeys.CLOSED_PARENTHESIS;
        }

        public final CitiboxPayloadSync withStage(Stage stage) {
            Intrinsics.checkNotNullParameter(stage, "stage");
            return copy$default(this, 0L, null, null, stage, 7, null);
        }
    }

    /* JADX INFO: compiled from: OperationContext.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0006\n\u0002\b&\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u00022\b\u0012\u0004\u0012\u00020\u00000\u00032\b\u0012\u0004\u0012\u00020\u00000\u0004Ba\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010&\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\fH\u0016J\u0010\u0010'\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\bH\u0016J\u0010\u0010(\u001a\u00020\u00002\u0006\u0010)\u001a\u00020\fH\u0016J\t\u0010*\u001a\u00020\u0006HÆ\u0003J\t\u0010+\u001a\u00020\bHÆ\u0003J\t\u0010,\u001a\u00020\nHÆ\u0003J\t\u0010-\u001a\u00020\fHÆ\u0003J\u000f\u0010.\u001a\b\u0012\u0004\u0012\u00020\f0\u000eHÆ\u0003J\t\u0010/\u001a\u00020\u0010HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\fHÆ\u0003J\u0010\u00101\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010#J\u000b\u00102\u001a\u0004\u0018\u00010\fHÆ\u0003Jt\u00103\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u00104J\u0014\u00105\u001a\u00020\b2\b\u00106\u001a\u0004\u0018\u000107HÖ\u0083\u0004J\n\u00108\u001a\u000209HÖ\u0081\u0004J\n\u0010:\u001a\u00020\fHÖ\u0081\u0004R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001dR\u0015\u0010\u0012\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\u0012\u0010#R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001d¨\u0006;"}, d2 = {"Lcom/amazon/nebulasdk/core/context/OperationContext$EndAccess;", "Lcom/amazon/nebulasdk/core/context/OperationContext;", "Lcom/amazon/nebulasdk/core/context/OperationContext$WithSessionId;", "Lcom/amazon/nebulasdk/core/context/OperationContext$WithRetriableBuilder;", "Lcom/amazon/nebulasdk/core/context/OperationContext$WithStatusResponseErrorCode;", Extras.INSTANT_OFFER_START_TIME, "", "leaveOpen", "", "actionType", "Lcom/amazon/nebulasdk/gateways/model/ActionType;", HandleDeliveryExceptionTask.KEY_ACCESS_POINT_ID, "", "sortedUniqueIds", "", "retryCount", "", "sessionId", "isRetriable", "statusResponseErrorCode", "<init>", "(JZLcom/amazon/nebulasdk/gateways/model/ActionType;Ljava/lang/String;Ljava/util/List;DLjava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)V", "getStartTime", "()J", "getLeaveOpen", "()Z", "getActionType", "()Lcom/amazon/nebulasdk/gateways/model/ActionType;", "getAccessPointId", "()Ljava/lang/String;", "getSortedUniqueIds", "()Ljava/util/List;", "getRetryCount", "()D", "getSessionId", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getStatusResponseErrorCode", "withSessionId", "withRetriable", "withStatusResponseErrorCode", "errorCode", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(JZLcom/amazon/nebulasdk/gateways/model/ActionType;Ljava/lang/String;Ljava/util/List;DLjava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)Lcom/amazon/nebulasdk/core/context/OperationContext$EndAccess;", "equals", "other", "", "hashCode", "", "toString", "NebulaSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class EndAccess extends OperationContext implements WithSessionId<EndAccess>, WithRetriableBuilder<EndAccess>, WithStatusResponseErrorCode<EndAccess> {
        private final String accessPointId;
        private final ActionType actionType;
        private final Boolean isRetriable;
        private final boolean leaveOpen;
        private final double retryCount;
        private final String sessionId;
        private final List<String> sortedUniqueIds;
        private final long startTime;
        private final String statusResponseErrorCode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EndAccess(long j2, boolean z2, ActionType actionType, String accessPointId, List<String> sortedUniqueIds, double d2, String str, Boolean bool, String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(actionType, "actionType");
            Intrinsics.checkNotNullParameter(accessPointId, "accessPointId");
            Intrinsics.checkNotNullParameter(sortedUniqueIds, "sortedUniqueIds");
            this.startTime = j2;
            this.leaveOpen = z2;
            this.actionType = actionType;
            this.accessPointId = accessPointId;
            this.sortedUniqueIds = sortedUniqueIds;
            this.retryCount = d2;
            this.sessionId = str;
            this.isRetriable = bool;
            this.statusResponseErrorCode = str2;
        }

        public /* synthetic */ EndAccess(long j2, boolean z2, ActionType actionType, String str, List list, double d2, String str2, Boolean bool, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(j2, z2, actionType, str, list, d2, (i2 & 64) != 0 ? null : str2, (i2 & 128) != 0 ? null : bool, (i2 & 256) != 0 ? null : str3);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ EndAccess copy$default(EndAccess endAccess, long j2, boolean z2, ActionType actionType, String str, List list, double d2, String str2, Boolean bool, String str3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                j2 = endAccess.startTime;
            }
            long j3 = j2;
            if ((i2 & 2) != 0) {
                z2 = endAccess.leaveOpen;
            }
            return endAccess.copy(j3, z2, (i2 & 4) != 0 ? endAccess.actionType : actionType, (i2 & 8) != 0 ? endAccess.accessPointId : str, (i2 & 16) != 0 ? endAccess.sortedUniqueIds : list, (i2 & 32) != 0 ? endAccess.retryCount : d2, (i2 & 64) != 0 ? endAccess.sessionId : str2, (i2 & 128) != 0 ? endAccess.isRetriable : bool, (i2 & 256) != 0 ? endAccess.statusResponseErrorCode : str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getStartTime() {
            return this.startTime;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getLeaveOpen() {
            return this.leaveOpen;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final ActionType getActionType() {
            return this.actionType;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getAccessPointId() {
            return this.accessPointId;
        }

        public final List<String> component5() {
            return this.sortedUniqueIds;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final double getRetryCount() {
            return this.retryCount;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getSessionId() {
            return this.sessionId;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final Boolean getIsRetriable() {
            return this.isRetriable;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getStatusResponseErrorCode() {
            return this.statusResponseErrorCode;
        }

        public final EndAccess copy(long startTime, boolean leaveOpen, ActionType actionType, String accessPointId, List<String> sortedUniqueIds, double retryCount, String sessionId, Boolean isRetriable, String statusResponseErrorCode) {
            Intrinsics.checkNotNullParameter(actionType, "actionType");
            Intrinsics.checkNotNullParameter(accessPointId, "accessPointId");
            Intrinsics.checkNotNullParameter(sortedUniqueIds, "sortedUniqueIds");
            return new EndAccess(startTime, leaveOpen, actionType, accessPointId, sortedUniqueIds, retryCount, sessionId, isRetriable, statusResponseErrorCode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EndAccess)) {
                return false;
            }
            EndAccess endAccess = (EndAccess) other;
            return this.startTime == endAccess.startTime && this.leaveOpen == endAccess.leaveOpen && this.actionType == endAccess.actionType && Intrinsics.areEqual(this.accessPointId, endAccess.accessPointId) && Intrinsics.areEqual(this.sortedUniqueIds, endAccess.sortedUniqueIds) && Double.compare(this.retryCount, endAccess.retryCount) == 0 && Intrinsics.areEqual(this.sessionId, endAccess.sessionId) && Intrinsics.areEqual(this.isRetriable, endAccess.isRetriable) && Intrinsics.areEqual(this.statusResponseErrorCode, endAccess.statusResponseErrorCode);
        }

        public final String getAccessPointId() {
            return this.accessPointId;
        }

        public final ActionType getActionType() {
            return this.actionType;
        }

        public final boolean getLeaveOpen() {
            return this.leaveOpen;
        }

        public final double getRetryCount() {
            return this.retryCount;
        }

        public final String getSessionId() {
            return this.sessionId;
        }

        public final List<String> getSortedUniqueIds() {
            return this.sortedUniqueIds;
        }

        public final long getStartTime() {
            return this.startTime;
        }

        public final String getStatusResponseErrorCode() {
            return this.statusResponseErrorCode;
        }

        public int hashCode() {
            int iM = ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.retryCount, B$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m((this.actionType.hashCode() + J$$ExternalSyntheticOutline0.m(Long.hashCode(this.startTime) * 31, 31, this.leaveOpen)) * 31, 31, this.accessPointId), 31, this.sortedUniqueIds), 31);
            String str = this.sessionId;
            int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
            Boolean bool = this.isRetriable;
            int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
            String str2 = this.statusResponseErrorCode;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        public final Boolean isRetriable() {
            return this.isRetriable;
        }

        public String toString() {
            long j2 = this.startTime;
            boolean z2 = this.leaveOpen;
            ActionType actionType = this.actionType;
            String str = this.accessPointId;
            List<String> list = this.sortedUniqueIds;
            double d2 = this.retryCount;
            String str2 = this.sessionId;
            Boolean bool = this.isRetriable;
            String str3 = this.statusResponseErrorCode;
            StringBuilder sb = new StringBuilder("EndAccess(startTime=");
            sb.append(j2);
            sb.append(", leaveOpen=");
            sb.append(z2);
            sb.append(", actionType=");
            sb.append(actionType);
            sb.append(", accessPointId=");
            sb.append(str);
            sb.append(", sortedUniqueIds=");
            sb.append(list);
            sb.append(", retryCount=");
            ExitToAppKt$$ExternalSyntheticOutline0.m(d2, ", sessionId=", str2, sb);
            sb.append(", isRetriable=");
            sb.append(bool);
            sb.append(", statusResponseErrorCode=");
            sb.append(str3);
            sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
            return sb.toString();
        }

        @Override // com.amazon.nebulasdk.core.context.OperationContext.WithRetriableBuilder
        public EndAccess withRetriable(boolean isRetriable) {
            return copy$default(this, 0L, false, null, null, null, 0.0d, null, Boolean.valueOf(isRetriable), null, 383, null);
        }

        @Override // com.amazon.nebulasdk.core.context.OperationContext.WithSessionId
        public EndAccess withSessionId(String sessionId) {
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            return copy$default(this, 0L, false, null, null, null, 0.0d, sessionId, null, null, 447, null);
        }

        @Override // com.amazon.nebulasdk.core.context.OperationContext.WithStatusResponseErrorCode
        public EndAccess withStatusResponseErrorCode(String errorCode) {
            Intrinsics.checkNotNullParameter(errorCode, "errorCode");
            return copy$default(this, 0L, false, null, null, null, 0.0d, null, null, errorCode, 255, null);
        }
    }

    /* JADX INFO: compiled from: OperationContext.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\nJ\u000e\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u0005J\u0016\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010#\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0016J\u000b\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003J`\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010&J\u0014\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*HÖ\u0083\u0004J\n\u0010+\u001a\u00020,HÖ\u0081\u0004J\n\u0010-\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011¨\u0006."}, d2 = {"Lcom/amazon/nebulasdk/core/context/OperationContext$ImageDownload;", "Lcom/amazon/nebulasdk/core/context/OperationContext;", Constants.TEXMEX_ENDPOINT_KEY_PREFIX, "Lcom/amazon/nebulasdk/gateways/online/GatewayServiceSyncManager$GatewayServiceEndpoint;", HandleDeliveryExceptionTask.KEY_BUILDING_ID, "", "dataType", "imageUrl", "actionUuid", "fileSizeBytes", "", "photoType", "<init>", "(Lcom/amazon/nebulasdk/gateways/online/GatewayServiceSyncManager$GatewayServiceEndpoint;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;)V", "getEndpoint", "()Lcom/amazon/nebulasdk/gateways/online/GatewayServiceSyncManager$GatewayServiceEndpoint;", "getBuildingId", "()Ljava/lang/String;", "getDataType", "getImageUrl", "getActionUuid", "getFileSizeBytes", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getPhotoType", "withFileSize", MetricsConfigurationConstants.SIZE_KEY, "withPhotoType", "type", "withDataTypeAndImageUrl", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Lcom/amazon/nebulasdk/gateways/online/GatewayServiceSyncManager$GatewayServiceEndpoint;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;)Lcom/amazon/nebulasdk/core/context/OperationContext$ImageDownload;", "equals", "", "other", "", "hashCode", "", "toString", "NebulaSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ImageDownload extends OperationContext {
        private final String actionUuid;
        private final String buildingId;
        private final String dataType;
        private final GatewayServiceSyncManager.GatewayServiceEndpoint endpoint;
        private final Double fileSizeBytes;
        private final String imageUrl;
        private final String photoType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ImageDownload(GatewayServiceSyncManager.GatewayServiceEndpoint endpoint, String str, String str2, String str3, String str4, Double d2, String str5) {
            super(null);
            Intrinsics.checkNotNullParameter(endpoint, "endpoint");
            this.endpoint = endpoint;
            this.buildingId = str;
            this.dataType = str2;
            this.imageUrl = str3;
            this.actionUuid = str4;
            this.fileSizeBytes = d2;
            this.photoType = str5;
        }

        public /* synthetic */ ImageDownload(GatewayServiceSyncManager.GatewayServiceEndpoint gatewayServiceEndpoint, String str, String str2, String str3, String str4, Double d2, String str5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(gatewayServiceEndpoint, str, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? null : str3, str4, (i2 & 32) != 0 ? null : d2, (i2 & 64) != 0 ? null : str5);
        }

        public static /* synthetic */ ImageDownload copy$default(ImageDownload imageDownload, GatewayServiceSyncManager.GatewayServiceEndpoint gatewayServiceEndpoint, String str, String str2, String str3, String str4, Double d2, String str5, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                gatewayServiceEndpoint = imageDownload.endpoint;
            }
            if ((i2 & 2) != 0) {
                str = imageDownload.buildingId;
            }
            if ((i2 & 4) != 0) {
                str2 = imageDownload.dataType;
            }
            if ((i2 & 8) != 0) {
                str3 = imageDownload.imageUrl;
            }
            if ((i2 & 16) != 0) {
                str4 = imageDownload.actionUuid;
            }
            if ((i2 & 32) != 0) {
                d2 = imageDownload.fileSizeBytes;
            }
            if ((i2 & 64) != 0) {
                str5 = imageDownload.photoType;
            }
            Double d3 = d2;
            String str6 = str5;
            String str7 = str4;
            String str8 = str2;
            return imageDownload.copy(gatewayServiceEndpoint, str, str8, str3, str7, d3, str6);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final GatewayServiceSyncManager.GatewayServiceEndpoint getEndpoint() {
            return this.endpoint;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getBuildingId() {
            return this.buildingId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getDataType() {
            return this.dataType;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getImageUrl() {
            return this.imageUrl;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getActionUuid() {
            return this.actionUuid;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final Double getFileSizeBytes() {
            return this.fileSizeBytes;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getPhotoType() {
            return this.photoType;
        }

        public final ImageDownload copy(GatewayServiceSyncManager.GatewayServiceEndpoint endpoint, String buildingId, String dataType, String imageUrl, String actionUuid, Double fileSizeBytes, String photoType) {
            Intrinsics.checkNotNullParameter(endpoint, "endpoint");
            return new ImageDownload(endpoint, buildingId, dataType, imageUrl, actionUuid, fileSizeBytes, photoType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ImageDownload)) {
                return false;
            }
            ImageDownload imageDownload = (ImageDownload) other;
            return this.endpoint == imageDownload.endpoint && Intrinsics.areEqual(this.buildingId, imageDownload.buildingId) && Intrinsics.areEqual(this.dataType, imageDownload.dataType) && Intrinsics.areEqual(this.imageUrl, imageDownload.imageUrl) && Intrinsics.areEqual(this.actionUuid, imageDownload.actionUuid) && Intrinsics.areEqual((Object) this.fileSizeBytes, (Object) imageDownload.fileSizeBytes) && Intrinsics.areEqual(this.photoType, imageDownload.photoType);
        }

        public final String getActionUuid() {
            return this.actionUuid;
        }

        public final String getBuildingId() {
            return this.buildingId;
        }

        public final String getDataType() {
            return this.dataType;
        }

        public final GatewayServiceSyncManager.GatewayServiceEndpoint getEndpoint() {
            return this.endpoint;
        }

        public final Double getFileSizeBytes() {
            return this.fileSizeBytes;
        }

        public final String getImageUrl() {
            return this.imageUrl;
        }

        public final String getPhotoType() {
            return this.photoType;
        }

        public int hashCode() {
            int iHashCode = this.endpoint.hashCode() * 31;
            String str = this.buildingId;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.dataType;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.imageUrl;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.actionUuid;
            int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
            Double d2 = this.fileSizeBytes;
            int iHashCode6 = (iHashCode5 + (d2 == null ? 0 : d2.hashCode())) * 31;
            String str5 = this.photoType;
            return iHashCode6 + (str5 != null ? str5.hashCode() : 0);
        }

        public String toString() {
            GatewayServiceSyncManager.GatewayServiceEndpoint gatewayServiceEndpoint = this.endpoint;
            String str = this.buildingId;
            String str2 = this.dataType;
            String str3 = this.imageUrl;
            String str4 = this.actionUuid;
            Double d2 = this.fileSizeBytes;
            String str5 = this.photoType;
            StringBuilder sb = new StringBuilder("ImageDownload(endpoint=");
            sb.append(gatewayServiceEndpoint);
            sb.append(", buildingId=");
            sb.append(str);
            sb.append(", dataType=");
            MetricSchema$$ExternalSyntheticOutline3.m(sb, str2, ", imageUrl=", str3, ", actionUuid=");
            sb.append(str4);
            sb.append(", fileSizeBytes=");
            sb.append(d2);
            sb.append(", photoType=");
            return G$$ExternalSyntheticOutline0.m(sb, str5, CrashDetailKeys.CLOSED_PARENTHESIS);
        }

        public final ImageDownload withDataTypeAndImageUrl(String dataType, String imageUrl) {
            Intrinsics.checkNotNullParameter(dataType, "dataType");
            Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
            return copy$default(this, null, null, dataType, imageUrl, null, null, null, 115, null);
        }

        public final ImageDownload withFileSize(double size) {
            return copy$default(this, null, null, null, null, null, Double.valueOf(size), null, 95, null);
        }

        public final ImageDownload withPhotoType(String type) {
            Intrinsics.checkNotNullParameter(type, "type");
            return copy$default(this, null, null, null, null, null, null, type, 63, null);
        }
    }

    /* JADX INFO: compiled from: OperationContext.kt */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b!\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u00022\b\u0012\u0004\u0012\u00020\u00000\u00032\b\u0012\u0004\u0012\u00020\u00000\u0004BY\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010#\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\nH\u0016J\u0010\u0010$\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010%\u001a\u00020\u00002\u0006\u0010&\u001a\u00020\nH\u0016J\t\u0010'\u001a\u00020\u0006HÆ\u0003J\t\u0010(\u001a\u00020\bHÆ\u0003J\t\u0010)\u001a\u00020\nHÆ\u0003J\u000f\u0010*\u001a\b\u0012\u0004\u0012\u00020\n0\fHÆ\u0003J\t\u0010+\u001a\u00020\u000eHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0010\u0010-\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0002\u0010 J\u000b\u0010.\u001a\u0004\u0018\u00010\nHÆ\u0003Jj\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u00100J\u0014\u00101\u001a\u00020\u00112\b\u00102\u001a\u0004\u0018\u000103HÖ\u0083\u0004J\n\u00104\u001a\u000205HÖ\u0081\u0004J\n\u00106\u001a\u00020\nHÖ\u0081\u0004R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001aR\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\u0010\u0010 R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001a¨\u00067"}, d2 = {"Lcom/amazon/nebulasdk/core/context/OperationContext$Lock;", "Lcom/amazon/nebulasdk/core/context/OperationContext;", "Lcom/amazon/nebulasdk/core/context/OperationContext$WithSessionId;", "Lcom/amazon/nebulasdk/core/context/OperationContext$WithRetriableBuilder;", "Lcom/amazon/nebulasdk/core/context/OperationContext$WithStatusResponseErrorCode;", Extras.INSTANT_OFFER_START_TIME, "", "actionType", "Lcom/amazon/nebulasdk/gateways/model/ActionType;", HandleDeliveryExceptionTask.KEY_ACCESS_POINT_ID, "", "sortedUniqueIds", "", "retryCount", "", "sessionId", "isRetriable", "", "statusResponseErrorCode", "<init>", "(JLcom/amazon/nebulasdk/gateways/model/ActionType;Ljava/lang/String;Ljava/util/List;DLjava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)V", "getStartTime", "()J", "getActionType", "()Lcom/amazon/nebulasdk/gateways/model/ActionType;", "getAccessPointId", "()Ljava/lang/String;", "getSortedUniqueIds", "()Ljava/util/List;", "getRetryCount", "()D", "getSessionId", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getStatusResponseErrorCode", "withSessionId", "withRetriable", "withStatusResponseErrorCode", "errorCode", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(JLcom/amazon/nebulasdk/gateways/model/ActionType;Ljava/lang/String;Ljava/util/List;DLjava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)Lcom/amazon/nebulasdk/core/context/OperationContext$Lock;", "equals", "other", "", "hashCode", "", "toString", "NebulaSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Lock extends OperationContext implements WithSessionId<Lock>, WithRetriableBuilder<Lock>, WithStatusResponseErrorCode<Lock> {
        private final String accessPointId;
        private final ActionType actionType;
        private final Boolean isRetriable;
        private final double retryCount;
        private final String sessionId;
        private final List<String> sortedUniqueIds;
        private final long startTime;
        private final String statusResponseErrorCode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Lock(long j2, ActionType actionType, String accessPointId, List<String> sortedUniqueIds, double d2, String str, Boolean bool, String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(actionType, "actionType");
            Intrinsics.checkNotNullParameter(accessPointId, "accessPointId");
            Intrinsics.checkNotNullParameter(sortedUniqueIds, "sortedUniqueIds");
            this.startTime = j2;
            this.actionType = actionType;
            this.accessPointId = accessPointId;
            this.sortedUniqueIds = sortedUniqueIds;
            this.retryCount = d2;
            this.sessionId = str;
            this.isRetriable = bool;
            this.statusResponseErrorCode = str2;
        }

        public /* synthetic */ Lock(long j2, ActionType actionType, String str, List list, double d2, String str2, Boolean bool, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(j2, actionType, str, list, d2, (i2 & 32) != 0 ? null : str2, (i2 & 64) != 0 ? null : bool, (i2 & 128) != 0 ? null : str3);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Lock copy$default(Lock lock, long j2, ActionType actionType, String str, List list, double d2, String str2, Boolean bool, String str3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                j2 = lock.startTime;
            }
            long j3 = j2;
            if ((i2 & 2) != 0) {
                actionType = lock.actionType;
            }
            ActionType actionType2 = actionType;
            if ((i2 & 4) != 0) {
                str = lock.accessPointId;
            }
            return lock.copy(j3, actionType2, str, (i2 & 8) != 0 ? lock.sortedUniqueIds : list, (i2 & 16) != 0 ? lock.retryCount : d2, (i2 & 32) != 0 ? lock.sessionId : str2, (i2 & 64) != 0 ? lock.isRetriable : bool, (i2 & 128) != 0 ? lock.statusResponseErrorCode : str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getStartTime() {
            return this.startTime;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final ActionType getActionType() {
            return this.actionType;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getAccessPointId() {
            return this.accessPointId;
        }

        public final List<String> component4() {
            return this.sortedUniqueIds;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final double getRetryCount() {
            return this.retryCount;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getSessionId() {
            return this.sessionId;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final Boolean getIsRetriable() {
            return this.isRetriable;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getStatusResponseErrorCode() {
            return this.statusResponseErrorCode;
        }

        public final Lock copy(long startTime, ActionType actionType, String accessPointId, List<String> sortedUniqueIds, double retryCount, String sessionId, Boolean isRetriable, String statusResponseErrorCode) {
            Intrinsics.checkNotNullParameter(actionType, "actionType");
            Intrinsics.checkNotNullParameter(accessPointId, "accessPointId");
            Intrinsics.checkNotNullParameter(sortedUniqueIds, "sortedUniqueIds");
            return new Lock(startTime, actionType, accessPointId, sortedUniqueIds, retryCount, sessionId, isRetriable, statusResponseErrorCode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Lock)) {
                return false;
            }
            Lock lock = (Lock) other;
            return this.startTime == lock.startTime && this.actionType == lock.actionType && Intrinsics.areEqual(this.accessPointId, lock.accessPointId) && Intrinsics.areEqual(this.sortedUniqueIds, lock.sortedUniqueIds) && Double.compare(this.retryCount, lock.retryCount) == 0 && Intrinsics.areEqual(this.sessionId, lock.sessionId) && Intrinsics.areEqual(this.isRetriable, lock.isRetriable) && Intrinsics.areEqual(this.statusResponseErrorCode, lock.statusResponseErrorCode);
        }

        public final String getAccessPointId() {
            return this.accessPointId;
        }

        public final ActionType getActionType() {
            return this.actionType;
        }

        public final double getRetryCount() {
            return this.retryCount;
        }

        public final String getSessionId() {
            return this.sessionId;
        }

        public final List<String> getSortedUniqueIds() {
            return this.sortedUniqueIds;
        }

        public final long getStartTime() {
            return this.startTime;
        }

        public final String getStatusResponseErrorCode() {
            return this.statusResponseErrorCode;
        }

        public int hashCode() {
            int iM = ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.retryCount, B$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m((this.actionType.hashCode() + (Long.hashCode(this.startTime) * 31)) * 31, 31, this.accessPointId), 31, this.sortedUniqueIds), 31);
            String str = this.sessionId;
            int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
            Boolean bool = this.isRetriable;
            int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
            String str2 = this.statusResponseErrorCode;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        public final Boolean isRetriable() {
            return this.isRetriable;
        }

        public String toString() {
            long j2 = this.startTime;
            ActionType actionType = this.actionType;
            String str = this.accessPointId;
            List<String> list = this.sortedUniqueIds;
            double d2 = this.retryCount;
            String str2 = this.sessionId;
            Boolean bool = this.isRetriable;
            String str3 = this.statusResponseErrorCode;
            StringBuilder sb = new StringBuilder("Lock(startTime=");
            sb.append(j2);
            sb.append(", actionType=");
            sb.append(actionType);
            sb.append(", accessPointId=");
            sb.append(str);
            sb.append(", sortedUniqueIds=");
            sb.append(list);
            FtsTableInfo$$ExternalSyntheticOutline0.m(d2, ", retryCount=", ", sessionId=", sb);
            DoubleList$$ExternalSyntheticOutline0.m(bool, str2, ", isRetriable=", ", statusResponseErrorCode=", sb);
            return G$$ExternalSyntheticOutline0.m(sb, str3, CrashDetailKeys.CLOSED_PARENTHESIS);
        }

        @Override // com.amazon.nebulasdk.core.context.OperationContext.WithRetriableBuilder
        public Lock withRetriable(boolean isRetriable) {
            return copy$default(this, 0L, null, null, null, 0.0d, null, Boolean.valueOf(isRetriable), null, 191, null);
        }

        @Override // com.amazon.nebulasdk.core.context.OperationContext.WithSessionId
        public Lock withSessionId(String sessionId) {
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            return copy$default(this, 0L, null, null, null, 0.0d, sessionId, null, null, PassportService.DEFAULT_MAX_BLOCKSIZE, null);
        }

        @Override // com.amazon.nebulasdk.core.context.OperationContext.WithStatusResponseErrorCode
        public Lock withStatusResponseErrorCode(String errorCode) {
            Intrinsics.checkNotNullParameter(errorCode, "errorCode");
            return copy$default(this, 0L, null, null, null, 0.0d, null, null, errorCode, 127, null);
        }
    }

    /* JADX INFO: compiled from: OperationContext.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0003J/\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0006HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/amazon/nebulasdk/core/context/OperationContext$Precheck;", "Lcom/amazon/nebulasdk/core/context/OperationContext;", Extras.INSTANT_OFFER_START_TIME, "", "uniqueTrIds", "", "", "sessionId", "<init>", "(JLjava/util/List;Ljava/lang/String;)V", "getStartTime", "()J", "getUniqueTrIds", "()Ljava/util/List;", "getSessionId", "()Ljava/lang/String;", "withSessionId", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "NebulaSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Precheck extends OperationContext {
        private final String sessionId;
        private final long startTime;
        private final List<String> uniqueTrIds;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Precheck(long j2, List<String> uniqueTrIds, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(uniqueTrIds, "uniqueTrIds");
            this.startTime = j2;
            this.uniqueTrIds = uniqueTrIds;
            this.sessionId = str;
        }

        public /* synthetic */ Precheck(long j2, List list, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(j2, list, (i2 & 4) != 0 ? null : str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Precheck copy$default(Precheck precheck, long j2, List list, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                j2 = precheck.startTime;
            }
            if ((i2 & 2) != 0) {
                list = precheck.uniqueTrIds;
            }
            if ((i2 & 4) != 0) {
                str = precheck.sessionId;
            }
            return precheck.copy(j2, list, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getStartTime() {
            return this.startTime;
        }

        public final List<String> component2() {
            return this.uniqueTrIds;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getSessionId() {
            return this.sessionId;
        }

        public final Precheck copy(long startTime, List<String> uniqueTrIds, String sessionId) {
            Intrinsics.checkNotNullParameter(uniqueTrIds, "uniqueTrIds");
            return new Precheck(startTime, uniqueTrIds, sessionId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Precheck)) {
                return false;
            }
            Precheck precheck = (Precheck) other;
            return this.startTime == precheck.startTime && Intrinsics.areEqual(this.uniqueTrIds, precheck.uniqueTrIds) && Intrinsics.areEqual(this.sessionId, precheck.sessionId);
        }

        public final String getSessionId() {
            return this.sessionId;
        }

        public final long getStartTime() {
            return this.startTime;
        }

        public final List<String> getUniqueTrIds() {
            return this.uniqueTrIds;
        }

        public int hashCode() {
            int iM = B$$ExternalSyntheticOutline0.m(Long.hashCode(this.startTime) * 31, 31, this.uniqueTrIds);
            String str = this.sessionId;
            return iM + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            long j2 = this.startTime;
            List<String> list = this.uniqueTrIds;
            String str = this.sessionId;
            StringBuilder sb = new StringBuilder("Precheck(startTime=");
            sb.append(j2);
            sb.append(", uniqueTrIds=");
            sb.append(list);
            return MetricSchema$$ExternalSyntheticOutline1.m(sb, ", sessionId=", str, CrashDetailKeys.CLOSED_PARENTHESIS);
        }

        public final Precheck withSessionId(String sessionId) {
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            return copy$default(this, 0L, null, sessionId, 3, null);
        }
    }

    /* JADX INFO: compiled from: OperationContext.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002&'B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0012\u0010\u0011\u001a\u00020\u0012X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0012\u0010\u0015\u001a\u00020\u000eX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0018\u001a\u0004\u0018\u00010\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001e\u001a\u0004\u0018\u00010\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017R\u0018\u0010 \u001a\u0004\u0018\u00010!X\u0096\u0004¢\u0006\n\n\u0002\u0010#\u001a\u0004\b \u0010\"R\u0016\u0010$\u001a\u0004\u0018\u00010\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0017\u0082\u0001\u0002()¨\u0006*"}, d2 = {"Lcom/amazon/nebulasdk/core/context/OperationContext$Unlock;", "Lcom/amazon/nebulasdk/core/context/OperationContext;", "<init>", "()V", Extras.INSTANT_OFFER_START_TIME, "", "getStartTime", "()J", "operationData", "Lcom/amazon/nebulasdk/operationmanagers/AccessPointOperationData;", "getOperationData", "()Lcom/amazon/nebulasdk/operationmanagers/AccessPointOperationData;", "sortedUniqueIds", "", "", "getSortedUniqueIds", "()Ljava/util/List;", "retryCount", "", "getRetryCount", "()D", "deliveryType", "getDeliveryType", "()Ljava/lang/String;", "amazonAccessIngressPoint", "getAmazonAccessIngressPoint", "amazonAccessExitElapsedTime", "getAmazonAccessExitElapsedTime", "()Ljava/lang/Long;", "Ljava/lang/Long;", "sessionId", "getSessionId", "isRetriable", "", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "statusResponseErrorCode", "getStatusResponseErrorCode", SecureAccessSynchronizerImpl.SECURE_ACCESS_SYNC, SecureDeliverySyncManager.SECURE_DELIVERY_SYNC, "Lcom/amazon/nebulasdk/core/context/OperationContext$Unlock$SecureAccess;", "Lcom/amazon/nebulasdk/core/context/OperationContext$Unlock$SecureDelivery;", "NebulaSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static abstract class Unlock extends OperationContext {
        private final Long amazonAccessExitElapsedTime;
        private final String amazonAccessIngressPoint;
        private final Boolean isRetriable;
        private final String sessionId;
        private final String statusResponseErrorCode;

        /* JADX INFO: compiled from: OperationContext.kt */
        @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b'\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u00022\b\u0012\u0004\u0012\u00020\u00000\u00032\b\u0012\u0004\u0012\u00020\u00000\u0004Bm\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\n\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010)\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\nH\u0016J\u0010\u0010*\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010+\u001a\u00020\u00002\u0006\u0010,\u001a\u00020\nH\u0016J\t\u0010-\u001a\u00020\u0006HÆ\u0003J\t\u0010.\u001a\u00020\bHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000f\u00100\u001a\b\u0012\u0004\u0012\u00020\n0\fHÆ\u0003J\t\u00101\u001a\u00020\u000eHÆ\u0003J\t\u00102\u001a\u00020\nHÆ\u0003J\u0010\u00103\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010#J\u000b\u00104\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0010\u00105\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0002\u0010&J\u000b\u00106\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0082\u0001\u00107\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\n2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u00108J\u0014\u00109\u001a\u00020\u00132\b\u0010:\u001a\u0004\u0018\u00010;HÖ\u0083\u0004J\n\u0010<\u001a\u00020=HÖ\u0081\u0004J\n\u0010>\u001a\u00020\nHÖ\u0081\u0004R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\t\u001a\u0004\u0018\u00010\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\r\u001a\u00020\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0014\u0010\u000f\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001cR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\"\u0010#R\u0016\u0010\u0011\u001a\u0004\u0018\u00010\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001cR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0096\u0004¢\u0006\n\n\u0002\u0010'\u001a\u0004\b\u0012\u0010&R\u0016\u0010\u0014\u001a\u0004\u0018\u00010\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001c¨\u0006?"}, d2 = {"Lcom/amazon/nebulasdk/core/context/OperationContext$Unlock$SecureAccess;", "Lcom/amazon/nebulasdk/core/context/OperationContext$Unlock;", "Lcom/amazon/nebulasdk/core/context/OperationContext$WithSessionId;", "Lcom/amazon/nebulasdk/core/context/OperationContext$WithRetriableBuilder;", "Lcom/amazon/nebulasdk/core/context/OperationContext$WithStatusResponseErrorCode;", Extras.INSTANT_OFFER_START_TIME, "", "operationData", "Lcom/amazon/nebulasdk/operationmanagers/AccessPointOperationData;", "amazonAccessIngressPoint", "", "sortedUniqueIds", "", "retryCount", "", "deliveryType", "amazonAccessExitElapsedTime", "sessionId", "isRetriable", "", "statusResponseErrorCode", "<init>", "(JLcom/amazon/nebulasdk/operationmanagers/AccessPointOperationData;Ljava/lang/String;Ljava/util/List;DLjava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)V", "getStartTime", "()J", "getOperationData", "()Lcom/amazon/nebulasdk/operationmanagers/AccessPointOperationData;", "getAmazonAccessIngressPoint", "()Ljava/lang/String;", "getSortedUniqueIds", "()Ljava/util/List;", "getRetryCount", "()D", "getDeliveryType", "getAmazonAccessExitElapsedTime", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getSessionId", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getStatusResponseErrorCode", "withSessionId", "withRetriable", "withStatusResponseErrorCode", "errorCode", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(JLcom/amazon/nebulasdk/operationmanagers/AccessPointOperationData;Ljava/lang/String;Ljava/util/List;DLjava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)Lcom/amazon/nebulasdk/core/context/OperationContext$Unlock$SecureAccess;", "equals", "other", "", "hashCode", "", "toString", "NebulaSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class SecureAccess extends Unlock implements WithSessionId<SecureAccess>, WithRetriableBuilder<SecureAccess>, WithStatusResponseErrorCode<SecureAccess> {
            private final Long amazonAccessExitElapsedTime;
            private final String amazonAccessIngressPoint;
            private final String deliveryType;
            private final Boolean isRetriable;
            private final AccessPointOperationData operationData;
            private final double retryCount;
            private final String sessionId;
            private final List<String> sortedUniqueIds;
            private final long startTime;
            private final String statusResponseErrorCode;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SecureAccess(long j2, AccessPointOperationData operationData, String str, List<String> sortedUniqueIds, double d2, String deliveryType, Long l2, String str2, Boolean bool, String str3) {
                super(null);
                Intrinsics.checkNotNullParameter(operationData, "operationData");
                Intrinsics.checkNotNullParameter(sortedUniqueIds, "sortedUniqueIds");
                Intrinsics.checkNotNullParameter(deliveryType, "deliveryType");
                this.startTime = j2;
                this.operationData = operationData;
                this.amazonAccessIngressPoint = str;
                this.sortedUniqueIds = sortedUniqueIds;
                this.retryCount = d2;
                this.deliveryType = deliveryType;
                this.amazonAccessExitElapsedTime = l2;
                this.sessionId = str2;
                this.isRetriable = bool;
                this.statusResponseErrorCode = str3;
            }

            public /* synthetic */ SecureAccess(long j2, AccessPointOperationData accessPointOperationData, String str, List list, double d2, String str2, Long l2, String str3, Boolean bool, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(j2, accessPointOperationData, str, list, d2, str2, l2, (i2 & 128) != 0 ? null : str3, (i2 & 256) != 0 ? null : bool, (i2 & 512) != 0 ? null : str4);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ SecureAccess copy$default(SecureAccess secureAccess, long j2, AccessPointOperationData accessPointOperationData, String str, List list, double d2, String str2, Long l2, String str3, Boolean bool, String str4, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    j2 = secureAccess.startTime;
                }
                return secureAccess.copy(j2, (i2 & 2) != 0 ? secureAccess.operationData : accessPointOperationData, (i2 & 4) != 0 ? secureAccess.amazonAccessIngressPoint : str, (i2 & 8) != 0 ? secureAccess.sortedUniqueIds : list, (i2 & 16) != 0 ? secureAccess.retryCount : d2, (i2 & 32) != 0 ? secureAccess.deliveryType : str2, (i2 & 64) != 0 ? secureAccess.amazonAccessExitElapsedTime : l2, (i2 & 128) != 0 ? secureAccess.sessionId : str3, (i2 & 256) != 0 ? secureAccess.isRetriable : bool, (i2 & 512) != 0 ? secureAccess.statusResponseErrorCode : str4);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final long getStartTime() {
                return this.startTime;
            }

            /* JADX INFO: renamed from: component10, reason: from getter */
            public final String getStatusResponseErrorCode() {
                return this.statusResponseErrorCode;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final AccessPointOperationData getOperationData() {
                return this.operationData;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getAmazonAccessIngressPoint() {
                return this.amazonAccessIngressPoint;
            }

            public final List<String> component4() {
                return this.sortedUniqueIds;
            }

            /* JADX INFO: renamed from: component5, reason: from getter */
            public final double getRetryCount() {
                return this.retryCount;
            }

            /* JADX INFO: renamed from: component6, reason: from getter */
            public final String getDeliveryType() {
                return this.deliveryType;
            }

            /* JADX INFO: renamed from: component7, reason: from getter */
            public final Long getAmazonAccessExitElapsedTime() {
                return this.amazonAccessExitElapsedTime;
            }

            /* JADX INFO: renamed from: component8, reason: from getter */
            public final String getSessionId() {
                return this.sessionId;
            }

            /* JADX INFO: renamed from: component9, reason: from getter */
            public final Boolean getIsRetriable() {
                return this.isRetriable;
            }

            public final SecureAccess copy(long startTime, AccessPointOperationData operationData, String amazonAccessIngressPoint, List<String> sortedUniqueIds, double retryCount, String deliveryType, Long amazonAccessExitElapsedTime, String sessionId, Boolean isRetriable, String statusResponseErrorCode) {
                Intrinsics.checkNotNullParameter(operationData, "operationData");
                Intrinsics.checkNotNullParameter(sortedUniqueIds, "sortedUniqueIds");
                Intrinsics.checkNotNullParameter(deliveryType, "deliveryType");
                return new SecureAccess(startTime, operationData, amazonAccessIngressPoint, sortedUniqueIds, retryCount, deliveryType, amazonAccessExitElapsedTime, sessionId, isRetriable, statusResponseErrorCode);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof SecureAccess)) {
                    return false;
                }
                SecureAccess secureAccess = (SecureAccess) other;
                return this.startTime == secureAccess.startTime && Intrinsics.areEqual(this.operationData, secureAccess.operationData) && Intrinsics.areEqual(this.amazonAccessIngressPoint, secureAccess.amazonAccessIngressPoint) && Intrinsics.areEqual(this.sortedUniqueIds, secureAccess.sortedUniqueIds) && Double.compare(this.retryCount, secureAccess.retryCount) == 0 && Intrinsics.areEqual(this.deliveryType, secureAccess.deliveryType) && Intrinsics.areEqual(this.amazonAccessExitElapsedTime, secureAccess.amazonAccessExitElapsedTime) && Intrinsics.areEqual(this.sessionId, secureAccess.sessionId) && Intrinsics.areEqual(this.isRetriable, secureAccess.isRetriable) && Intrinsics.areEqual(this.statusResponseErrorCode, secureAccess.statusResponseErrorCode);
            }

            @Override // com.amazon.nebulasdk.core.context.OperationContext.Unlock
            public Long getAmazonAccessExitElapsedTime() {
                return this.amazonAccessExitElapsedTime;
            }

            @Override // com.amazon.nebulasdk.core.context.OperationContext.Unlock
            public String getAmazonAccessIngressPoint() {
                return this.amazonAccessIngressPoint;
            }

            @Override // com.amazon.nebulasdk.core.context.OperationContext.Unlock
            public String getDeliveryType() {
                return this.deliveryType;
            }

            @Override // com.amazon.nebulasdk.core.context.OperationContext.Unlock
            public AccessPointOperationData getOperationData() {
                return this.operationData;
            }

            @Override // com.amazon.nebulasdk.core.context.OperationContext.Unlock
            public double getRetryCount() {
                return this.retryCount;
            }

            @Override // com.amazon.nebulasdk.core.context.OperationContext.Unlock
            public String getSessionId() {
                return this.sessionId;
            }

            @Override // com.amazon.nebulasdk.core.context.OperationContext.Unlock
            public List<String> getSortedUniqueIds() {
                return this.sortedUniqueIds;
            }

            @Override // com.amazon.nebulasdk.core.context.OperationContext.Unlock
            public long getStartTime() {
                return this.startTime;
            }

            @Override // com.amazon.nebulasdk.core.context.OperationContext.Unlock
            public String getStatusResponseErrorCode() {
                return this.statusResponseErrorCode;
            }

            public int hashCode() {
                int iHashCode = (this.operationData.hashCode() + (Long.hashCode(this.startTime) * 31)) * 31;
                String str = this.amazonAccessIngressPoint;
                int iM = c$$ExternalSyntheticOutline0.m(ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.retryCount, B$$ExternalSyntheticOutline0.m((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.sortedUniqueIds), 31), 31, this.deliveryType);
                Long l2 = this.amazonAccessExitElapsedTime;
                int iHashCode2 = (iM + (l2 == null ? 0 : l2.hashCode())) * 31;
                String str2 = this.sessionId;
                int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
                Boolean bool = this.isRetriable;
                int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
                String str3 = this.statusResponseErrorCode;
                return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
            }

            @Override // com.amazon.nebulasdk.core.context.OperationContext.Unlock
            /* JADX INFO: renamed from: isRetriable */
            public Boolean getIsRetriable() {
                return this.isRetriable;
            }

            public String toString() {
                long j2 = this.startTime;
                AccessPointOperationData accessPointOperationData = this.operationData;
                String str = this.amazonAccessIngressPoint;
                List<String> list = this.sortedUniqueIds;
                double d2 = this.retryCount;
                String str2 = this.deliveryType;
                Long l2 = this.amazonAccessExitElapsedTime;
                String str3 = this.sessionId;
                Boolean bool = this.isRetriable;
                String str4 = this.statusResponseErrorCode;
                StringBuilder sb = new StringBuilder("SecureAccess(startTime=");
                sb.append(j2);
                sb.append(", operationData=");
                sb.append(accessPointOperationData);
                sb.append(", amazonAccessIngressPoint=");
                sb.append(str);
                sb.append(", sortedUniqueIds=");
                sb.append(list);
                FtsTableInfo$$ExternalSyntheticOutline0.m(d2, ", retryCount=", ", deliveryType=", sb);
                sb.append(str2);
                sb.append(", amazonAccessExitElapsedTime=");
                sb.append(l2);
                sb.append(", sessionId=");
                DoubleList$$ExternalSyntheticOutline0.m(bool, str3, ", isRetriable=", ", statusResponseErrorCode=", sb);
                return G$$ExternalSyntheticOutline0.m(sb, str4, CrashDetailKeys.CLOSED_PARENTHESIS);
            }

            @Override // com.amazon.nebulasdk.core.context.OperationContext.WithRetriableBuilder
            public SecureAccess withRetriable(boolean isRetriable) {
                return copy$default(this, 0L, null, null, null, 0.0d, null, null, null, Boolean.valueOf(isRetriable), null, 767, null);
            }

            @Override // com.amazon.nebulasdk.core.context.OperationContext.WithSessionId
            public SecureAccess withSessionId(String sessionId) {
                Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                return copy$default(this, 0L, null, null, null, 0.0d, null, null, sessionId, null, null, 895, null);
            }

            @Override // com.amazon.nebulasdk.core.context.OperationContext.WithStatusResponseErrorCode
            public SecureAccess withStatusResponseErrorCode(String errorCode) {
                Intrinsics.checkNotNullParameter(errorCode, "errorCode");
                return copy$default(this, 0L, null, null, null, 0.0d, null, null, null, null, errorCode, FrameMetricsAggregator.EVERY_DURATION, null);
            }
        }

        /* JADX INFO: compiled from: OperationContext.kt */
        @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u00022\b\u0012\u0004\u0012\u00020\u00000\u0003BY\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\n\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\"\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\nH\u0016J\u0010\u0010#\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0007HÆ\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\t\u0010'\u001a\u00020\fHÆ\u0003J\t\u0010(\u001a\u00020\nHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0010\u0010*\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u0010\u001fJ\u000b\u0010+\u001a\u0004\u0018\u00010\nHÆ\u0003Jj\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010-J\u0014\u0010.\u001a\u00020\u00102\b\u0010/\u001a\u0004\u0018\u000100HÖ\u0083\u0004J\n\u00101\u001a\u000202HÖ\u0081\u0004J\n\u00103\u001a\u00020\nHÖ\u0081\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u000b\u001a\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\r\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0096\u0004¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\u000f\u0010\u001fR\u0016\u0010\u0011\u001a\u0004\u0018\u00010\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001d¨\u00064"}, d2 = {"Lcom/amazon/nebulasdk/core/context/OperationContext$Unlock$SecureDelivery;", "Lcom/amazon/nebulasdk/core/context/OperationContext$Unlock;", "Lcom/amazon/nebulasdk/core/context/OperationContext$WithRetriableBuilder;", "Lcom/amazon/nebulasdk/core/context/OperationContext$WithSessionId;", Extras.INSTANT_OFFER_START_TIME, "", "operationData", "Lcom/amazon/nebulasdk/operationmanagers/AccessPointOperationData;", "sortedUniqueIds", "", "", "retryCount", "", "deliveryType", "sessionId", "isRetriable", "", "statusResponseErrorCode", "<init>", "(JLcom/amazon/nebulasdk/operationmanagers/AccessPointOperationData;Ljava/util/List;DLjava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)V", "getStartTime", "()J", "getOperationData", "()Lcom/amazon/nebulasdk/operationmanagers/AccessPointOperationData;", "getSortedUniqueIds", "()Ljava/util/List;", "getRetryCount", "()D", "getDeliveryType", "()Ljava/lang/String;", "getSessionId", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getStatusResponseErrorCode", "withSessionId", "withRetriable", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(JLcom/amazon/nebulasdk/operationmanagers/AccessPointOperationData;Ljava/util/List;DLjava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)Lcom/amazon/nebulasdk/core/context/OperationContext$Unlock$SecureDelivery;", "equals", "other", "", "hashCode", "", "toString", "NebulaSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class SecureDelivery extends Unlock implements WithRetriableBuilder<SecureDelivery>, WithSessionId<SecureDelivery> {
            private final String deliveryType;
            private final Boolean isRetriable;
            private final AccessPointOperationData operationData;
            private final double retryCount;
            private final String sessionId;
            private final List<String> sortedUniqueIds;
            private final long startTime;
            private final String statusResponseErrorCode;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SecureDelivery(long j2, AccessPointOperationData operationData, List<String> sortedUniqueIds, double d2, String deliveryType, String str, Boolean bool, String str2) {
                super(null);
                Intrinsics.checkNotNullParameter(operationData, "operationData");
                Intrinsics.checkNotNullParameter(sortedUniqueIds, "sortedUniqueIds");
                Intrinsics.checkNotNullParameter(deliveryType, "deliveryType");
                this.startTime = j2;
                this.operationData = operationData;
                this.sortedUniqueIds = sortedUniqueIds;
                this.retryCount = d2;
                this.deliveryType = deliveryType;
                this.sessionId = str;
                this.isRetriable = bool;
                this.statusResponseErrorCode = str2;
            }

            public /* synthetic */ SecureDelivery(long j2, AccessPointOperationData accessPointOperationData, List list, double d2, String str, String str2, Boolean bool, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(j2, accessPointOperationData, list, d2, str, (i2 & 32) != 0 ? null : str2, (i2 & 64) != 0 ? null : bool, (i2 & 128) != 0 ? null : str3);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ SecureDelivery copy$default(SecureDelivery secureDelivery, long j2, AccessPointOperationData accessPointOperationData, List list, double d2, String str, String str2, Boolean bool, String str3, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    j2 = secureDelivery.startTime;
                }
                long j3 = j2;
                if ((i2 & 2) != 0) {
                    accessPointOperationData = secureDelivery.operationData;
                }
                AccessPointOperationData accessPointOperationData2 = accessPointOperationData;
                if ((i2 & 4) != 0) {
                    list = secureDelivery.sortedUniqueIds;
                }
                return secureDelivery.copy(j3, accessPointOperationData2, list, (i2 & 8) != 0 ? secureDelivery.retryCount : d2, (i2 & 16) != 0 ? secureDelivery.deliveryType : str, (i2 & 32) != 0 ? secureDelivery.sessionId : str2, (i2 & 64) != 0 ? secureDelivery.isRetriable : bool, (i2 & 128) != 0 ? secureDelivery.statusResponseErrorCode : str3);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final long getStartTime() {
                return this.startTime;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final AccessPointOperationData getOperationData() {
                return this.operationData;
            }

            public final List<String> component3() {
                return this.sortedUniqueIds;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final double getRetryCount() {
                return this.retryCount;
            }

            /* JADX INFO: renamed from: component5, reason: from getter */
            public final String getDeliveryType() {
                return this.deliveryType;
            }

            /* JADX INFO: renamed from: component6, reason: from getter */
            public final String getSessionId() {
                return this.sessionId;
            }

            /* JADX INFO: renamed from: component7, reason: from getter */
            public final Boolean getIsRetriable() {
                return this.isRetriable;
            }

            /* JADX INFO: renamed from: component8, reason: from getter */
            public final String getStatusResponseErrorCode() {
                return this.statusResponseErrorCode;
            }

            public final SecureDelivery copy(long startTime, AccessPointOperationData operationData, List<String> sortedUniqueIds, double retryCount, String deliveryType, String sessionId, Boolean isRetriable, String statusResponseErrorCode) {
                Intrinsics.checkNotNullParameter(operationData, "operationData");
                Intrinsics.checkNotNullParameter(sortedUniqueIds, "sortedUniqueIds");
                Intrinsics.checkNotNullParameter(deliveryType, "deliveryType");
                return new SecureDelivery(startTime, operationData, sortedUniqueIds, retryCount, deliveryType, sessionId, isRetriable, statusResponseErrorCode);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof SecureDelivery)) {
                    return false;
                }
                SecureDelivery secureDelivery = (SecureDelivery) other;
                return this.startTime == secureDelivery.startTime && Intrinsics.areEqual(this.operationData, secureDelivery.operationData) && Intrinsics.areEqual(this.sortedUniqueIds, secureDelivery.sortedUniqueIds) && Double.compare(this.retryCount, secureDelivery.retryCount) == 0 && Intrinsics.areEqual(this.deliveryType, secureDelivery.deliveryType) && Intrinsics.areEqual(this.sessionId, secureDelivery.sessionId) && Intrinsics.areEqual(this.isRetriable, secureDelivery.isRetriable) && Intrinsics.areEqual(this.statusResponseErrorCode, secureDelivery.statusResponseErrorCode);
            }

            @Override // com.amazon.nebulasdk.core.context.OperationContext.Unlock
            public String getDeliveryType() {
                return this.deliveryType;
            }

            @Override // com.amazon.nebulasdk.core.context.OperationContext.Unlock
            public AccessPointOperationData getOperationData() {
                return this.operationData;
            }

            @Override // com.amazon.nebulasdk.core.context.OperationContext.Unlock
            public double getRetryCount() {
                return this.retryCount;
            }

            @Override // com.amazon.nebulasdk.core.context.OperationContext.Unlock
            public String getSessionId() {
                return this.sessionId;
            }

            @Override // com.amazon.nebulasdk.core.context.OperationContext.Unlock
            public List<String> getSortedUniqueIds() {
                return this.sortedUniqueIds;
            }

            @Override // com.amazon.nebulasdk.core.context.OperationContext.Unlock
            public long getStartTime() {
                return this.startTime;
            }

            @Override // com.amazon.nebulasdk.core.context.OperationContext.Unlock
            public String getStatusResponseErrorCode() {
                return this.statusResponseErrorCode;
            }

            public int hashCode() {
                int iM = c$$ExternalSyntheticOutline0.m(ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.retryCount, B$$ExternalSyntheticOutline0.m((this.operationData.hashCode() + (Long.hashCode(this.startTime) * 31)) * 31, 31, this.sortedUniqueIds), 31), 31, this.deliveryType);
                String str = this.sessionId;
                int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
                Boolean bool = this.isRetriable;
                int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
                String str2 = this.statusResponseErrorCode;
                return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
            }

            @Override // com.amazon.nebulasdk.core.context.OperationContext.Unlock
            /* JADX INFO: renamed from: isRetriable */
            public Boolean getIsRetriable() {
                return this.isRetriable;
            }

            public String toString() {
                long j2 = this.startTime;
                AccessPointOperationData accessPointOperationData = this.operationData;
                List<String> list = this.sortedUniqueIds;
                double d2 = this.retryCount;
                String str = this.deliveryType;
                String str2 = this.sessionId;
                Boolean bool = this.isRetriable;
                String str3 = this.statusResponseErrorCode;
                StringBuilder sb = new StringBuilder("SecureDelivery(startTime=");
                sb.append(j2);
                sb.append(", operationData=");
                sb.append(accessPointOperationData);
                sb.append(", sortedUniqueIds=");
                sb.append(list);
                sb.append(", retryCount=");
                ExitToAppKt$$ExternalSyntheticOutline0.m(d2, ", deliveryType=", str, sb);
                sb.append(", sessionId=");
                sb.append(str2);
                sb.append(", isRetriable=");
                sb.append(bool);
                return MetricSchema$$ExternalSyntheticOutline1.m(sb, ", statusResponseErrorCode=", str3, CrashDetailKeys.CLOSED_PARENTHESIS);
            }

            @Override // com.amazon.nebulasdk.core.context.OperationContext.WithRetriableBuilder
            public SecureDelivery withRetriable(boolean isRetriable) {
                return copy$default(this, 0L, null, null, 0.0d, null, null, Boolean.valueOf(isRetriable), null, 191, null);
            }

            @Override // com.amazon.nebulasdk.core.context.OperationContext.WithSessionId
            public SecureDelivery withSessionId(String sessionId) {
                Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                return copy$default(this, 0L, null, null, 0.0d, null, sessionId, null, null, PassportService.DEFAULT_MAX_BLOCKSIZE, null);
            }
        }

        private Unlock() {
            super(null);
        }

        public /* synthetic */ Unlock(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Long getAmazonAccessExitElapsedTime() {
            return this.amazonAccessExitElapsedTime;
        }

        public String getAmazonAccessIngressPoint() {
            return this.amazonAccessIngressPoint;
        }

        public abstract String getDeliveryType();

        public abstract AccessPointOperationData getOperationData();

        public abstract double getRetryCount();

        public String getSessionId() {
            return this.sessionId;
        }

        public abstract List<String> getSortedUniqueIds();

        public abstract long getStartTime();

        public String getStatusResponseErrorCode() {
            return this.statusResponseErrorCode;
        }

        /* JADX INFO: renamed from: isRetriable, reason: from getter */
        public Boolean getIsRetriable() {
            return this.isRetriable;
        }
    }

    /* JADX INFO: compiled from: OperationContext.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003J\u0015\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00020\u0006H&¢\u0006\u0002\u0010\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/nebulasdk/core/context/OperationContext$WithRetriableBuilder;", "OPERATION_CONTEXT", "Lcom/amazon/nebulasdk/core/context/OperationContext;", "", "withRetriable", "isRetriable", "", "(Z)Lcom/amazon/nebulasdk/core/context/OperationContext;", "NebulaSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface WithRetriableBuilder<OPERATION_CONTEXT extends OperationContext> {
        OPERATION_CONTEXT withRetriable(boolean isRetriable);
    }

    /* JADX INFO: compiled from: OperationContext.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003J\u0015\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00020\u0006H&¢\u0006\u0002\u0010\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/nebulasdk/core/context/OperationContext$WithSessionId;", "OPERATION_CONTEXT", "Lcom/amazon/nebulasdk/core/context/OperationContext;", "", "withSessionId", "sessionId", "", "(Ljava/lang/String;)Lcom/amazon/nebulasdk/core/context/OperationContext;", "NebulaSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface WithSessionId<OPERATION_CONTEXT extends OperationContext> {
        OPERATION_CONTEXT withSessionId(String sessionId);
    }

    /* JADX INFO: compiled from: OperationContext.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003J\u0015\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00020\u0006H&¢\u0006\u0002\u0010\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/nebulasdk/core/context/OperationContext$WithStatusResponseErrorCode;", "OPERATION_CONTEXT", "Lcom/amazon/nebulasdk/core/context/OperationContext;", "", "withStatusResponseErrorCode", "errorCode", "", "(Ljava/lang/String;)Lcom/amazon/nebulasdk/core/context/OperationContext;", "NebulaSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface WithStatusResponseErrorCode<OPERATION_CONTEXT extends OperationContext> {
        OPERATION_CONTEXT withStatusResponseErrorCode(String errorCode);
    }

    private OperationContext() {
    }

    public /* synthetic */ OperationContext(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
