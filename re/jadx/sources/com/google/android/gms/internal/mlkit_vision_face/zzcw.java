package com.google.android.gms.internal.mlkit_vision_face;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.media3.muxer.ByteBufferAllocator$$ExternalSyntheticLambda0;
import androidx.work.WorkInfo;
import com.google.firebase.encoders.EncodingException;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.encoders.ValueEncoder;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-face-detection@@17.1.0 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzcw implements ObjectEncoderContext {
    private static final Charset zza = Charset.forName("UTF-8");
    private static final FieldDescriptor zzb;
    private static final FieldDescriptor zzc;
    private static final ObjectEncoder zzd;
    public OutputStream zze;
    public final HashMap zzf;
    public final HashMap zzg;
    public final ObjectEncoder zzh;
    public final zzda zzi = new zzda(this);

    static {
        FieldDescriptor.Builder builder = FieldDescriptor.builder("key");
        zzcq zzcqVar = new zzcq();
        zzcqVar.zza = 1;
        zzb = ByteBufferAllocator$$ExternalSyntheticLambda0.m(zzcqVar, builder);
        FieldDescriptor.Builder builder2 = FieldDescriptor.builder("value");
        zzcq zzcqVar2 = new zzcq();
        zzcqVar2.zza = 2;
        zzc = ByteBufferAllocator$$ExternalSyntheticLambda0.m(zzcqVar2, builder2);
        zzd = new ObjectEncoder() { // from class: com.google.android.gms.internal.mlkit_vision_face.zzcv
            @Override // com.google.firebase.encoders.Encoder
            public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
                zzcw.zzg((Map.Entry) obj, objectEncoderContext);
            }
        };
    }

    public zzcw(ByteArrayOutputStream byteArrayOutputStream, HashMap map, HashMap map2, ObjectEncoder objectEncoder) {
        this.zze = byteArrayOutputStream;
        this.zzf = map;
        this.zzg = map2;
        this.zzh = objectEncoder;
    }

    public static /* synthetic */ void zzg(Map.Entry entry, ObjectEncoderContext objectEncoderContext) throws IOException {
        objectEncoderContext.add(zzb, entry.getKey());
        objectEncoderContext.add(zzc, entry.getValue());
    }

    private static int zzh(FieldDescriptor fieldDescriptor) {
        zzcu zzcuVar = (zzcu) fieldDescriptor.getProperty(zzcu.class);
        if (zzcuVar != null) {
            return ((zzcp) zzcuVar).zza;
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    private static zzcu zzj(FieldDescriptor fieldDescriptor) {
        zzcu zzcuVar = (zzcu) fieldDescriptor.getProperty(zzcu.class);
        if (zzcuVar != null) {
            return zzcuVar;
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    private static ByteBuffer zzm(int i2) {
        return ByteBuffer.allocate(i2).order(ByteOrder.LITTLE_ENDIAN);
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    @NonNull
    public final /* synthetic */ ObjectEncoderContext add(@NonNull FieldDescriptor fieldDescriptor, int i2) throws IOException {
        zzd$2(fieldDescriptor, i2, true);
        return this;
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    @NonNull
    public final /* synthetic */ ObjectEncoderContext add(@NonNull FieldDescriptor fieldDescriptor, long j2) throws IOException {
        zze$2(fieldDescriptor, j2, true);
        return this;
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    @NonNull
    public final ObjectEncoderContext add(@NonNull FieldDescriptor fieldDescriptor, @Nullable Object obj) throws IOException {
        zzc(fieldDescriptor, obj, true);
        return this;
    }

    public final void zzc(@NonNull FieldDescriptor fieldDescriptor, @Nullable Object obj, boolean z2) throws IOException {
        if (obj == null) {
            return;
        }
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (z2 && charSequence.length() == 0) {
                return;
            }
            zzn$2((zzh(fieldDescriptor) << 3) | 2);
            byte[] bytes = charSequence.toString().getBytes(zza);
            zzn$2(bytes.length);
            this.zze.write(bytes);
            return;
        }
        if (obj instanceof Collection) {
            Iterator it = ((Collection) obj).iterator();
            while (it.hasNext()) {
                zzc(fieldDescriptor, it.next(), false);
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                zzk$2(zzd, fieldDescriptor, (Map.Entry) it2.next(), false);
            }
            return;
        }
        if (obj instanceof Double) {
            double dDoubleValue = ((Double) obj).doubleValue();
            if (z2 && dDoubleValue == 0.0d) {
                return;
            }
            zzn$2((zzh(fieldDescriptor) << 3) | 1);
            this.zze.write(zzm(8).putDouble(dDoubleValue).array());
            return;
        }
        if (obj instanceof Float) {
            float fFloatValue = ((Float) obj).floatValue();
            if (z2 && fFloatValue == 0.0f) {
                return;
            }
            zzn$2((zzh(fieldDescriptor) << 3) | 5);
            this.zze.write(zzm(4).putFloat(fFloatValue).array());
            return;
        }
        if (obj instanceof Number) {
            zze$2(fieldDescriptor, ((Number) obj).longValue(), z2);
            return;
        }
        if (obj instanceof Boolean) {
            zzd$2(fieldDescriptor, ((Boolean) obj).booleanValue() ? 1 : 0, z2);
            return;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            if (z2 && bArr.length == 0) {
                return;
            }
            zzn$2((zzh(fieldDescriptor) << 3) | 2);
            zzn$2(bArr.length);
            this.zze.write(bArr);
            return;
        }
        ObjectEncoder objectEncoder = (ObjectEncoder) this.zzf.get(obj.getClass());
        if (objectEncoder != null) {
            zzk$2(objectEncoder, fieldDescriptor, obj, z2);
            return;
        }
        ValueEncoder valueEncoder = (ValueEncoder) this.zzg.get(obj.getClass());
        if (valueEncoder != null) {
            zzda zzdaVar = this.zzi;
            zzdaVar.zza = false;
            zzdaVar.zzc = fieldDescriptor;
            zzdaVar.zzb = z2;
            valueEncoder.encode(obj, zzdaVar);
            return;
        }
        if (obj instanceof zzcs) {
            zzd$2(fieldDescriptor, ((zzcs) obj).zza(), true);
        } else if (obj instanceof Enum) {
            zzd$2(fieldDescriptor, ((Enum) obj).ordinal(), true);
        } else {
            zzk$2(this.zzh, fieldDescriptor, obj, z2);
        }
    }

    public final void zzd$2(@NonNull FieldDescriptor fieldDescriptor, int i2, boolean z2) throws IOException {
        if (z2 && i2 == 0) {
            return;
        }
        zzcu zzcuVarZzj = zzj(fieldDescriptor);
        zzct zzctVar = zzct.DEFAULT;
        zzcp zzcpVar = (zzcp) zzcuVarZzj;
        int iOrdinal = zzcpVar.zzb.ordinal();
        if (iOrdinal == 0) {
            zzn$2(zzcpVar.zza << 3);
            zzn$2(i2);
        } else if (iOrdinal == 1) {
            zzn$2(zzcpVar.zza << 3);
            zzn$2((i2 + i2) ^ (i2 >> 31));
        } else {
            if (iOrdinal != 2) {
                return;
            }
            zzn$2((zzcpVar.zza << 3) | 5);
            this.zze.write(zzm(4).putInt(i2).array());
        }
    }

    public final void zze$2(@NonNull FieldDescriptor fieldDescriptor, long j2, boolean z2) throws IOException {
        if (z2 && j2 == 0) {
            return;
        }
        zzcu zzcuVarZzj = zzj(fieldDescriptor);
        zzct zzctVar = zzct.DEFAULT;
        zzcp zzcpVar = (zzcp) zzcuVarZzj;
        int iOrdinal = zzcpVar.zzb.ordinal();
        if (iOrdinal == 0) {
            zzn$2(zzcpVar.zza << 3);
            zzo$2(j2);
        } else if (iOrdinal == 1) {
            zzn$2(zzcpVar.zza << 3);
            zzo$2((j2 >> 63) ^ (j2 + j2));
        } else {
            if (iOrdinal != 2) {
                return;
            }
            zzn$2((zzcpVar.zza << 3) | 1);
            this.zze.write(zzm(8).putLong(j2).array());
        }
    }

    public final void zzk$2(ObjectEncoder objectEncoder, FieldDescriptor fieldDescriptor, Object obj, boolean z2) throws IOException {
        zzcr zzcrVar = new zzcr();
        try {
            OutputStream outputStream = this.zze;
            this.zze = zzcrVar;
            try {
                objectEncoder.encode(obj, this);
                this.zze = outputStream;
                long j2 = zzcrVar.zza;
                zzcrVar.close();
                if (z2 && j2 == 0) {
                    return;
                }
                zzn$2((zzh(fieldDescriptor) << 3) | 2);
                zzo$2(j2);
                objectEncoder.encode(obj, this);
            } catch (Throwable th) {
                this.zze = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                zzcrVar.close();
            } catch (Throwable th3) {
                try {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th3);
                } catch (Exception unused) {
                }
            }
            throw th2;
        }
    }

    public final void zzn$2(int i2) throws IOException {
        while ((i2 & WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT) != 0) {
            this.zze.write((i2 & 127) | 128);
            i2 >>>= 7;
        }
        this.zze.write(i2 & 127);
    }

    public final void zzo$2(long j2) throws IOException {
        while (((-128) & j2) != 0) {
            this.zze.write((((int) j2) & 127) | 128);
            j2 >>>= 7;
        }
        this.zze.write(((int) j2) & 127);
    }
}
