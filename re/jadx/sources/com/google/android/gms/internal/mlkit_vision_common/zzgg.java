package com.google.android.gms.internal.mlkit_vision_common;

import androidx.camera.core.impl.utils.Exif$$ExternalSyntheticOutline0;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes8.dex */
public final class zzgg implements ObjectEncoder {
    static final zzgg zza = new zzgg();
    private static final FieldDescriptor zzb;
    private static final FieldDescriptor zzc;
    private static final FieldDescriptor zzd;
    private static final FieldDescriptor zze;
    private static final FieldDescriptor zzf;

    static {
        FieldDescriptor.Builder builder = FieldDescriptor.builder("inferenceCommonLogEvent");
        zzae zzaeVar = new zzae();
        zzaeVar.zza = 1;
        zzb = Exif$$ExternalSyntheticOutline0.m(zzaeVar, builder);
        FieldDescriptor.Builder builder2 = FieldDescriptor.builder("smartReplies");
        zzae zzaeVar2 = new zzae();
        zzaeVar2.zza = 2;
        zzc = Exif$$ExternalSyntheticOutline0.m(zzaeVar2, builder2);
        FieldDescriptor.Builder builder3 = FieldDescriptor.builder("resultStatus");
        zzae zzaeVar3 = new zzae();
        zzaeVar3.zza = 3;
        zzd = Exif$$ExternalSyntheticOutline0.m(zzaeVar3, builder3);
        FieldDescriptor.Builder builder4 = FieldDescriptor.builder("suggestionsCount");
        zzae zzaeVar4 = new zzae();
        zzaeVar4.zza = 4;
        zze = Exif$$ExternalSyntheticOutline0.m(zzaeVar4, builder4);
        FieldDescriptor.Builder builder5 = FieldDescriptor.builder("blacklistErrorCode");
        zzae zzaeVar5 = new zzae();
        zzaeVar5.zza = 5;
        zzf = Exif$$ExternalSyntheticOutline0.m(zzaeVar5, builder5);
    }

    private zzgg() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
