package androidx.appcompat.view.menu;

import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsSizeKt;
import androidx.compose.foundation.layout.WindowInsetsWidthCalculator;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CascadingMenuPopup$$ExternalSyntheticOutline0 implements WindowInsetsWidthCalculator {
    public static int m(int i2, int i3, int i4, int i5, int i6) {
        return (((i2 + i3) * i4) + i5) * i6;
    }

    public static Object m(int i2, List list) {
        return list.get(list.size() - i2);
    }

    public static String m(String str, String str2, String str3, List list, List list2) {
        return str + list + str2 + list2 + str3;
    }

    @Override // androidx.compose.foundation.layout.WindowInsetsWidthCalculator
    public int calculate(WindowInsets windowInsets, LayoutDirection layoutDirection, Density density) {
        return WindowInsetsSizeKt.endCalc$lambda$0(windowInsets, layoutDirection, density);
    }
}
