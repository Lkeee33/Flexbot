package defpackage;

import androidx.compose.ui.text.TextStyle;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class GalleryPresenter$Model$Show$$ExternalSyntheticOutline0 {
    public static int m(int i2, int i3, Function0 function0) {
        return (function0.hashCode() + i2) * i3;
    }

    public static int m(TextStyle textStyle, int i2, int i3) {
        return (textStyle.hashCode() + i2) * i3;
    }

    public static JsonElement m(Class cls, Gson gson, TypeAdapterFactory typeAdapterFactory, Object obj) {
        return gson.getDelegateAdapter(typeAdapterFactory, TypeToken.get(cls)).toJsonTree(obj);
    }

    public static String m(int i2, String str, String str2, String str3) {
        return str + i2 + str2 + str3;
    }

    public static String m(StringBuilder sb, Function1 function1, String str) {
        sb.append(function1);
        sb.append(str);
        return sb.toString();
    }

    public static List m(String str, List list) {
        List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        CollectionsKt__CollectionsKt.emptyList();
        Intrinsics.checkNotNullParameter(list, str);
        return listEmptyList;
    }
}
