package com.facebook.react.devsupport;

import android.app.AlertDialog;
import android.view.View;
import com.amazon.rabbit.android.communication.iris.media.previewmedia.PreviewMediaAnnotationDialog;
import com.amazon.rabbit.android.lasthundredyards.notes.brics.dialog.NotesView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ChangeBundleLocationDialog$$ExternalSyntheticLambda3 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ ChangeBundleLocationDialog$$ExternalSyntheticLambda3(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((AlertDialog) obj).dismiss();
                break;
            case 1:
                PreviewMediaAnnotationDialog.setupMenuButtons$lambda$1((PreviewMediaAnnotationDialog) obj, view);
                break;
            default:
                NotesView._init_$lambda$1((NotesView) obj, view);
                break;
        }
    }
}
