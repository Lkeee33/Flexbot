package com.google.android.gms.internal.mlkit_vision_common;

import androidx.camera.core.impl.utils.Exif$$ExternalSyntheticOutline0;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfiguration;
import com.amazon.location.engine.source.fusion.DeviceLocationProviderAdapter;
import com.eze.api.EzeAPIConstants;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes8.dex */
public final class zzdt implements ObjectEncoder {
    static final zzdt zza = new zzdt();
    private static final FieldDescriptor zzb;
    private static final FieldDescriptor zzc;
    private static final FieldDescriptor zzd;
    private static final FieldDescriptor zze;
    private static final FieldDescriptor zzf;
    private static final FieldDescriptor zzg;
    private static final FieldDescriptor zzh;
    private static final FieldDescriptor zzi;
    private static final FieldDescriptor zzj;
    private static final FieldDescriptor zzk;

    static {
        FieldDescriptor.Builder builder = FieldDescriptor.builder("sdkVersion");
        zzae zzaeVar = new zzae();
        zzaeVar.zza = 1;
        zzb = Exif$$ExternalSyntheticOutline0.m(zzaeVar, builder);
        FieldDescriptor.Builder builder2 = FieldDescriptor.builder("osBuild");
        zzae zzaeVar2 = new zzae();
        zzaeVar2.zza = 2;
        zzc = Exif$$ExternalSyntheticOutline0.m(zzaeVar2, builder2);
        FieldDescriptor.Builder builder3 = FieldDescriptor.builder("brand");
        zzae zzaeVar3 = new zzae();
        zzaeVar3.zza = 3;
        zzd = Exif$$ExternalSyntheticOutline0.m(zzaeVar3, builder3);
        FieldDescriptor.Builder builder4 = FieldDescriptor.builder(DeviceLocationProviderAdapter.PROVIDER_NAME);
        zzae zzaeVar4 = new zzae();
        zzaeVar4.zza = 4;
        zze = Exif$$ExternalSyntheticOutline0.m(zzaeVar4, builder4);
        FieldDescriptor.Builder builder5 = FieldDescriptor.builder(MetricsConfiguration.HARDWARE);
        zzae zzaeVar5 = new zzae();
        zzaeVar5.zza = 5;
        zzf = Exif$$ExternalSyntheticOutline0.m(zzaeVar5, builder5);
        FieldDescriptor.Builder builder6 = FieldDescriptor.builder(EzeAPIConstants.KEY_MANUFACTURER);
        zzae zzaeVar6 = new zzae();
        zzaeVar6.zza = 6;
        zzg = Exif$$ExternalSyntheticOutline0.m(zzaeVar6, builder6);
        FieldDescriptor.Builder builder7 = FieldDescriptor.builder("model");
        zzae zzaeVar7 = new zzae();
        zzaeVar7.zza = 7;
        zzh = Exif$$ExternalSyntheticOutline0.m(zzaeVar7, builder7);
        FieldDescriptor.Builder builder8 = FieldDescriptor.builder("product");
        zzae zzaeVar8 = new zzae();
        zzaeVar8.zza = 8;
        zzi = Exif$$ExternalSyntheticOutline0.m(zzaeVar8, builder8);
        FieldDescriptor.Builder builder9 = FieldDescriptor.builder("soc");
        zzae zzaeVar9 = new zzae();
        zzaeVar9.zza = 9;
        zzj = Exif$$ExternalSyntheticOutline0.m(zzaeVar9, builder9);
        FieldDescriptor.Builder builder10 = FieldDescriptor.builder("socMetaBuildId");
        zzae zzaeVar10 = new zzae();
        zzaeVar10.zza = 10;
        zzk = Exif$$ExternalSyntheticOutline0.m(zzaeVar10, builder10);
    }

    private zzdt() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
