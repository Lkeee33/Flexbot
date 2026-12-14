package androidx.compose.material;

import androidx.compose.runtime.saveable.SaverScope;
import com.amazon.majixplatform.offline.storage.OfflineFileManager;
import java.io.File;
import java.io.IOException;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DismissState$Companion$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ DismissState$Companion$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                return DismissState.Companion.Saver$lambda$0((SaverScope) obj, (DismissState) obj2);
            default:
                return OfflineFileManager.moveRecursively$lambda$0((File) obj, (IOException) obj2);
        }
    }
}
