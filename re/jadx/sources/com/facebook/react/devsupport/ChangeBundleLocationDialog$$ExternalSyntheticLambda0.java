package com.facebook.react.devsupport;

import android.view.View;
import android.widget.EditText;
import com.amazon.maps.engagement.widget.annotation.MediaAnnotationController;
import com.amazon.rabbit.android.presentation.selectsingleoption.SelectSingleOptionView;
import com.amazon.rabbit.android.presentation.selectsingleoption.SelectSingleOptionViewState;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ChangeBundleLocationDialog$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ ChangeBundleLocationDialog$$ExternalSyntheticLambda0(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                ((EditText) this.f$0).setText((String) this.f$1);
                break;
            case 1:
                MediaAnnotationController.setupShapeButtons$lambda$6$0((MediaAnnotationController) this.f$0, (Function0) this.f$1, view);
                break;
            default:
                SelectSingleOptionView.setupForMoreOptions$lambda$1((SelectSingleOptionView) this.f$0, (SelectSingleOptionViewState.Setup) this.f$1, view);
                break;
        }
    }
}
