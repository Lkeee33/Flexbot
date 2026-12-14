package com.google.android.gms.internal.mlkit_vision_face;

import androidx.media3.muxer.ByteBufferAllocator$$ExternalSyntheticLambda0;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-face-detection@@17.1.0 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzgc implements ObjectEncoder {
    static final zzgc zza = new zzgc();
    private static final FieldDescriptor zzb;
    private static final FieldDescriptor zzc;
    private static final FieldDescriptor zzd;
    private static final FieldDescriptor zze;
    private static final FieldDescriptor zzf;
    private static final FieldDescriptor zzg;

    static {
        FieldDescriptor.Builder builder = FieldDescriptor.builder("maxMs");
        zzcq zzcqVar = new zzcq();
        zzcqVar.zza = 1;
        zzb = ByteBufferAllocator$$ExternalSyntheticLambda0.m(zzcqVar, builder);
        FieldDescriptor.Builder builder2 = FieldDescriptor.builder("minMs");
        zzcq zzcqVar2 = new zzcq();
        zzcqVar2.zza = 2;
        zzc = ByteBufferAllocator$$ExternalSyntheticLambda0.m(zzcqVar2, builder2);
        FieldDescriptor.Builder builder3 = FieldDescriptor.builder("avgMs");
        zzcq zzcqVar3 = new zzcq();
        zzcqVar3.zza = 3;
        zzd = ByteBufferAllocator$$ExternalSyntheticLambda0.m(zzcqVar3, builder3);
        FieldDescriptor.Builder builder4 = FieldDescriptor.builder("firstQuartileMs");
        zzcq zzcqVar4 = new zzcq();
        zzcqVar4.zza = 4;
        zze = ByteBufferAllocator$$ExternalSyntheticLambda0.m(zzcqVar4, builder4);
        FieldDescriptor.Builder builder5 = FieldDescriptor.builder("medianMs");
        zzcq zzcqVar5 = new zzcq();
        zzcqVar5.zza = 5;
        zzf = ByteBufferAllocator$$ExternalSyntheticLambda0.m(zzcqVar5, builder5);
        FieldDescriptor.Builder builder6 = FieldDescriptor.builder("thirdQuartileMs");
        zzcq zzcqVar6 = new zzcq();
        zzcqVar6.zza = 6;
        zzg = ByteBufferAllocator$$ExternalSyntheticLambda0.m(zzcqVar6, builder6);
    }

    private zzgc() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        zzjv zzjvVar = (zzjv) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(zzb, zzjvVar.zza);
        objectEncoderContext2.add(zzc, zzjvVar.zzb);
        objectEncoderContext2.add(zzd, zzjvVar.zzc);
        objectEncoderContext2.add(zze, zzjvVar.zzd);
        objectEncoderContext2.add(zzf, zzjvVar.zze);
        objectEncoderContext2.add(zzg, zzjvVar.zzf);
    }
}
