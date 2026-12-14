package b;

import com.amazon.lastmile.app.platform.scope.loggedin.InjectLoggedInScopeComponentFinalRabbitAppComponent;
import com.amazon.rabbit.dvic.kmp.impl.resources.Plurals0_commonMainKt;
import com.facebook.imageutils.BitmapUtil;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class O$$ExternalSyntheticLambda11 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ O$$ExternalSyntheticLambda11(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return O.j();
            case 1:
                return InjectLoggedInScopeComponentFinalRabbitAppComponent._get_loggedInScopedInstances_$lambda$19$0();
            case 2:
                return Plurals0_commonMainKt.vehicle_inspection_new_summary_page_issues_manual_delegate$lambda$0();
            default:
                return BitmapUtil.DECODE_BUFFERS_delegate$lambda$0();
        }
    }
}
