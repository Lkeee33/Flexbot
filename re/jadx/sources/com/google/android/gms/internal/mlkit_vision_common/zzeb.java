package com.google.android.gms.internal.mlkit_vision_common;

import androidx.camera.core.impl.utils.Exif$$ExternalSyntheticOutline0;
import com.amazon.eva.core.internal.config.ConfigurationConstants;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes8.dex */
public final class zzeb implements ObjectEncoder {
    static final zzeb zza = new zzeb();
    private static final FieldDescriptor zzb;
    private static final FieldDescriptor zzc;
    private static final FieldDescriptor zzd;
    private static final FieldDescriptor zze;
    private static final FieldDescriptor zzf;
    private static final FieldDescriptor zzg;

    static {
        FieldDescriptor.Builder builder = FieldDescriptor.builder(ConfigurationConstants.AttrKeys.mode);
        zzae zzaeVar = new zzae();
        zzaeVar.zza = 1;
        zzb = Exif$$ExternalSyntheticOutline0.m(zzaeVar, builder);
        FieldDescriptor.Builder builder2 = FieldDescriptor.builder("landmark");
        zzae zzaeVar2 = new zzae();
        zzaeVar2.zza = 2;
        zzc = Exif$$ExternalSyntheticOutline0.m(zzaeVar2, builder2);
        FieldDescriptor.Builder builder3 = FieldDescriptor.builder("classification");
        zzae zzaeVar3 = new zzae();
        zzaeVar3.zza = 3;
        zzd = Exif$$ExternalSyntheticOutline0.m(zzaeVar3, builder3);
        FieldDescriptor.Builder builder4 = FieldDescriptor.builder("prominentFaceOnly");
        zzae zzaeVar4 = new zzae();
        zzaeVar4.zza = 4;
        zze = Exif$$ExternalSyntheticOutline0.m(zzaeVar4, builder4);
        FieldDescriptor.Builder builder5 = FieldDescriptor.builder("tracking");
        zzae zzaeVar5 = new zzae();
        zzaeVar5.zza = 5;
        zzf = Exif$$ExternalSyntheticOutline0.m(zzaeVar5, builder5);
        FieldDescriptor.Builder builder6 = FieldDescriptor.builder("minFaceSize");
        zzae zzaeVar6 = new zzae();
        zzaeVar6.zza = 6;
        zzg = Exif$$ExternalSyntheticOutline0.m(zzaeVar6, builder6);
    }

    private zzeb() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
