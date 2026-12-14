package androidx.collection;

import aws.smithy.kotlin.runtime.serde.SdkFieldDescriptor;
import aws.smithy.kotlin.runtime.serde.SdkObjectDescriptor;
import com.amazon.rabbit.delivery.ActionType;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.kotlinx.multik.ndarray.complex.ComplexFloat;
import org.jetbrains.kotlinx.multik.ndarray.complex.ComplexFloatArray;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DoubleList$$ExternalSyntheticOutline0 {
    public static int m(ActionType actionType, int i2, int i3) {
        return (actionType.hashCode() + i2) * i3;
    }

    public static int m(Map map, int i2, int i3) {
        return (map.hashCode() + i2) * i3;
    }

    public static Object m(ComplexFloatArray complexFloatArray, int i2, Function1 function1) {
        return function1.invoke(ComplexFloat.m23125boximpl(complexFloatArray.m23175get2W_mZXY(i2)));
    }

    public static StringBuilder m(CharSequence charSequence, String str, CharSequence charSequence2, String str2, CharSequence charSequence3) {
        Intrinsics.checkNotNullParameter(charSequence, str);
        Intrinsics.checkNotNullParameter(charSequence2, str2);
        StringBuilder sb = new StringBuilder();
        sb.append(charSequence3);
        return sb;
    }

    public static void m(SdkObjectDescriptor.Builder builder, SdkFieldDescriptor sdkFieldDescriptor, SdkFieldDescriptor sdkFieldDescriptor2, SdkFieldDescriptor sdkFieldDescriptor3, SdkFieldDescriptor sdkFieldDescriptor4) {
        builder.field(sdkFieldDescriptor);
        builder.field(sdkFieldDescriptor2);
        builder.field(sdkFieldDescriptor3);
        builder.field(sdkFieldDescriptor4);
    }

    public static void m(Boolean bool, String str, String str2, String str3, StringBuilder sb) {
        sb.append(str);
        sb.append(str2);
        sb.append(bool);
        sb.append(str3);
    }
}
