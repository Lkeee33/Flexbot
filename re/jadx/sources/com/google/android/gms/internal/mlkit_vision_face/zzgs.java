package com.google.android.gms.internal.mlkit_vision_face;

import androidx.media3.muxer.ByteBufferAllocator$$ExternalSyntheticLambda0;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-face-detection@@17.1.0 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzgs implements ObjectEncoder {
    static final zzgs zza = new zzgs();
    private static final FieldDescriptor zzb;
    private static final FieldDescriptor zzc;
    private static final FieldDescriptor zzd;
    private static final FieldDescriptor zze;
    private static final FieldDescriptor zzf;
    private static final FieldDescriptor zzg;
    private static final FieldDescriptor zzh;
    private static final FieldDescriptor zzi;
    private static final FieldDescriptor zzj;

    static {
        FieldDescriptor.Builder builder = FieldDescriptor.builder("name");
        zzcq zzcqVar = new zzcq();
        zzcqVar.zza = 1;
        zzb = ByteBufferAllocator$$ExternalSyntheticLambda0.m(zzcqVar, builder);
        FieldDescriptor.Builder builder2 = FieldDescriptor.builder("version");
        zzcq zzcqVar2 = new zzcq();
        zzcqVar2.zza = 2;
        zzc = ByteBufferAllocator$$ExternalSyntheticLambda0.m(zzcqVar2, builder2);
        FieldDescriptor.Builder builder3 = FieldDescriptor.builder("source");
        zzcq zzcqVar3 = new zzcq();
        zzcqVar3.zza = 3;
        zzd = ByteBufferAllocator$$ExternalSyntheticLambda0.m(zzcqVar3, builder3);
        FieldDescriptor.Builder builder4 = FieldDescriptor.builder("uri");
        zzcq zzcqVar4 = new zzcq();
        zzcqVar4.zza = 4;
        zze = ByteBufferAllocator$$ExternalSyntheticLambda0.m(zzcqVar4, builder4);
        FieldDescriptor.Builder builder5 = FieldDescriptor.builder("hash");
        zzcq zzcqVar5 = new zzcq();
        zzcqVar5.zza = 5;
        zzf = ByteBufferAllocator$$ExternalSyntheticLambda0.m(zzcqVar5, builder5);
        FieldDescriptor.Builder builder6 = FieldDescriptor.builder("modelType");
        zzcq zzcqVar6 = new zzcq();
        zzcqVar6.zza = 6;
        zzg = ByteBufferAllocator$$ExternalSyntheticLambda0.m(zzcqVar6, builder6);
        FieldDescriptor.Builder builder7 = FieldDescriptor.builder(MetricsConfigurationConstants.SIZE_KEY);
        zzcq zzcqVar7 = new zzcq();
        zzcqVar7.zza = 7;
        zzh = ByteBufferAllocator$$ExternalSyntheticLambda0.m(zzcqVar7, builder7);
        FieldDescriptor.Builder builder8 = FieldDescriptor.builder("hasLabelMap");
        zzcq zzcqVar8 = new zzcq();
        zzcqVar8.zza = 8;
        zzi = ByteBufferAllocator$$ExternalSyntheticLambda0.m(zzcqVar8, builder8);
        FieldDescriptor.Builder builder9 = FieldDescriptor.builder("isManifestModel");
        zzcq zzcqVar9 = new zzcq();
        zzcqVar9.zza = 9;
        zzj = ByteBufferAllocator$$ExternalSyntheticLambda0.m(zzcqVar9, builder9);
    }

    private zzgs() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
