package androidx.camera.video.internal.config;

import androidx.compose.ui.unit.TextUnit;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.aead.ChaCha20Poly1305Parameters;
import com.google.crypto.tink.aead.ChaCha20Poly1305ProtoSerialization;
import com.google.crypto.tink.internal.ParametersSerializer;
import com.google.crypto.tink.internal.ProtoParametersSerialization;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AudioConfigUtil$$ExternalSyntheticOutline1 implements ParametersSerializer.ParametersSerializationFunction {
    public static int m(int i2, int i3, long j2) {
        return (TextUnit.m9700hashCodeimpl(j2) + i2) * i3;
    }

    public static StringBuilder m(int i2, String str, String str2, String str3, String str4) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(i2);
        sb.append(str4);
        return sb;
    }

    @Override // com.google.crypto.tink.internal.ParametersSerializer.ParametersSerializationFunction
    public ProtoParametersSerialization serializeParameters(Parameters parameters) {
        return ChaCha20Poly1305ProtoSerialization.serializeParameters((ChaCha20Poly1305Parameters) parameters);
    }
}
