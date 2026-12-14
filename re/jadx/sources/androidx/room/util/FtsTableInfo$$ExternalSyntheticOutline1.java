package androidx.room.util;

import android.view.View;
import com.squareup.workflow1.ui.ViewRegistryKt$buildView$1$2$1;
import com.squareup.workflow1.ui.ViewStarter;
import com.withpersona.sdk2.inquiry.shared.ui.ScreenWithTransitionContainer;
import java.util.Set;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class FtsTableInfo$$ExternalSyntheticOutline1 implements ViewStarter {
    public static String m(StringBuilder sb, Set set, String str) {
        sb.append(set);
        sb.append(str);
        return sb.toString();
    }

    public static void m(StringBuilder sb, String str, String str2, String str3) {
        sb.append(str + str2 + str3);
    }

    @Override // com.squareup.workflow1.ui.ViewStarter
    public void startView(View view, ViewRegistryKt$buildView$1$2$1.AnonymousClass1 anonymousClass1) {
        ScreenWithTransitionContainer.update$lambda$2(view, anonymousClass1);
    }
}
