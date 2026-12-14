package com.amazon.rabbit.android.shared.view;

import android.view.View;
import com.amazon.rabbit.android.presentation.itinerary.adapter.ItineraryListItem;
import com.amazon.rabbit.android.presentation.itinerary.adapter.StopItemViewHolder;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes11.dex */
public final /* synthetic */ class HelpMenuDialog$$ExternalSyntheticLambda4 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ HelpMenuDialog$$ExternalSyntheticLambda4(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                HelpMenuDialog.onCreateView$lambda$1$0((HelpMenuDialog) this.f$0, (Function0) this.f$1, view);
                break;
            default:
                StopItemViewHolder.bindChevron$lambda$0((Function1) this.f$0, (ItineraryListItem.StopItem) this.f$1, view);
                break;
        }
    }
}
