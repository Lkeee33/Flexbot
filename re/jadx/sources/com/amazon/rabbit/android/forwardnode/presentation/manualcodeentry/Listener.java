package com.amazon.rabbit.android.forwardnode.presentation.manualcodeentry;

import com.amazon.rabbit.android.presentation.validatemanualcodeentry.ValidateManualCodeEntryBuilder;
import com.amazon.rabbit.android.presentation.validatemanualcodeentry.ValidateManualCodeEntryContract;
import com.amazon.rabbit.platform.tasks.TaskListener;
import kotlin.Metadata;

/* JADX INFO: compiled from: ManualCodeEntryTaskHandlerInteractor.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/forwardnode/presentation/manualcodeentry/Listener;", "", "addChild", "", "childContract", "Lcom/amazon/rabbit/android/presentation/validatemanualcodeentry/ValidateManualCodeEntryContract;", "listener", "Lcom/amazon/rabbit/android/presentation/validatemanualcodeentry/ValidateManualCodeEntryBuilder$ValidateManualCodeEntryListener;", "taskListener", "Lcom/amazon/rabbit/platform/tasks/TaskListener;", "RabbitForwardNode-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface Listener {
    void addChild(ValidateManualCodeEntryContract childContract, ValidateManualCodeEntryBuilder.ValidateManualCodeEntryListener listener, TaskListener taskListener);
}
