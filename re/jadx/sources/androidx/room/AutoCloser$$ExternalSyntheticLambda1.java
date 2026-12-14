package androidx.room;

import com.amazon.flex.rabbit.sentinel.blockingV1.SentinelBlockingV1Interactor;
import com.amazon.rabbit.android.communication.brics.conversationcoordinator.ConversationCoordinatorRouter;
import com.withpersona.sdk2.inquiry.selfie.view.OldSelfieOverlayView;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class AutoCloser$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ AutoCloser$$ExternalSyntheticLambda1(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                AutoCloser.autoCloser$lambda$3((AutoCloser) obj);
                break;
            case 1:
                ((SentinelBlockingV1Interactor) obj).presentRejectedMessage();
                break;
            case 2:
                ConversationCoordinatorRouter.detachSelectConversation$lambda$0((ConversationCoordinatorRouter) obj);
                break;
            default:
                OldSelfieOverlayView.playBlinkAnimation$lambda$19$lambda$18((Function0) obj);
                break;
        }
    }
}
