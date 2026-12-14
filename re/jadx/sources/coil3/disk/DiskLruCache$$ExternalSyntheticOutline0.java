package coil3.disk;

import android.util.Log;
import com.google.crypto.tink.Key;
import com.google.crypto.tink.SecretKeyAccess;
import com.google.crypto.tink.aead.XChaCha20Poly1305Key;
import com.google.crypto.tink.aead.XChaCha20Poly1305ProtoSerialization;
import com.google.crypto.tink.internal.KeySerializer;
import com.google.crypto.tink.internal.ProtoKeySerialization;
import com.horcrux.svg.CustomFilterFunction;
import java.util.List;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.function.ToBooleanBiFunction;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class DiskLruCache$$ExternalSyntheticOutline0 implements KeySerializer.KeySerializationFunction, CustomFilterFunction, ToBooleanBiFunction {
    public static String m(String str, List list) {
        return str + list;
    }

    public static void m(String str, String str2, String str3) {
        Log.i(str3, str + str2);
    }

    @Override // org.apache.commons.lang3.function.ToBooleanBiFunction
    public boolean applyAsBoolean(CharSequence charSequence, CharSequence charSequence2) {
        return StringUtils.containsIgnoreCase(charSequence, charSequence2);
    }

    @Override // com.google.crypto.tink.internal.KeySerializer.KeySerializationFunction
    public ProtoKeySerialization serializeKey(Key key, SecretKeyAccess secretKeyAccess) {
        return XChaCha20Poly1305ProtoSerialization.serializeKey((XChaCha20Poly1305Key) key, secretKeyAccess);
    }
}
