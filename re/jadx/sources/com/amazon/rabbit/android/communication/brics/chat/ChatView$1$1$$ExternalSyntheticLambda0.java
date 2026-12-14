package com.amazon.rabbit.android.communication.brics.chat;

import android.view.KeyEvent;
import android.view.View;
import com.amazon.rabbit.android.data.stops.model.Stop;
import com.amazon.rabbit.android.presentation.stops.removal.ReturnReasonActivity;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ChatView$1$1$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ KeyEvent.Callback f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ ChatView$1$1$$ExternalSyntheticLambda0(int i2, KeyEvent.Callback callback, Object obj) {
        this.$r8$classId = i2;
        this.f$0 = callback;
        this.f$1 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ChatView$1$1.onChildViewAdded$lambda$0$0((View) this.f$0, (View) this.f$1);
                break;
            default:
                ((ReturnReasonActivity) this.f$0).lambda$onReturnCompleted$2((Stop) this.f$1);
                break;
        }
    }
}
