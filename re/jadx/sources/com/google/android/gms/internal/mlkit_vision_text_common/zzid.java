package com.google.android.gms.internal.mlkit_vision_text_common;

import com.amazon.switchyard.mads.sdk.MadsConstants;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.messaging.GmsRpc$$ExternalSyntheticLambda0;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-text-recognition-common@@19.1.0 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzid implements ObjectEncoder {
    static final zzid zza = new zzid();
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
        zzct zzctVar = new zzct();
        zzctVar.zza = 1;
        zzb = GmsRpc$$ExternalSyntheticLambda0.m(zzctVar, builder);
        FieldDescriptor.Builder builder2 = FieldDescriptor.builder("errorCode");
        zzct zzctVar2 = new zzct();
        zzctVar2.zza = 2;
        zzc = GmsRpc$$ExternalSyntheticLambda0.m(zzctVar2, builder2);
        FieldDescriptor.Builder builder3 = FieldDescriptor.builder("isColdCall");
        zzct zzctVar3 = new zzct();
        zzctVar3.zza = 3;
        zzd = GmsRpc$$ExternalSyntheticLambda0.m(zzctVar3, builder3);
        FieldDescriptor.Builder builder4 = FieldDescriptor.builder("autoManageModelOnBackground");
        zzct zzctVar4 = new zzct();
        zzctVar4.zza = 4;
        zze = GmsRpc$$ExternalSyntheticLambda0.m(zzctVar4, builder4);
        FieldDescriptor.Builder builder5 = FieldDescriptor.builder("autoManageModelOnLowMemory");
        zzct zzctVar5 = new zzct();
        zzctVar5.zza = 5;
        zzf = GmsRpc$$ExternalSyntheticLambda0.m(zzctVar5, builder5);
        FieldDescriptor.Builder builder6 = FieldDescriptor.builder("isNnApiEnabled");
        zzct zzctVar6 = new zzct();
        zzctVar6.zza = 6;
        zzg = GmsRpc$$ExternalSyntheticLambda0.m(zzctVar6, builder6);
        FieldDescriptor.Builder builder7 = FieldDescriptor.builder("eventsCount");
        zzct zzctVar7 = new zzct();
        zzctVar7.zza = 7;
        zzh = GmsRpc$$ExternalSyntheticLambda0.m(zzctVar7, builder7);
        FieldDescriptor.Builder builder8 = FieldDescriptor.builder("otherErrors");
        zzct zzctVar8 = new zzct();
        zzctVar8.zza = 8;
        zzi = GmsRpc$$ExternalSyntheticLambda0.m(zzctVar8, builder8);
        FieldDescriptor.Builder builder9 = FieldDescriptor.builder("remoteConfigValueForAcceleration");
        zzct zzctVar9 = new zzct();
        zzctVar9.zza = 9;
        zzj = GmsRpc$$ExternalSyntheticLambda0.m(zzctVar9, builder9);
        FieldDescriptor.Builder builder10 = FieldDescriptor.builder("isAccelerated");
        zzct zzctVar10 = new zzct();
        zzctVar10.zza = 10;
        zzk = GmsRpc$$ExternalSyntheticLambda0.m(zzctVar10, builder10);
    }

    private zzid() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        zzoj zzojVar = (zzoj) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(zzb, zzojVar.zza);
        objectEncoderContext2.add(zzc, zzojVar.zzb);
        objectEncoderContext2.add(zzd, zzojVar.zzc);
        objectEncoderContext2.add(zze, zzojVar.zzd);
        objectEncoderContext2.add(zzf, zzojVar.zze);
        objectEncoderContext2.add(zzg, (Object) null);
        objectEncoderContext2.add(zzh, (Object) null);
        objectEncoderContext2.add(zzi, (Object) null);
        objectEncoderContext2.add(zzj, (Object) null);
        objectEncoderContext2.add(zzk, (Object) null);
    }
}
