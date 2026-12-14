package com.google.android.gms.internal.mlkit_vision_text_common;

import com.amazon.rabbit.android.scanner.scannerview.ScanConstantsKt;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.nimbusds.jose.shaded.gson.internal.ConstructorConstructor$$ExternalSyntheticLambda3;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-text-recognition-common@@19.1.0 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzij implements ObjectEncoder {
    static final zzij zza = new zzij();

    static {
        FieldDescriptor.Builder builder = FieldDescriptor.builder(ScanConstantsKt.CAMERA_API_PROPERTY);
        zzct zzctVar = new zzct();
        zzctVar.zza = 1;
        ConstructorConstructor$$ExternalSyntheticLambda3.m(zzctVar, builder);
    }

    private zzij() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
