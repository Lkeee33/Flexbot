package com.amazon.rabbit.android.dvic.presentation.loadingscreen.taskhandler;

import android.os.Bundle;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.dvic.business.SessionProvider;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.brics.Interactor;
import com.amazon.rabbit.platform.tasks.TaskListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LoadingScreenTaskHandler.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0014B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u00020\u000bX\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/loadingscreen/taskhandler/LoadingScreenTaskHandlerInteractor;", "Lcom/amazon/rabbit/brics/Interactor;", "loadingScreenContract", "Lcom/amazon/rabbit/android/dvic/presentation/loadingscreen/taskhandler/LoadingScreenContract;", "taskListener", "Lcom/amazon/rabbit/platform/tasks/TaskListener;", "sessionProvider", "Lcom/amazon/rabbit/android/dvic/business/SessionProvider;", "<init>", "(Lcom/amazon/rabbit/android/dvic/presentation/loadingscreen/taskhandler/LoadingScreenContract;Lcom/amazon/rabbit/platform/tasks/TaskListener;Lcom/amazon/rabbit/android/dvic/business/SessionProvider;)V", "listener", "Lcom/amazon/rabbit/android/dvic/presentation/loadingscreen/taskhandler/LoadingScreenTaskHandlerInteractor$Listener;", "getListener$RabbitDriverToVehicle_Android_release", "()Lcom/amazon/rabbit/android/dvic/presentation/loadingscreen/taskhandler/LoadingScreenTaskHandlerInteractor$Listener;", "setListener$RabbitDriverToVehicle_Android_release", "(Lcom/amazon/rabbit/android/dvic/presentation/loadingscreen/taskhandler/LoadingScreenTaskHandlerInteractor$Listener;)V", "onAttach", "", "savedState", "Landroid/os/Bundle;", "Listener", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LoadingScreenTaskHandlerInteractor extends Interactor {
    public static final int $stable = 8;
    public Listener listener;
    private final LoadingScreenContract loadingScreenContract;
    private final SessionProvider sessionProvider;
    private final TaskListener taskListener;

    /* JADX INFO: compiled from: LoadingScreenTaskHandler.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/loadingscreen/taskhandler/LoadingScreenTaskHandlerInteractor$Listener;", "", "addChild", "", "loadingScreenContract", "Lcom/amazon/rabbit/android/dvic/presentation/loadingscreen/taskhandler/LoadingScreenContract;", "taskListener", "Lcom/amazon/rabbit/platform/tasks/TaskListener;", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Listener {
        void addChild(LoadingScreenContract loadingScreenContract, TaskListener taskListener);
    }

    public LoadingScreenTaskHandlerInteractor(LoadingScreenContract loadingScreenContract, TaskListener taskListener, SessionProvider sessionProvider) {
        Intrinsics.checkNotNullParameter(loadingScreenContract, "loadingScreenContract");
        Intrinsics.checkNotNullParameter(taskListener, "taskListener");
        Intrinsics.checkNotNullParameter(sessionProvider, "sessionProvider");
        this.loadingScreenContract = loadingScreenContract;
        this.taskListener = taskListener;
        this.sessionProvider = sessionProvider;
    }

    public final Listener getListener$RabbitDriverToVehicle_Android_release() {
        Listener listener = this.listener;
        if (listener != null) {
            return listener;
        }
        Intrinsics.throwUninitializedPropertyAccessException("listener");
        return null;
    }

    @Override // com.amazon.rabbit.brics.Interactor
    public void onAttach(Bundle savedState) {
        super.onAttach(savedState);
        try {
            getListener$RabbitDriverToVehicle_Android_release().addChild(this.loadingScreenContract, new TaskListener() { // from class: com.amazon.rabbit.android.dvic.presentation.loadingscreen.taskhandler.LoadingScreenTaskHandlerInteractor$onAttach$childTaskListener$1

                /* JADX INFO: compiled from: LoadingScreenTaskHandler.kt */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                public static final /* synthetic */ class WhenMappings {
                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                    static {
                        int[] iArr = new int[NetworkCheckStatus.values().length];
                        try {
                            iArr[NetworkCheckStatus.SUCCEED.ordinal()] = 1;
                        } catch (NoSuchFieldError unused) {
                        }
                        try {
                            iArr[NetworkCheckStatus.NETWORK_OUTAGE.ordinal()] = 2;
                        } catch (NoSuchFieldError unused2) {
                        }
                        $EnumSwitchMapping$0 = iArr;
                    }
                }

                @Override // com.amazon.rabbit.platform.tasks.TaskListener
                public void onCompletion(Object value) {
                    String strTransporterSessionIdSynchronized;
                    LoadingScreenPassBackResult loadingScreenPassBackResult;
                    Intrinsics.checkNotNullParameter(value, "value");
                    try {
                        strTransporterSessionIdSynchronized = this.this$0.sessionProvider.transporterSessionIdSynchronized();
                    } catch (Exception e2) {
                        RLog.e("", "DVIC Loading Screen: Failed to get transporter session", e2);
                        strTransporterSessionIdSynchronized = "";
                    }
                    NetworkCheckStatus networkCheckStatus = value instanceof NetworkCheckStatus ? (NetworkCheckStatus) value : null;
                    int i2 = networkCheckStatus == null ? -1 : WhenMappings.$EnumSwitchMapping$0[networkCheckStatus.ordinal()];
                    if (i2 == 1 || i2 == 2) {
                        LoadingScreenPassBackResult loadingScreenPassBackResult2 = new LoadingScreenPassBackResult(new LoadingScreenTaskResult(((NetworkCheckStatus) value).name(), strTransporterSessionIdSynchronized));
                        loadingScreenPassBackResult = loadingScreenPassBackResult2;
                    } else {
                        loadingScreenPassBackResult = new LoadingScreenPassBackResult(new LoadingScreenTaskResult("UNKNOWN", strTransporterSessionIdSynchronized));
                    }
                    this.this$0.taskListener.onCompletion(loadingScreenPassBackResult);
                }

                @Override // com.amazon.rabbit.platform.tasks.TaskListener
                public void onFailure(Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    this.this$0.taskListener.onFailure(throwable);
                }
            });
        } catch (Exception e2) {
            this.taskListener.onFailure(e2);
        }
    }

    public final void setListener$RabbitDriverToVehicle_Android_release(Listener listener) {
        Intrinsics.checkNotNullParameter(listener, "<set-?>");
        this.listener = listener;
    }
}
