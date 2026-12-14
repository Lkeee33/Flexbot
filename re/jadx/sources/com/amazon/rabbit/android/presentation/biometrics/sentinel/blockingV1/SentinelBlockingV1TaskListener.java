package com.amazon.rabbit.android.presentation.biometrics.sentinel.blockingV1;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.platform.tasks.TaskListener;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SentinelBlockingV1Interactor.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\f\b\u0001\u0018\u00002\u00020\u0001:\u0001\u0012BK\u0012\u001a\u0010\u0006\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u001a\u0010\b\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\rJ\u0017\u0010\b\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\u000fR(\u0010\u0006\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0010R(\u0010\b\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0010R\u0016\u0010\t\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/presentation/biometrics/sentinel/blockingV1/SentinelBlockingV1TaskListener;", "Lcom/amazon/rabbit/platform/tasks/TaskListener;", "Lkotlin/Function2;", "Lcom/amazon/rabbit/android/presentation/biometrics/sentinel/blockingV1/SentinelBlockingV1TaskListener$SentinelBlockingV1Task;", "", "", "onCompletion", "", "onFailure", "task", "<init>", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lcom/amazon/rabbit/android/presentation/biometrics/sentinel/blockingV1/SentinelBlockingV1TaskListener$SentinelBlockingV1Task;)V", "value", "(Ljava/lang/Object;)V", "throwable", "(Ljava/lang/Throwable;)V", "Lkotlin/jvm/functions/Function2;", "Lcom/amazon/rabbit/android/presentation/biometrics/sentinel/blockingV1/SentinelBlockingV1TaskListener$SentinelBlockingV1Task;", "SentinelBlockingV1Task", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SentinelBlockingV1TaskListener implements TaskListener {
    public static final int $stable = 0;
    private final Function2<SentinelBlockingV1Task, Object, Unit> onCompletion;
    private final Function2<SentinelBlockingV1Task, Throwable, Unit> onFailure;
    private final SentinelBlockingV1Task task;

    /* JADX INFO: compiled from: SentinelBlockingV1Interactor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/android/presentation/biometrics/sentinel/blockingV1/SentinelBlockingV1TaskListener$SentinelBlockingV1Task;", "", "<init>", "(Ljava/lang/String;I)V", "SENTINEL", "SELFIE_UPLOAD", "REJECTED_MSG_GSF", "REJECTED_MSG_NON_GSF", "RETRY_DIALOG", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum SentinelBlockingV1Task {
        SENTINEL,
        SELFIE_UPLOAD,
        REJECTED_MSG_GSF,
        REJECTED_MSG_NON_GSF,
        RETRY_DIALOG;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<SentinelBlockingV1Task> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SentinelBlockingV1TaskListener(Function2<? super SentinelBlockingV1Task, Object, Unit> onCompletion, Function2<? super SentinelBlockingV1Task, ? super Throwable, Unit> onFailure, SentinelBlockingV1Task sentinelBlockingV1Task) {
        Intrinsics.checkNotNullParameter(onCompletion, "onCompletion");
        Intrinsics.checkNotNullParameter(onFailure, "onFailure");
        this.onCompletion = onCompletion;
        this.onFailure = onFailure;
        this.task = sentinelBlockingV1Task;
    }

    public /* synthetic */ SentinelBlockingV1TaskListener(Function2 function2, Function2 function3, SentinelBlockingV1Task sentinelBlockingV1Task, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(function2, function3, (i2 & 4) != 0 ? null : sentinelBlockingV1Task);
    }

    @Override // com.amazon.rabbit.platform.tasks.TaskListener
    public void onCompletion(Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.onCompletion.invoke(this.task, value);
    }

    @Override // com.amazon.rabbit.platform.tasks.TaskListener
    public void onFailure(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        this.onFailure.invoke(this.task, throwable);
    }
}
