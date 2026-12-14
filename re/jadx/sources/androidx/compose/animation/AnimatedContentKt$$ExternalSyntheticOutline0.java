package androidx.compose.animation;

import android.database.Cursor;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AnimatedContentKt$$ExternalSyntheticOutline0 implements SQLiteEventStore.Function {
    public static String m(String str, String str2, String str3, StringBuilder sb, boolean z2) {
        sb.append(str);
        sb.append(str2);
        sb.append(z2);
        sb.append(str3);
        return sb.toString();
    }

    public static String m(StringBuilder sb, Double d2, char c2) {
        sb.append(d2);
        sb.append(c2);
        return sb.toString();
    }

    public static boolean m(Composer composer) {
        composer.endReplaceGroup();
        composer.endNode();
        return ComposerKt.isTraceInProgress();
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
    public Object apply(Object obj) {
        return SQLiteEventStore.lambda$getTransportContextId$2((Cursor) obj);
    }
}
