package org.bouncycastle.asn1.bc;

import android.view.inputmethod.SelectGesture;
import com.google.crypto.tink.Key;
import com.google.crypto.tink.SecretKeyAccess;
import com.google.crypto.tink.internal.KeySerializer;
import com.google.crypto.tink.internal.ProtoKeySerialization;
import com.google.crypto.tink.mac.AesCmacKey;
import com.google.crypto.tink.mac.AesCmacProtoSerialization;
import kotlin.text.Regex;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Sequence;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes20.dex */
public final /* synthetic */ class ExternalValue$$ExternalSyntheticOutline0 implements KeySerializer.KeySerializationFunction {
    public static /* bridge */ /* synthetic */ Class m() {
        return SelectGesture.class;
    }

    public static String m(String str, int i2, String str2, int i3, String str3) {
        return str + i2 + str2 + i3 + str3;
    }

    public static String m(String str, String str2, String str3) {
        return new Regex(str).replace(str2, str3);
    }

    public static byte[] m(int i2, ASN1Sequence aSN1Sequence) {
        return ASN1OctetString.getInstance(aSN1Sequence.getObjectAt(i2)).getOctets();
    }

    @Override // com.google.crypto.tink.internal.KeySerializer.KeySerializationFunction
    public ProtoKeySerialization serializeKey(Key key, SecretKeyAccess secretKeyAccess) {
        return AesCmacProtoSerialization.serializeKey((AesCmacKey) key, secretKeyAccess);
    }
}
