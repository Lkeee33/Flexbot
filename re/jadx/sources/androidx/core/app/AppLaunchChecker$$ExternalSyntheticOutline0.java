package androidx.core.app;

import android.content.Context;
import android.content.SharedPreferences;
import com.amazon.rds.modal.RDSModalContentView;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.FormBody;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class AppLaunchChecker$$ExternalSyntheticOutline0 {
    public static int m(double d2, int i2, int i3) {
        return (Double.valueOf(d2).hashCode() + i2) * i3;
    }

    public static StringBuilder m(String str, String str2, String str3, String str4, boolean z2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(z2);
        sb.append(str4);
        return sb;
    }

    public static FormBody.Builder m(Object obj, int i2, String str) {
        FormBody.Builder builder = new FormBody.Builder(i2);
        Intrinsics.checkNotNull(obj, str);
        return builder;
    }

    public static void m(Context context, int i2, String str, RDSModalContentView rDSModalContentView) {
        String string = context.getString(i2);
        Intrinsics.checkNotNullExpressionValue(string, str);
        rDSModalContentView.setHeader(string);
    }

    public static void m(SharedPreferences sharedPreferences, String str, boolean z2) {
        sharedPreferences.edit().putBoolean(str, z2).apply();
    }
}
