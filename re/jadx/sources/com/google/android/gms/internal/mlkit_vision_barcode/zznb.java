package com.google.android.gms.internal.mlkit_vision_barcode;

import com.amazon.geo.routingv2.util.WayfindingUtils$$ExternalSyntheticOutline0;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes8.dex */
public final class zznb implements ObjectEncoder {
    static final zznb zza = new zznb();

    static {
        FieldDescriptor.Builder builder = FieldDescriptor.builder("identifiedLanguages");
        zzfa zzfaVar = new zzfa();
        zzfaVar.zza = 1;
        WayfindingUtils$$ExternalSyntheticOutline0.m(zzfaVar, builder);
    }

    private zznb() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
