package androidx.appcompat.widget;

import android.content.Context;
import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SuggestionsAdapter$$ExternalSyntheticOutline0 {
    public static Object m(Context context, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(context, str);
        Object systemService = context.getSystemService(str2);
        Intrinsics.checkNotNull(systemService, str3);
        return systemService;
    }

    public static String m(Uri uri, String str) {
        return str + uri;
    }

    public static String m(StringBuilder sb, Boolean bool, char c2) {
        sb.append(bool);
        sb.append(c2);
        return sb.toString();
    }
}
