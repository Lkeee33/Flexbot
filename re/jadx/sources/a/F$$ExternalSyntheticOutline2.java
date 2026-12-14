package a;

import com.amazon.lastmilesensordataschema.protos.DataCollectionOuterClass;
import com.nimbusds.jose.shaded.gson.internal.ConstructorConstructor;
import com.nimbusds.jose.shaded.gson.internal.ObjectConstructor;
import io.ktor.utils.io.core.StringsKt;
import java.io.EOFException;
import kotlin.KotlinNothingValueException;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class F$$ExternalSyntheticOutline2 implements ObjectConstructor {
    public static Object m(int i2) {
        return DataCollectionOuterClass.getDescriptor().getMessageTypes().get(i2);
    }

    public static String m(long j2, String str, String str2, StringBuilder sb) {
        sb.append(str);
        sb.append(j2);
        sb.append(str2);
        return sb.toString();
    }

    public static String m(String str, Throwable th, String str2) {
        return str + th + str2;
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    public static KotlinNothingValueException m1m(int i2) throws EOFException {
        StringsKt.prematureEndOfStream(i2);
        return new KotlinNothingValueException();
    }

    @Override // com.nimbusds.jose.shaded.gson.internal.ObjectConstructor
    public Object construct() {
        return ConstructorConstructor.lambda$newCollectionConstructor$13();
    }
}
