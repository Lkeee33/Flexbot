package com.amazon.rabbit.chat.adapter;

import android.view.View;
import com.amazon.rabbit.android.presentation.pickup.loadingguidance.ContainerItemViewHolder;
import com.amazon.rabbit.android.presentation.pickup.loadingguidance.LoadingGuidanceAdapter;
import com.amazon.rabbit.android.presentation.widget.tree.ContainerItem;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes26.dex */
public final /* synthetic */ class ChatAdapter$NeedMoreHelpViewHolder$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ ChatAdapter$NeedMoreHelpViewHolder$$ExternalSyntheticLambda1(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                ChatAdapter.NeedMoreHelpViewHolder.bind$lambda$1((ChatAdapter.NeedMoreHelpViewHolder) this.f$0, (String) this.f$1, view);
                break;
            default:
                ContainerItemViewHolder.populateData$lambda$2$1((LoadingGuidanceAdapter.HwcIconOnClickListener) this.f$0, (ContainerItem) this.f$1, view);
                break;
        }
    }
}
