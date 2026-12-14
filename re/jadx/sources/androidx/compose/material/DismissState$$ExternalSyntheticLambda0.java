package androidx.compose.material;

import com.amazon.majixplatform.offline.storage.OfflineFileManager;
import java.io.File;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DismissState$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ DismissState$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return Boolean.valueOf(DismissState._init_$lambda$0((DismissValue) obj));
            default:
                return Long.valueOf(OfflineFileManager.getTotalSizeOfDir$lambda$1((File) obj));
        }
    }
}
