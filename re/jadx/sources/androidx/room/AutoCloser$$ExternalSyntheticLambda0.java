package androidx.room;

import com.amazon.rabbit.android.communication.brics.conversationcoordinator.ConversationCoordinatorRouter;
import com.amazon.rabbit.android.stopdetail.PresentStopDetailView;
import com.scandit.datacapture.core.internal.module.ui.hint.z;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class AutoCloser$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ AutoCloser$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                AutoCloser.executeAutoCloser$lambda$0((AutoCloser) obj);
                break;
            case 1:
                ConversationCoordinatorRouter.detachSelectMessage$lambda$0((ConversationCoordinatorRouter) obj);
                break;
            case 2:
                PresentStopDetailView.handleScrollStopDetection$lambda$1((PresentStopDetailView) obj);
                break;
            default:
                z.a((z) obj);
                break;
        }
    }
}
