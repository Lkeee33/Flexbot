package a;

import com.amazon.rabbitmessagebroker.IRabbitMqttManager;
import com.nimbusds.jose.shaded.gson.internal.ConstructorConstructor;
import com.nimbusds.jose.shaded.gson.internal.ObjectConstructor;
import io.ktor.utils.io.charsets.UTFKt;
import java.nio.ByteBuffer;
import java.util.Map;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class F$$ExternalSyntheticOutline0 implements IRabbitMqttManager.CallbackIsNewSession, ObjectConstructor {
    public static int m(int i2, int i3, int i4) {
        return (Integer.hashCode(i2) + i3) * i4;
    }

    public static long m(ByteBuffer byteBuffer, int i2, int i3, int i4, int i5) {
        byteBuffer.position(i2 - byteBuffer.arrayOffset());
        return UTFKt.decodeUtf8Result(i3 - i4, i5);
    }

    public static String m(StringBuilder sb, Map map, char c2) {
        sb.append(map);
        sb.append(c2);
        return sb.toString();
    }

    @Override // com.nimbusds.jose.shaded.gson.internal.ObjectConstructor
    public Object construct() {
        return ConstructorConstructor.lambda$newCollectionConstructor$11();
    }

    @Override // com.amazon.rabbitmessagebroker.IRabbitMqttManager.CallbackIsNewSession
    public void onNewSession() {
        IRabbitMqttManager.Factory.lambda$create$0();
    }
}
