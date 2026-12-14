package a;

import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsHeightCalculator;
import androidx.compose.ui.unit.Density;
import app.cash.sqldelight.db.SqlCursor;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a$$ExternalSyntheticOutline0 implements WindowInsetsHeightCalculator {
    public static int m(int i2, int i3, int i4, int i5) {
        return i2 + i3 + i4 + i5;
    }

    public static TypeToken m(Gson gson, String str, TypeToken typeToken, String str2, Class cls) {
        Intrinsics.checkParameterIsNotNull(gson, str);
        Intrinsics.checkParameterIsNotNull(typeToken, str2);
        return TypeToken.get(cls);
    }

    public static String m(SqlCursor sqlCursor, String str, int i2) {
        Intrinsics.checkNotNullParameter(sqlCursor, str);
        String string = sqlCursor.getString(i2);
        Intrinsics.checkNotNull(string);
        return string;
    }

    public static ArrayList m(int i2, HashMap map, ArrayList arrayList, int i3, String str) {
        map.put(Integer.valueOf(i2), arrayList);
        ArrayList arrayList2 = new ArrayList(i3);
        arrayList2.add(str);
        return arrayList2;
    }

    public static int m$1(int i2, int i3, int i4, int i5) {
        return ((i2 + i3) * i4) + i5;
    }

    @Override // androidx.compose.foundation.layout.WindowInsetsHeightCalculator
    public int calculate(WindowInsets windowInsets, Density density) {
        return windowInsets.getBottom(density);
    }
}
