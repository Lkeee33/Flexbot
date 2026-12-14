package com.facebook.react;

import android.app.Activity;
import com.amazon.rabbit.android.returntostation.ReturnsStateMachineCompletionManagerImpl;
import com.facebook.react.jstasks.HeadlessJsTaskConfig;
import com.facebook.react.jstasks.HeadlessJsTaskContext;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class HeadlessJsTaskService$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;
    public final /* synthetic */ Object f$2;

    public /* synthetic */ HeadlessJsTaskService$$ExternalSyntheticLambda0(Object obj, Object obj2, int i2, Object obj3) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
        this.f$2 = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                HeadlessJsTaskService.invokeStartTask$lambda$0((HeadlessJsTaskContext) this.f$0, (HeadlessJsTaskConfig) this.f$1, (HeadlessJsTaskService) this.f$2);
                break;
            default:
                ReturnsStateMachineCompletionManagerImpl.tryAutoSegueToADOLStop$lambda$1((ReturnsStateMachineCompletionManagerImpl) this.f$0, (Activity) this.f$1, (String) this.f$2);
                break;
        }
    }
}
