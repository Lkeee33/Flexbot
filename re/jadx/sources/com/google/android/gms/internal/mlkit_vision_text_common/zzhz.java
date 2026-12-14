package com.google.android.gms.internal.mlkit_vision_text_common;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.messaging.GmsRpc$$ExternalSyntheticLambda0;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-text-recognition-common@@19.1.0 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzhz implements ObjectEncoder {
    static final zzhz zza = new zzhz();
    private static final FieldDescriptor zzb;
    private static final FieldDescriptor zzc;
    private static final FieldDescriptor zzd;
    private static final FieldDescriptor zze;

    static {
        FieldDescriptor.Builder builder = FieldDescriptor.builder("imageFormat");
        zzct zzctVar = new zzct();
        zzctVar.zza = 1;
        zzb = GmsRpc$$ExternalSyntheticLambda0.m(zzctVar, builder);
        FieldDescriptor.Builder builder2 = FieldDescriptor.builder("originalImageSize");
        zzct zzctVar2 = new zzct();
        zzctVar2.zza = 2;
        zzc = GmsRpc$$ExternalSyntheticLambda0.m(zzctVar2, builder2);
        FieldDescriptor.Builder builder3 = FieldDescriptor.builder("compressedImageSize");
        zzct zzctVar3 = new zzct();
        zzctVar3.zza = 3;
        zzd = GmsRpc$$ExternalSyntheticLambda0.m(zzctVar3, builder3);
        FieldDescriptor.Builder builder4 = FieldDescriptor.builder("isOdmlImage");
        zzct zzctVar4 = new zzct();
        zzctVar4.zza = 4;
        zze = GmsRpc$$ExternalSyntheticLambda0.m(zzctVar4, builder4);
    }

    private zzhz() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        zzod zzodVar = (zzod) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(zzb, zzodVar.zza);
        objectEncoderContext2.add(zzc, zzodVar.zzb);
        objectEncoderContext2.add(zzd, (Object) null);
        objectEncoderContext2.add(zze, (Object) null);
    }
}
