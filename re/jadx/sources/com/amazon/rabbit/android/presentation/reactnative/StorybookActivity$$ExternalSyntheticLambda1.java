package com.amazon.rabbit.android.presentation.reactnative;

import android.view.View;
import com.amazon.rabbit.android.presentation.stops.removal.CancelExchangeActivity;
import com.amazon.rabbit.android.presentation.widget.tree.ItemViewHolderFactory;
import com.amazon.rabbit.android.presentation.widget.tree.PackageItem;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class StorybookActivity$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ StorybookActivity$$ExternalSyntheticLambda1(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((StorybookActivity) obj).showHelpOptions();
                break;
            case 1:
                ((Function0) obj).invoke();
                break;
            case 2:
                ((CancelExchangeActivity) obj).lambda$onCreate$0(view);
                break;
            default:
                ItemViewHolderFactory.PackageItemViewHolder.lambda$bind$0((PackageItem) obj, view);
                break;
        }
    }
}
