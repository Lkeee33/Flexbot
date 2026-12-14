package androidx.room;

import com.amazon.rabbit.android.communication.brics.conversationcoordinator.ConversationCoordinatorRouter;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class InvalidationTracker$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ InvalidationTracker$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((InvalidationTracker) obj).onAutoCloseCallback();
                break;
            default:
                ConversationCoordinatorRouter.detachChat$lambda$0((ConversationCoordinatorRouter) obj);
                break;
        }
    }
}
