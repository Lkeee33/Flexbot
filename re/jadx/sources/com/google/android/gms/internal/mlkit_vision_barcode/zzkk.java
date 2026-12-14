package com.google.android.gms.internal.mlkit_vision_barcode;

import androidx.compose.foundation.MagnifierElement$$ExternalSyntheticOutline0;
import com.amazon.switchyard.mads.sdk.MadsConstants;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes8.dex */
public final class zzkk implements ObjectEncoder {
    static final zzkk zza = new zzkk();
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
        zzfa zzfaVar = new zzfa();
        zzfaVar.zza = 1;
        zzb = MagnifierElement$$ExternalSyntheticOutline0.m(zzfaVar, builder);
        FieldDescriptor.Builder builder2 = FieldDescriptor.builder("errorCode");
        zzfa zzfaVar2 = new zzfa();
        zzfaVar2.zza = 2;
        zzc = MagnifierElement$$ExternalSyntheticOutline0.m(zzfaVar2, builder2);
        FieldDescriptor.Builder builder3 = FieldDescriptor.builder("isColdCall");
        zzfa zzfaVar3 = new zzfa();
        zzfaVar3.zza = 3;
        zzd = MagnifierElement$$ExternalSyntheticOutline0.m(zzfaVar3, builder3);
        FieldDescriptor.Builder builder4 = FieldDescriptor.builder("autoManageModelOnBackground");
        zzfa zzfaVar4 = new zzfa();
        zzfaVar4.zza = 4;
        zze = MagnifierElement$$ExternalSyntheticOutline0.m(zzfaVar4, builder4);
        FieldDescriptor.Builder builder5 = FieldDescriptor.builder("autoManageModelOnLowMemory");
        zzfa zzfaVar5 = new zzfa();
        zzfaVar5.zza = 5;
        zzf = MagnifierElement$$ExternalSyntheticOutline0.m(zzfaVar5, builder5);
        FieldDescriptor.Builder builder6 = FieldDescriptor.builder("isNnApiEnabled");
        zzfa zzfaVar6 = new zzfa();
        zzfaVar6.zza = 6;
        zzg = MagnifierElement$$ExternalSyntheticOutline0.m(zzfaVar6, builder6);
        FieldDescriptor.Builder builder7 = FieldDescriptor.builder("eventsCount");
        zzfa zzfaVar7 = new zzfa();
        zzfaVar7.zza = 7;
        zzh = MagnifierElement$$ExternalSyntheticOutline0.m(zzfaVar7, builder7);
        FieldDescriptor.Builder builder8 = FieldDescriptor.builder("otherErrors");
        zzfa zzfaVar8 = new zzfa();
        zzfaVar8.zza = 8;
        zzi = MagnifierElement$$ExternalSyntheticOutline0.m(zzfaVar8, builder8);
        FieldDescriptor.Builder builder9 = FieldDescriptor.builder("remoteConfigValueForAcceleration");
        zzfa zzfaVar9 = new zzfa();
        zzfaVar9.zza = 9;
        zzj = MagnifierElement$$ExternalSyntheticOutline0.m(zzfaVar9, builder9);
        FieldDescriptor.Builder builder10 = FieldDescriptor.builder("isAccelerated");
        zzfa zzfaVar10 = new zzfa();
        zzfaVar10.zza = 10;
        zzk = MagnifierElement$$ExternalSyntheticOutline0.m(zzfaVar10, builder10);
    }

    private zzkk() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        zzqq zzqqVar = (zzqq) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(zzb, zzqqVar.zza);
        objectEncoderContext2.add(zzc, zzqqVar.zzb);
        objectEncoderContext2.add(zzd, zzqqVar.zzc);
        objectEncoderContext2.add(zze, zzqqVar.zzd);
        objectEncoderContext2.add(zzf, zzqqVar.zze);
        objectEncoderContext2.add(zzg, (Object) null);
        objectEncoderContext2.add(zzh, (Object) null);
        objectEncoderContext2.add(zzi, (Object) null);
        objectEncoderContext2.add(zzj, (Object) null);
        objectEncoderContext2.add(zzk, (Object) null);
    }
}
