package com.amazon.meridian.sidemenu;

import android.content.Context;
import com.squareup.workflow1.StatefulWorkflow;
import com.withpersona.sdk2.inquiry.permissions.PermissionRequestWorkflow;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes26.dex */
public final /* synthetic */ class MeridianSideMenu$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ MeridianSideMenu$$ExternalSyntheticLambda1(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return MeridianSideMenu.mHeaderView_delegate$lambda$0((Context) this.f$0, (MeridianSideMenu) this.f$1);
            default:
                return PermissionRequestWorkflow.render$lambda$3((StatefulWorkflow.RenderContext) this.f$0, (PermissionRequestWorkflow) this.f$1);
        }
    }
}
