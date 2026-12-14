package com.google.android.gms.internal.mlkit_vision_barcode;

import androidx.compose.foundation.MagnifierElement$$ExternalSyntheticOutline0;
import com.amazon.switchyard.mads.sdk.MadsConstants;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes8.dex */
public final class zzoe implements ObjectEncoder {
    static final zzoe zza = new zzoe();
    private static final FieldDescriptor zzb;
    private static final FieldDescriptor zzc;
    private static final FieldDescriptor zzd;
    private static final FieldDescriptor zze;
    private static final FieldDescriptor zzf;
    private static final FieldDescriptor zzg;

    static {
        FieldDescriptor.Builder builder = FieldDescriptor.builder(MadsConstants.JSON_APP_NAME);
        zzfa zzfaVar = new zzfa();
        zzfaVar.zza = 1;
        zzb = MagnifierElement$$ExternalSyntheticOutline0.m(zzfaVar, builder);
        FieldDescriptor.Builder builder2 = FieldDescriptor.builder("sessionId");
        zzfa zzfaVar2 = new zzfa();
        zzfaVar2.zza = 2;
        zzc = MagnifierElement$$ExternalSyntheticOutline0.m(zzfaVar2, builder2);
        FieldDescriptor.Builder builder3 = FieldDescriptor.builder("startZoomLevel");
        zzfa zzfaVar3 = new zzfa();
        zzfaVar3.zza = 3;
        zzd = MagnifierElement$$ExternalSyntheticOutline0.m(zzfaVar3, builder3);
        FieldDescriptor.Builder builder4 = FieldDescriptor.builder("endZoomLevel");
        zzfa zzfaVar4 = new zzfa();
        zzfaVar4.zza = 4;
        zze = MagnifierElement$$ExternalSyntheticOutline0.m(zzfaVar4, builder4);
        FieldDescriptor.Builder builder5 = FieldDescriptor.builder(MadsConstants.DURATION_MS);
        zzfa zzfaVar5 = new zzfa();
        zzfaVar5.zza = 5;
        zzf = MagnifierElement$$ExternalSyntheticOutline0.m(zzfaVar5, builder5);
        FieldDescriptor.Builder builder6 = FieldDescriptor.builder("predictedArea");
        zzfa zzfaVar6 = new zzfa();
        zzfaVar6.zza = 6;
        zzg = MagnifierElement$$ExternalSyntheticOutline0.m(zzfaVar6, builder6);
    }

    private zzoe() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        FieldDescriptor fieldDescriptor = zzb;
        ((zzut) obj).getClass();
        objectEncoderContext2.add(fieldDescriptor, (Object) null);
        objectEncoderContext2.add(zzc, (Object) null);
        objectEncoderContext2.add(zzd, (Object) null);
        objectEncoderContext2.add(zze, (Object) null);
        objectEncoderContext2.add(zzf, (Object) null);
        objectEncoderContext2.add(zzg, (Object) null);
    }
}
