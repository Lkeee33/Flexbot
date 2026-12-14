package com.google.android.gms.internal.mlkit_vision_face;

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

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-face-detection@@17.1.0 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzok implements zzob {

    @Nullable
    public final Lazy zza;
    public final Lazy zzb;
    public final zznt zzc;

    public zzok(Context context, zznt zzntVar) {
        this.zzc = zzntVar;
        CCTDestination cCTDestination = CCTDestination.INSTANCE;
        TransportRuntime.initialize(context);
        final TransportFactoryImpl transportFactoryImplNewFactory = TransportRuntime.getInstance().newFactory(cCTDestination);
        if (cCTDestination.getSupportedEncodings().contains(Encoding.of("json"))) {
            this.zza = new Lazy(new Provider() { // from class: com.google.android.gms.internal.mlkit_vision_face.zzoh
                @Override // com.google.firebase.inject.Provider
                public final Object get() {
                    return transportFactoryImplNewFactory.getTransport("FIREBASE_ML_SDK", Encoding.of("json"), new Transformer() { // from class: com.google.android.gms.internal.mlkit_vision_face.zzoj
                        @Override // com.google.android.datatransport.Transformer
                        public final Object apply(Object obj) {
                            return (byte[]) obj;
                        }
                    });
                }
            });
        }
        this.zzb = new Lazy(new Provider() { // from class: com.google.android.gms.internal.mlkit_vision_face.zzoi
            @Override // com.google.firebase.inject.Provider
            public final Object get() {
                return transportFactoryImplNewFactory.getTransport("FIREBASE_ML_SDK", Encoding.of("proto"), new Transformer() { // from class: com.google.android.gms.internal.mlkit_vision_face.zzog
                    @Override // com.google.android.datatransport.Transformer
                    public final Object apply(Object obj) {
                        return (byte[]) obj;
                    }
                });
            }
        });
    }

    @VisibleForTesting
    public static Event zzb(zznt zzntVar, zznr zznrVar) {
        int iZza = zzntVar.zza();
        zzof zzofVar = (zzof) zznrVar;
        return zzofVar.zzc != 0 ? Event.ofData(zzofVar.zze(iZza)) : Event.ofTelemetry(zzofVar.zze(iZza));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face.zzob
    public final void zza(zznr zznrVar) {
        zznt zzntVar = this.zzc;
        if (zzntVar.zza() != 0) {
            ((Transport) this.zzb.get()).send(zzb(zzntVar, zznrVar));
            return;
        }
        Lazy lazy = this.zza;
        if (lazy != null) {
            ((Transport) lazy.get()).send(zzb(zzntVar, zznrVar));
        }
    }
}
