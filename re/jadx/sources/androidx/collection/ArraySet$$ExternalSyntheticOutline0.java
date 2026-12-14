package androidx.collection;

import android.util.Log;
import aws.smithy.kotlin.runtime.serde.DeserializationException;
import dagger.ObjectGraph;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ArraySet$$ExternalSyntheticOutline0 {
    public static Object m(ObjectGraph objectGraph, String str, Class cls, String str2) {
        Intrinsics.checkNotNullParameter(objectGraph, str);
        Object obj = objectGraph.get(cls);
        Intrinsics.checkNotNullExpressionValue(obj, str2);
        return obj;
    }

    public static Object m(String str, Throwable th) {
        return Result.m21538constructorimpl(ResultKt.createFailure(new DeserializationException(str, th)));
    }

    public static String m(char c2, String str, StringBuilder sb) {
        sb.append(c2);
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, str);
        return string;
    }

    public static String m(StringBuilder sb, List list, String str, List list2, String str2) {
        sb.append(list);
        sb.append(str);
        sb.append(list2);
        sb.append(str2);
        return sb.toString();
    }

    public static void m(String str, String str2, String str3) {
        Log.e(str3, str + str2);
    }
}
