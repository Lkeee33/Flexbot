package com.google.android.gms.internal.mlkit_vision_common;

import androidx.camera.core.impl.utils.Exif$$ExternalSyntheticOutline0;
import com.amazon.switchyard.mads.sdk.MadsConstants;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes8.dex */
public final class zzeh implements ObjectEncoder {
    static final zzeh zza = new zzeh();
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
        FieldDescriptor.Builder builder = FieldDescriptor.builder(MadsConstants.DURATION_MS);
        zzae zzaeVar = new zzae();
        zzaeVar.zza = 1;
        zzb = Exif$$ExternalSyntheticOutline0.m(zzaeVar, builder);
        FieldDescriptor.Builder builder2 = FieldDescriptor.builder("errorCode");
        zzae zzaeVar2 = new zzae();
        zzaeVar2.zza = 2;
        zzc = Exif$$ExternalSyntheticOutline0.m(zzaeVar2, builder2);
        FieldDescriptor.Builder builder3 = FieldDescriptor.builder("isColdCall");
        zzae zzaeVar3 = new zzae();
        zzaeVar3.zza = 3;
        zzd = Exif$$ExternalSyntheticOutline0.m(zzaeVar3, builder3);
        FieldDescriptor.Builder builder4 = FieldDescriptor.builder("autoManageModelOnBackground");
        zzae zzaeVar4 = new zzae();
        zzaeVar4.zza = 4;
        zze = Exif$$ExternalSyntheticOutline0.m(zzaeVar4, builder4);
        FieldDescriptor.Builder builder5 = FieldDescriptor.builder("autoManageModelOnLowMemory");
        zzae zzaeVar5 = new zzae();
        zzaeVar5.zza = 5;
        zzf = Exif$$ExternalSyntheticOutline0.m(zzaeVar5, builder5);
        FieldDescriptor.Builder builder6 = FieldDescriptor.builder("isNnApiEnabled");
        zzae zzaeVar6 = new zzae();
        zzaeVar6.zza = 6;
        zzg = Exif$$ExternalSyntheticOutline0.m(zzaeVar6, builder6);
        FieldDescriptor.Builder builder7 = FieldDescriptor.builder("eventsCount");
        zzae zzaeVar7 = new zzae();
        zzaeVar7.zza = 7;
        zzh = Exif$$ExternalSyntheticOutline0.m(zzaeVar7, builder7);
        FieldDescriptor.Builder builder8 = FieldDescriptor.builder("otherErrors");
        zzae zzaeVar8 = new zzae();
        zzaeVar8.zza = 8;
        zzi = Exif$$ExternalSyntheticOutline0.m(zzaeVar8, builder8);
        FieldDescriptor.Builder builder9 = FieldDescriptor.builder("remoteConfigValueForAcceleration");
        zzae zzaeVar9 = new zzae();
        zzaeVar9.zza = 9;
        zzj = Exif$$ExternalSyntheticOutline0.m(zzaeVar9, builder9);
        FieldDescriptor.Builder builder10 = FieldDescriptor.builder("isAccelerated");
        zzae zzaeVar10 = new zzae();
        zzaeVar10.zza = 10;
        zzk = Exif$$ExternalSyntheticOutline0.m(zzaeVar10, builder10);
    }

    private zzeh() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
