package com.google.android.gms.internal.mlkit_vision_text_common;

import android.content.Context;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.datatransport.Encoding;
import com.google.android.datatransport.Event;
import com.google.android.datatransport.Transformer;
import com.google.android.datatransport.Transport;
import com.google.android.datatransport.cct.CCTDestination;
import com.google.android.datatransport.runtime.TransportFactoryImpl;
import com.google.android.datatransport.runtime.TransportRuntime;
import com.google.firebase.components.Lazy;
import com.google.firebase.inject.Provider;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-text-recognition-common@@19.1.0 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzuk implements zzts {

    @Nullable
    public final Lazy zza;
    public final Lazy zzb;
    public final zztu zzc;

    public zzuk(Context context, zztu zztuVar) {
        this.zzc = zztuVar;
        CCTDestination cCTDestination = CCTDestination.INSTANCE;
        TransportRuntime.initialize(context);
        final TransportFactoryImpl transportFactoryImplNewFactory = TransportRuntime.getInstance().newFactory(cCTDestination);
        if (cCTDestination.getSupportedEncodings().contains(Encoding.of("json"))) {
            this.zza = new Lazy(new Provider() { // from class: com.google.android.gms.internal.mlkit_vision_text_common.zzuh
                @Override // com.google.firebase.inject.Provider
                public final Object get() {
                    return transportFactoryImplNewFactory.getTransport("FIREBASE_ML_SDK", Encoding.of("json"), new Transformer() { // from class: com.google.android.gms.internal.mlkit_vision_text_common.zzuj
                        @Override // com.google.android.datatransport.Transformer
                        public final Object apply(Object obj) {
                            return (byte[]) obj;
                        }
                    });
                }
            });
        }
        this.zzb = new Lazy(new Provider() { // from class: com.google.android.gms.internal.mlkit_vision_text_common.zzui
            @Override // com.google.firebase.inject.Provider
            public final Object get() {
                return transportFactoryImplNewFactory.getTransport("FIREBASE_ML_SDK", Encoding.of("proto"), new Transformer() { // from class: com.google.android.gms.internal.mlkit_vision_text_common.zzug
                    @Override // com.google.android.datatransport.Transformer
                    public final Object apply(Object obj) {
                        return (byte[]) obj;
                    }
                });
            }
        });
    }

    @VisibleForTesting
    public static Event zzb(zztu zztuVar, zztr zztrVar) {
        int iZza = zztuVar.zza();
        zzuf zzufVar = (zzuf) zztrVar;
        return zzufVar.zzc != 0 ? Event.ofData(zzufVar.zze(iZza)) : Event.ofTelemetry(zzufVar.zze(iZza));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_common.zzts
    public final void zza(zztr zztrVar) {
        zztu zztuVar = this.zzc;
        if (zztuVar.zza() != 0) {
            ((Transport) this.zzb.get()).send(zzb(zztuVar, zztrVar));
            return;
        }
        Lazy lazy = this.zza;
        if (lazy != null) {
            ((Transport) lazy.get()).send(zzb(zztuVar, zztrVar));
        }
    }
}
