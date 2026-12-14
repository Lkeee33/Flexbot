package androidx.camera.video.internal.config;

import androidx.compose.ui.unit.Dp;
import com.google.crypto.tink.Key;
import com.google.crypto.tink.SecretKeyAccess;
import com.google.crypto.tink.aead.AesGcmSivProtoSerialization;
import com.google.crypto.tink.internal.KeyParser;
import com.google.crypto.tink.internal.ProtoKeySerialization;
import com.google.crypto.tink.internal.Serialization;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AudioConfigUtil$$ExternalSyntheticOutline0 implements KeyParser.KeyParsingFunction {
    public static String m(int i2, String str, String str2, String str3, String str4) {
        return str + str2 + str3 + i2 + str4;
    }

    public static void m(StringBuilder sb, String str, float f2) {
        sb.append((Object) Dp.m9516toStringimpl(f2));
        sb.append(str);
    }

    @Override // com.google.crypto.tink.internal.KeyParser.KeyParsingFunction
    public Key parseKey(Serialization serialization, SecretKeyAccess secretKeyAccess) {
        return AesGcmSivProtoSerialization.parseKey((ProtoKeySerialization) serialization, secretKeyAccess);
    }
}
