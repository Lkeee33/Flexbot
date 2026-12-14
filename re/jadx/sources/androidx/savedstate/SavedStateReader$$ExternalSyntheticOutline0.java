package androidx.savedstate;

import java.util.ArrayList;
import kotlin.KotlinNothingValueException;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class SavedStateReader$$ExternalSyntheticOutline0 {
    public static String m(StringBuilder sb, ArrayList arrayList, String str) {
        sb.append(arrayList);
        sb.append(str);
        return sb.toString();
    }

    public static StringBuilder m(String str, String str2, String str3, boolean z2, boolean z3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(z2);
        sb.append(str2);
        sb.append(z3);
        sb.append(str3);
        return sb;
    }

    public static KotlinNothingValueException m(String str) {
        SavedStateReaderKt.keyOrValueNotFoundError(str);
        return new KotlinNothingValueException();
    }
}
