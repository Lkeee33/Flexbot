package a;

import android.content.SharedPreferences;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsHeightCalculator;
import androidx.compose.ui.unit.Density;
import java.util.List;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Z$$ExternalSyntheticOutline0 implements WindowInsetsHeightCalculator {
    public static int m(int i2, int i3, int i4, int i5) {
        return ((i2 - i3) / i4) + i5;
    }

    public static String m(String str, String str2, String str3, StringBuilder sb, List list) {
        sb.append(str);
        sb.append(str2);
        sb.append(list);
        sb.append(str3);
        return sb.toString();
    }

    public static void m(long j2, String str, String str2, StringBuilder sb) {
        sb.append(str);
        sb.append(str2);
        sb.append(j2);
    }

    public static void m(SharedPreferences sharedPreferences, String str, String str2) {
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString(str, str2);
        editorEdit.apply();
    }

    public static int m$1(int i2, int i3, int i4, int i5) {
        return (i2 * i3) + i4 + i5;
    }

    @Override // androidx.compose.foundation.layout.WindowInsetsHeightCalculator
    public int calculate(WindowInsets windowInsets, Density density) {
        return windowInsets.getTop(density);
    }
}
