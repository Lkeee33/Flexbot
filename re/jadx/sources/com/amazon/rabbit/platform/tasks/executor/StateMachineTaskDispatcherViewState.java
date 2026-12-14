package com.amazon.rabbit.platform.tasks.executor;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.facebook.react.uimanager.ViewProps;
import com.google.firebase.FirebaseCommonRegistrar$$ExternalSyntheticLambda0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: StateMachineTaskDispatcherRouter.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/platform/tasks/executor/StateMachineTaskDispatcherViewState;", "", "<init>", "()V", "ShowProgress", "Lcom/amazon/rabbit/platform/tasks/executor/StateMachineTaskDispatcherViewState$ShowProgress;", "RabbitPlatformInternal-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class StateMachineTaskDispatcherViewState {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: StateMachineTaskDispatcherRouter.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/platform/tasks/executor/StateMachineTaskDispatcherViewState$ShowProgress;", "Lcom/amazon/rabbit/platform/tasks/executor/StateMachineTaskDispatcherViewState;", ViewProps.VISIBLE, "", "<init>", "(Z)V", "getVisible", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "RabbitPlatformInternal-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ShowProgress extends StateMachineTaskDispatcherViewState {
        public static final int $stable = 0;
        private final boolean visible;

        public ShowProgress(boolean z2) {
            super(null);
            this.visible = z2;
        }

        public static /* synthetic */ ShowProgress copy$default(ShowProgress showProgress, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = showProgress.visible;
            }
            return showProgress.copy(z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getVisible() {
            return this.visible;
        }

        public final ShowProgress copy(boolean visible) {
            return new ShowProgress(visible);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShowProgress) && this.visible == ((ShowProgress) other).visible;
        }

        public final boolean getVisible() {
            return this.visible;
        }

        public int hashCode() {
            return Boolean.hashCode(this.visible);
        }

        public String toString() {
            return FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m("ShowProgress(visible=", CrashDetailKeys.CLOSED_PARENTHESIS, this.visible);
        }
    }

    private StateMachineTaskDispatcherViewState() {
    }

    public /* synthetic */ StateMachineTaskDispatcherViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
