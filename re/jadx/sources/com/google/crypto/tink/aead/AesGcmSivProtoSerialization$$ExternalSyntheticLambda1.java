package com.google.crypto.tink.aead;

import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.internal.ParametersParser;
import com.google.crypto.tink.internal.ProtoParametersSerialization;
import com.google.crypto.tink.internal.Serialization;
import java.util.ArrayList;
import java.util.UUID;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes12.dex */
public final /* synthetic */ class AesGcmSivProtoSerialization$$ExternalSyntheticLambda1 implements ParametersParser.ParametersParsingFunction {
    public static String m(String str) {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, str);
        return string;
    }

    public static String m(StringBuilder sb, boolean z2, String str, boolean z3, String str2) {
        sb.append(z2);
        sb.append(str);
        sb.append(z3);
        sb.append(str2);
        return sb.toString();
    }

    public static ArrayList m(Object obj) {
        ResultKt.throwOnFailure(obj);
        return new ArrayList();
    }

    @Override // com.google.crypto.tink.internal.ParametersParser.ParametersParsingFunction
    public Parameters parseParameters(Serialization serialization) {
        return AesGcmSivProtoSerialization.parseParameters((ProtoParametersSerialization) serialization);
    }
}
