package com.amazon.rabbit.android.accesspoints.business.elockers.exitsession;

import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.platform.tasks.TaskListener;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExitELockerSessionInteractor.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/business/elockers/exitsession/ExitELockerSessionCommand;", "", "<init>", "()V", "RecordItineraryUpdate", "Complete", "Lcom/amazon/rabbit/android/accesspoints/business/elockers/exitsession/ExitELockerSessionCommand$Complete;", "Lcom/amazon/rabbit/android/accesspoints/business/elockers/exitsession/ExitELockerSessionCommand$RecordItineraryUpdate;", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ExitELockerSessionCommand {

    /* JADX INFO: compiled from: ExitELockerSessionInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/business/elockers/exitsession/ExitELockerSessionCommand$Complete;", "Lcom/amazon/rabbit/android/accesspoints/business/elockers/exitsession/ExitELockerSessionCommand;", "result", "Lcom/amazon/rabbit/android/accesspoints/business/elockers/exitsession/ExitELockerSessionResult;", "<init>", "(Lcom/amazon/rabbit/android/accesspoints/business/elockers/exitsession/ExitELockerSessionResult;)V", "getResult$RabbitAndroidAccessPoints_release", "()Lcom/amazon/rabbit/android/accesspoints/business/elockers/exitsession/ExitELockerSessionResult;", "component1", "component1$RabbitAndroidAccessPoints_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Complete extends ExitELockerSessionCommand {
        private final ExitELockerSessionResult result;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Complete(ExitELockerSessionResult result) {
            super(null);
            Intrinsics.checkNotNullParameter(result, "result");
            this.result = result;
        }

        public static /* synthetic */ Complete copy$default(Complete complete, ExitELockerSessionResult exitELockerSessionResult, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                exitELockerSessionResult = complete.result;
            }
            return complete.copy(exitELockerSessionResult);
        }

        /* JADX INFO: renamed from: component1$RabbitAndroidAccessPoints_release, reason: from getter */
        public final ExitELockerSessionResult getResult() {
            return this.result;
        }

        public final Complete copy(ExitELockerSessionResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            return new Complete(result);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Complete) && Intrinsics.areEqual(this.result, ((Complete) other).result);
        }

        public final ExitELockerSessionResult getResult$RabbitAndroidAccessPoints_release() {
            return this.result;
        }

        public int hashCode() {
            return this.result.hashCode();
        }

        public String toString() {
            return "Complete(result=" + this.result + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ExitELockerSessionInteractor.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/business/elockers/exitsession/ExitELockerSessionCommand$RecordItineraryUpdate;", "Lcom/amazon/rabbit/android/accesspoints/business/elockers/exitsession/ExitELockerSessionCommand;", "stopId", "", "metadata", "taskListener", "Lcom/amazon/rabbit/platform/tasks/TaskListener;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/platform/tasks/TaskListener;)V", "getStopId", "()Ljava/lang/String;", "getMetadata", "getTaskListener", "()Lcom/amazon/rabbit/platform/tasks/TaskListener;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class RecordItineraryUpdate extends ExitELockerSessionCommand {
        private final String metadata;
        private final String stopId;
        private final TaskListener taskListener;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RecordItineraryUpdate(String stopId, String metadata, TaskListener taskListener) {
            super(null);
            Intrinsics.checkNotNullParameter(stopId, "stopId");
            Intrinsics.checkNotNullParameter(metadata, "metadata");
            Intrinsics.checkNotNullParameter(taskListener, "taskListener");
            this.stopId = stopId;
            this.metadata = metadata;
            this.taskListener = taskListener;
        }

        public static /* synthetic */ RecordItineraryUpdate copy$default(RecordItineraryUpdate recordItineraryUpdate, String str, String str2, TaskListener taskListener, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = recordItineraryUpdate.stopId;
            }
            if ((i2 & 2) != 0) {
                str2 = recordItineraryUpdate.metadata;
            }
            if ((i2 & 4) != 0) {
                taskListener = recordItineraryUpdate.taskListener;
            }
            return recordItineraryUpdate.copy(str, str2, taskListener);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStopId() {
            return this.stopId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMetadata() {
            return this.metadata;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final TaskListener getTaskListener() {
            return this.taskListener;
        }

        public final RecordItineraryUpdate copy(String stopId, String metadata, TaskListener taskListener) {
            Intrinsics.checkNotNullParameter(stopId, "stopId");
            Intrinsics.checkNotNullParameter(metadata, "metadata");
            Intrinsics.checkNotNullParameter(taskListener, "taskListener");
            return new RecordItineraryUpdate(stopId, metadata, taskListener);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RecordItineraryUpdate)) {
                return false;
            }
            RecordItineraryUpdate recordItineraryUpdate = (RecordItineraryUpdate) other;
            return Intrinsics.areEqual(this.stopId, recordItineraryUpdate.stopId) && Intrinsics.areEqual(this.metadata, recordItineraryUpdate.metadata) && Intrinsics.areEqual(this.taskListener, recordItineraryUpdate.taskListener);
        }

        public final String getMetadata() {
            return this.metadata;
        }

        public final String getStopId() {
            return this.stopId;
        }

        public final TaskListener getTaskListener() {
            return this.taskListener;
        }

        public int hashCode() {
            return this.taskListener.hashCode() + c$$ExternalSyntheticOutline0.m(this.stopId.hashCode() * 31, 31, this.metadata);
        }

        public String toString() {
            String str = this.stopId;
            String str2 = this.metadata;
            TaskListener taskListener = this.taskListener;
            StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("RecordItineraryUpdate(stopId=", str, ", metadata=", str2, ", taskListener=");
            sbM.append(taskListener);
            sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
            return sbM.toString();
        }
    }

    private ExitELockerSessionCommand() {
    }

    public /* synthetic */ ExitELockerSessionCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
