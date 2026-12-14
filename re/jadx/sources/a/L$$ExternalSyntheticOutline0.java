package a;

import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class L$$ExternalSyntheticOutline0 {
    public static String m(String str, String str2, String str3, StringBuilder sb, boolean z2) {
        sb.append(z2);
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        return sb.toString();
    }

    public static String m(String str, String str2, String str3, boolean z2) {
        return str + str2 + str3 + z2;
    }

    public static String m(String str, String str2, Set set) {
        return str + set + str2;
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    public static KotlinNothingValueException m2m() {
        FlowKt.noImpl();
        return new KotlinNothingValueException();
    }
}
