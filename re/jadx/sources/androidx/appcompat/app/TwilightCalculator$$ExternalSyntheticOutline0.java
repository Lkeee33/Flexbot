package androidx.appcompat.app;

import androidx.compose.ui.util.ListUtilsKt;
import com.google.gson.JsonElement;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.LazyStringList;
import kotlin.KotlinNothingValueException;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TwilightCalculator$$ExternalSyntheticOutline0 {
    public static double m(double d2, double d3, double d4) {
        return (Math.sin(d2) * d3) + d4;
    }

    public static int m(LazyStringList lazyStringList, int i2, int i3) {
        return GeneratedMessageV3.computeStringSizeNoTag(lazyStringList.getRaw(i2)) + i3;
    }

    public static String m(char c2, String str, StringBuilder sb) {
        sb.append(str);
        sb.append(c2);
        return sb.toString();
    }

    public static String m(String str, JsonElement jsonElement) {
        return str + jsonElement;
    }

    public static KotlinNothingValueException m(String str) {
        ListUtilsKt.throwNoSuchElementException(str);
        return new KotlinNothingValueException();
    }
}
