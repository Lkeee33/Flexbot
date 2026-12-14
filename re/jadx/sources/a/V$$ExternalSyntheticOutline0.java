package a;

import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsSizeKt;
import androidx.compose.foundation.layout.WindowInsetsWidthCalculator;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.LazyStringList;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class V$$ExternalSyntheticOutline0 implements WindowInsetsWidthCalculator {
    public static float m(float f2, float f3, float f4, float f5) {
        return ((f2 - f3) * f4) + f5;
    }

    public static int m(LazyStringList lazyStringList, int i2, CodedOutputStream codedOutputStream, int i3, int i4, int i5) throws IOException {
        GeneratedMessageV3.writeString(codedOutputStream, i3, lazyStringList.getRaw(i2));
        return i4 + i5;
    }

    public static StringBuilder m(String str, String str2, String str3, String str4, List list) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(list);
        sb.append(str4);
        return sb;
    }

    @Override // androidx.compose.foundation.layout.WindowInsetsWidthCalculator
    public int calculate(WindowInsets windowInsets, LayoutDirection layoutDirection, Density density) {
        return WindowInsetsSizeKt.startCalc$lambda$0(windowInsets, layoutDirection, density);
    }
}
