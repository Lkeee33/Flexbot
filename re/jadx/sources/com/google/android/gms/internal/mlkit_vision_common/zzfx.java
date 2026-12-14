package com.google.android.gms.internal.mlkit_vision_common;

import androidx.camera.core.impl.utils.Exif$$ExternalSyntheticOutline0;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes8.dex */
public final class zzfx implements ObjectEncoder {
    static final zzfx zza = new zzfx();
    private static final FieldDescriptor zzb;

    static {
        FieldDescriptor.Builder builder = FieldDescriptor.builder("identifiedLanguages");
        zzae zzaeVar = new zzae();
        zzaeVar.zza = 1;
        zzb = Exif$$ExternalSyntheticOutline0.m(zzaeVar, builder);
    }

    private zzfx() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
