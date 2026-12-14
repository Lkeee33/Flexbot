package com.google.android.gms.internal.mlkit_vision_text_common;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.messaging.GmsRpc$$ExternalSyntheticLambda0;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-text-recognition-common@@19.1.0 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzht implements ObjectEncoder {
    static final zzht zza = new zzht();
    private static final FieldDescriptor zzb;
    private static final FieldDescriptor zzc;
    private static final FieldDescriptor zzd;
    private static final FieldDescriptor zze;
    private static final FieldDescriptor zzf;
    private static final FieldDescriptor zzg;

    static {
        FieldDescriptor.Builder builder = FieldDescriptor.builder("maxMs");
        zzct zzctVar = new zzct();
        zzctVar.zza = 1;
        zzb = GmsRpc$$ExternalSyntheticLambda0.m(zzctVar, builder);
        FieldDescriptor.Builder builder2 = FieldDescriptor.builder("minMs");
        zzct zzctVar2 = new zzct();
        zzctVar2.zza = 2;
        zzc = GmsRpc$$ExternalSyntheticLambda0.m(zzctVar2, builder2);
        FieldDescriptor.Builder builder3 = FieldDescriptor.builder("avgMs");
        zzct zzctVar3 = new zzct();
        zzctVar3.zza = 3;
        zzd = GmsRpc$$ExternalSyntheticLambda0.m(zzctVar3, builder3);
        FieldDescriptor.Builder builder4 = FieldDescriptor.builder("firstQuartileMs");
        zzct zzctVar4 = new zzct();
        zzctVar4.zza = 4;
        zze = GmsRpc$$ExternalSyntheticLambda0.m(zzctVar4, builder4);
        FieldDescriptor.Builder builder5 = FieldDescriptor.builder("medianMs");
        zzct zzctVar5 = new zzct();
        zzctVar5.zza = 5;
        zzf = GmsRpc$$ExternalSyntheticLambda0.m(zzctVar5, builder5);
        FieldDescriptor.Builder builder6 = FieldDescriptor.builder("thirdQuartileMs");
        zzct zzctVar6 = new zzct();
        zzctVar6.zza = 6;
        zzg = GmsRpc$$ExternalSyntheticLambda0.m(zzctVar6, builder6);
    }

    private zzht() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        zznw zznwVar = (zznw) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(zzb, zznwVar.zza);
        objectEncoderContext2.add(zzc, zznwVar.zzb);
        objectEncoderContext2.add(zzd, zznwVar.zzc);
        objectEncoderContext2.add(zze, zznwVar.zzd);
        objectEncoderContext2.add(zzf, zznwVar.zze);
        objectEncoderContext2.add(zzg, zznwVar.zzf);
    }
}
