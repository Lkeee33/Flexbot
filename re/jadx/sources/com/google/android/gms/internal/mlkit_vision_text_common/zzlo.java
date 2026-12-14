package com.google.android.gms.internal.mlkit_vision_text_common;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.messaging.GmsRpc$$ExternalSyntheticLambda0;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-text-recognition-common@@19.1.0 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzlo implements ObjectEncoder {
    static final zzlo zza = new zzlo();
    private static final FieldDescriptor zzb;
    private static final FieldDescriptor zzc;
    private static final FieldDescriptor zzd;

    static {
        FieldDescriptor.Builder builder = FieldDescriptor.builder("languageOption");
        zzct zzctVar = new zzct();
        zzctVar.zza = 3;
        zzb = GmsRpc$$ExternalSyntheticLambda0.m(zzctVar, builder);
        FieldDescriptor.Builder builder2 = FieldDescriptor.builder("isUsingLegacyApi");
        zzct zzctVar2 = new zzct();
        zzctVar2.zza = 4;
        zzc = GmsRpc$$ExternalSyntheticLambda0.m(zzctVar2, builder2);
        FieldDescriptor.Builder builder3 = FieldDescriptor.builder("sdkVersion");
        zzct zzctVar3 = new zzct();
        zzctVar3.zza = 5;
        zzd = GmsRpc$$ExternalSyntheticLambda0.m(zzctVar3, builder3);
    }

    private zzlo() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(zzb, ((zzsd) obj).zza);
        objectEncoderContext2.add(zzc, (Object) null);
        objectEncoderContext2.add(zzd, (Object) null);
    }
}
