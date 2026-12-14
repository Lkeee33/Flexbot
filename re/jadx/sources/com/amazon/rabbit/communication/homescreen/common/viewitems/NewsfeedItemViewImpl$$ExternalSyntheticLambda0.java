package com.amazon.rabbit.communication.homescreen.common.viewitems;

import android.view.View;
import com.amazon.rabbit.android.presentation.core.RabbitDrawerManager;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes26.dex */
public final /* synthetic */ class NewsfeedItemViewImpl$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ NewsfeedItemViewImpl$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                NewsfeedItemViewImpl.expandClickListener$lambda$0((NewsfeedItemViewImpl) obj, view);
                break;
            default:
                RabbitDrawerManager.C21751.onRefreshStopFinished$lambda$0$0((RabbitDrawerManager) obj, view);
                break;
        }
    }
}
