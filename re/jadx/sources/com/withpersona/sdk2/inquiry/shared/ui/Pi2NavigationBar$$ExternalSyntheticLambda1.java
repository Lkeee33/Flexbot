package com.withpersona.sdk2.inquiry.shared.ui;

import android.view.View;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class Pi2NavigationBar$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Function0 f$0;

    public /* synthetic */ Pi2NavigationBar$$ExternalSyntheticLambda1(int i2, Function0 function0) {
        this.$r8$classId = i2;
        this.f$0 = function0;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Function0 function0 = this.f$0;
        switch (i2) {
            case 0:
                Pi2NavigationBar.setState$lambda$1(function0, view);
                break;
            default:
                function0.invoke();
                break;
        }
    }
}
