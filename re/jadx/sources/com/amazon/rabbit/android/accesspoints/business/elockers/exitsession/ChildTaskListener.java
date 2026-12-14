package com.amazon.rabbit.android.accesspoints.business.elockers.exitsession;

import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.platform.tasks.TaskListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExitELockerSessionRouter.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/business/elockers/exitsession/ChildTaskListener;", "Lcom/amazon/rabbit/platform/tasks/TaskListener;", "parentTaskListener", "<init>", "(Lcom/amazon/rabbit/platform/tasks/TaskListener;)V", "onCompletion", "", "value", "", "onFailure", "throwable", "", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ChildTaskListener implements TaskListener {
    private final TaskListener parentTaskListener;

    public ChildTaskListener(TaskListener parentTaskListener) {
        Intrinsics.checkNotNullParameter(parentTaskListener, "parentTaskListener");
        this.parentTaskListener = parentTaskListener;
    }

    @Override // com.amazon.rabbit.platform.tasks.TaskListener
    public void onCompletion(Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
        RLog.e("ChildTaskListener", "No completion value expected from any children, found value: " + value, (Throwable) null);
    }

    @Override // com.amazon.rabbit.platform.tasks.TaskListener
    public void onFailure(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        this.parentTaskListener.onFailure(throwable);
    }
}
