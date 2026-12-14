package com.amazon.rabbit.android.accesspoints.business.elockers.openslot;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.presentgenericcontent.PresentGenericContentContract;
import com.amazon.rabbit.platform.tasks.TaskListener;
import com.facebook.common.util.UriUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OpenELockerSlotInteractor.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/business/elockers/openslot/OpenELockerSlotCommand;", "", "<init>", "()V", "UpdateChild", "Complete", "Lcom/amazon/rabbit/android/accesspoints/business/elockers/openslot/OpenELockerSlotCommand$Complete;", "Lcom/amazon/rabbit/android/accesspoints/business/elockers/openslot/OpenELockerSlotCommand$UpdateChild;", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class OpenELockerSlotCommand {

    /* JADX INFO: compiled from: OpenELockerSlotInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/business/elockers/openslot/OpenELockerSlotCommand$Complete;", "Lcom/amazon/rabbit/android/accesspoints/business/elockers/openslot/OpenELockerSlotCommand;", "result", "Lcom/amazon/rabbit/android/accesspoints/business/elockers/openslot/OpenELockerSlotResult;", "<init>", "(Lcom/amazon/rabbit/android/accesspoints/business/elockers/openslot/OpenELockerSlotResult;)V", "getResult$RabbitAndroidAccessPoints_release", "()Lcom/amazon/rabbit/android/accesspoints/business/elockers/openslot/OpenELockerSlotResult;", "component1", "component1$RabbitAndroidAccessPoints_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Complete extends OpenELockerSlotCommand {
        private final OpenELockerSlotResult result;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Complete(OpenELockerSlotResult result) {
            super(null);
            Intrinsics.checkNotNullParameter(result, "result");
            this.result = result;
        }

        public static /* synthetic */ Complete copy$default(Complete complete, OpenELockerSlotResult openELockerSlotResult, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                openELockerSlotResult = complete.result;
            }
            return complete.copy(openELockerSlotResult);
        }

        /* JADX INFO: renamed from: component1$RabbitAndroidAccessPoints_release, reason: from getter */
        public final OpenELockerSlotResult getResult() {
            return this.result;
        }

        public final Complete copy(OpenELockerSlotResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            return new Complete(result);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Complete) && Intrinsics.areEqual(this.result, ((Complete) other).result);
        }

        public final OpenELockerSlotResult getResult$RabbitAndroidAccessPoints_release() {
            return this.result;
        }

        public int hashCode() {
            return this.result.hashCode();
        }

        public String toString() {
            return "Complete(result=" + this.result + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: OpenELockerSlotInteractor.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\rJ\u000e\u0010\u000e\u001a\u00020\u0005HÀ\u0003¢\u0006\u0002\b\u000fJ\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/business/elockers/openslot/OpenELockerSlotCommand$UpdateChild;", "Lcom/amazon/rabbit/android/accesspoints/business/elockers/openslot/OpenELockerSlotCommand;", UriUtil.LOCAL_RESOURCE_SCHEME, "Lcom/amazon/rabbit/android/presentation/presentgenericcontent/PresentGenericContentContract;", "listener", "Lcom/amazon/rabbit/platform/tasks/TaskListener;", "<init>", "(Lcom/amazon/rabbit/android/presentation/presentgenericcontent/PresentGenericContentContract;Lcom/amazon/rabbit/platform/tasks/TaskListener;)V", "getRes$RabbitAndroidAccessPoints_release", "()Lcom/amazon/rabbit/android/presentation/presentgenericcontent/PresentGenericContentContract;", "getListener$RabbitAndroidAccessPoints_release", "()Lcom/amazon/rabbit/platform/tasks/TaskListener;", "component1", "component1$RabbitAndroidAccessPoints_release", "component2", "component2$RabbitAndroidAccessPoints_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class UpdateChild extends OpenELockerSlotCommand {
        private final TaskListener listener;
        private final PresentGenericContentContract res;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdateChild(PresentGenericContentContract res, TaskListener listener) {
            super(null);
            Intrinsics.checkNotNullParameter(res, "res");
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.res = res;
            this.listener = listener;
        }

        public static /* synthetic */ UpdateChild copy$default(UpdateChild updateChild, PresentGenericContentContract presentGenericContentContract, TaskListener taskListener, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                presentGenericContentContract = updateChild.res;
            }
            if ((i2 & 2) != 0) {
                taskListener = updateChild.listener;
            }
            return updateChild.copy(presentGenericContentContract, taskListener);
        }

        /* JADX INFO: renamed from: component1$RabbitAndroidAccessPoints_release, reason: from getter */
        public final PresentGenericContentContract getRes() {
            return this.res;
        }

        /* JADX INFO: renamed from: component2$RabbitAndroidAccessPoints_release, reason: from getter */
        public final TaskListener getListener() {
            return this.listener;
        }

        public final UpdateChild copy(PresentGenericContentContract res, TaskListener listener) {
            Intrinsics.checkNotNullParameter(res, "res");
            Intrinsics.checkNotNullParameter(listener, "listener");
            return new UpdateChild(res, listener);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UpdateChild)) {
                return false;
            }
            UpdateChild updateChild = (UpdateChild) other;
            return Intrinsics.areEqual(this.res, updateChild.res) && Intrinsics.areEqual(this.listener, updateChild.listener);
        }

        public final TaskListener getListener$RabbitAndroidAccessPoints_release() {
            return this.listener;
        }

        public final PresentGenericContentContract getRes$RabbitAndroidAccessPoints_release() {
            return this.res;
        }

        public int hashCode() {
            return this.listener.hashCode() + (this.res.hashCode() * 31);
        }

        public String toString() {
            return "UpdateChild(res=" + this.res + ", listener=" + this.listener + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private OpenELockerSlotCommand() {
    }

    public /* synthetic */ OpenELockerSlotCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
