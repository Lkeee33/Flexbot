package s;

import com.amazon.geo.mapsv2.layers.LayerManagerV2;
import com.amazon.rabbit.activityhub.statemachine.SetupConfigsDocumentTask;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes21.dex */
public final /* synthetic */ class T$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ String f$0;

    public /* synthetic */ T$$ExternalSyntheticLambda0(String str, int i2) {
        this.$r8$classId = i2;
        this.f$0 = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.$r8$classId;
        String str = this.f$0;
        switch (i2) {
            case 0:
                return T.a(str);
            case 1:
                return LayerManagerV2.setLayerActive$lambda$0$0(str);
            default:
                return SetupConfigsDocumentTask.logAndThrow$lambda$0(str);
        }
    }
}
