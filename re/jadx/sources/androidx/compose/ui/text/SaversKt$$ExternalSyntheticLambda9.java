package androidx.compose.ui.text;

import android.content.DialogInterface;
import androidx.compose.runtime.saveable.SaverScope;
import com.amazon.geo.offline.ui.OfflineRegionFragment;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class SaversKt$$ExternalSyntheticLambda9 implements Function2 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ SaversKt$$ExternalSyntheticLambda9(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                return SaversKt.TextLinkStylesSaver$lambda$0((SaverScope) obj, (TextLinkStyles) obj2);
            default:
                return OfflineRegionFragment.displayRegionDownloadError$lambda$3((DialogInterface) obj, ((Integer) obj2).intValue());
        }
    }
}
