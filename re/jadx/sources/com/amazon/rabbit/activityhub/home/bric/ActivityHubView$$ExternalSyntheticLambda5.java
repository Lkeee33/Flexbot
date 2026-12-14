package com.amazon.rabbit.activityhub.home.bric;

import android.app.AlertDialog;
import android.view.View;
import com.amazon.rabbit.android.communication.model.ConversationAdapted;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes26.dex */
public final /* synthetic */ class ActivityHubView$$ExternalSyntheticLambda5 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ ActivityHubView$$ExternalSyntheticLambda5(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                ActivityHubView.showAchievementsModal$lambda$0((ActivityHubView) this.f$0, (AlertDialog) this.f$1, view);
                break;
            default:
                ((Function1) this.f$0).invoke((ConversationAdapted) this.f$1);
                break;
        }
    }
}
