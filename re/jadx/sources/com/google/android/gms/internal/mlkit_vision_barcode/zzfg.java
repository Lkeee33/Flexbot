package com.google.android.gms.internal.mlkit_vision_barcode;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.compose.foundation.MagnifierElement$$ExternalSyntheticOutline0;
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

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes8.dex */
public final class zzfg implements ObjectEncoderContext {
    private static final Charset zza = Charset.forName("UTF-8");
    private static final FieldDescriptor zzb;
    private static final FieldDescriptor zzc;
    private static final ObjectEncoder zzd;
    public OutputStream zze;
    public final HashMap zzf;
    public final HashMap zzg;
    public final ObjectEncoder zzh;
    public final zzfk zzi = new zzfk(this);

    static {
        FieldDescriptor.Builder builder = FieldDescriptor.builder("key");
        zzfa zzfaVar = new zzfa();
        zzfaVar.zza = 1;
        zzb = MagnifierElement$$ExternalSyntheticOutline0.m(zzfaVar, builder);
        FieldDescriptor.Builder builder2 = FieldDescriptor.builder("value");
        zzfa zzfaVar2 = new zzfa();
        zzfaVar2.zza = 2;
        zzc = MagnifierElement$$ExternalSyntheticOutline0.m(zzfaVar2, builder2);
        zzd = new ObjectEncoder() { // from class: com.google.android.gms.internal.mlkit_vision_barcode.zzff
            @Override // com.google.firebase.encoders.Encoder
            public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
                zzfg.zzg((Map.Entry) obj, objectEncoderContext);
            }
        };
    }

    public zzfg(ByteArrayOutputStream byteArrayOutputStream, HashMap map, HashMap map2, ObjectEncoder objectEncoder) {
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
        zzfe zzfeVar = (zzfe) fieldDescriptor.getProperty(zzfe.class);
        if (zzfeVar != null) {
            return ((zzez) zzfeVar).zza;
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    private static zzfe zzj(FieldDescriptor fieldDescriptor) {
        zzfe zzfeVar = (zzfe) fieldDescriptor.getProperty(zzfe.class);
        if (zzfeVar != null) {
            return zzfeVar;
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    private static ByteBuffer zzm(int i2) {
        return ByteBuffer.allocate(i2).order(ByteOrder.LITTLE_ENDIAN);
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    @NonNull
    public final /* synthetic */ ObjectEncoderContext add(@NonNull FieldDescriptor fieldDescriptor, int i2) throws IOException {
        zzd(fieldDescriptor, i2, true);
        return this;
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    @NonNull
    public final /* synthetic */ ObjectEncoderContext add(@NonNull FieldDescriptor fieldDescriptor, long j2) throws IOException {
        zze(fieldDescriptor, j2, true);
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
            zzn((zzh(fieldDescriptor) << 3) | 2);
            byte[] bytes = charSequence.toString().getBytes(zza);
            zzn(bytes.length);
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
                zzk(zzd, fieldDescriptor, (Map.Entry) it2.next(), false);
            }
            return;
        }
        if (obj instanceof Double) {
            double dDoubleValue = ((Double) obj).doubleValue();
            if (z2 && dDoubleValue == 0.0d) {
                return;
            }
            zzn((zzh(fieldDescriptor) << 3) | 1);
            this.zze.write(zzm(8).putDouble(dDoubleValue).array());
            return;
        }
        if (obj instanceof Float) {
            float fFloatValue = ((Float) obj).floatValue();
            if (z2 && fFloatValue == 0.0f) {
                return;
            }
            zzn((zzh(fieldDescriptor) << 3) | 5);
            this.zze.write(zzm(4).putFloat(fFloatValue).array());
            return;
        }
        if (obj instanceof Number) {
            zze(fieldDescriptor, ((Number) obj).longValue(), z2);
            return;
        }
        if (obj instanceof Boolean) {
            zzd(fieldDescriptor, ((Boolean) obj).booleanValue() ? 1 : 0, z2);
            return;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            if (z2 && bArr.length == 0) {
                return;
            }
            zzn((zzh(fieldDescriptor) << 3) | 2);
            zzn(bArr.length);
            this.zze.write(bArr);
            return;
        }
        ObjectEncoder objectEncoder = (ObjectEncoder) this.zzf.get(obj.getClass());
        if (objectEncoder != null) {
            zzk(objectEncoder, fieldDescriptor, obj, z2);
            return;
        }
        ValueEncoder valueEncoder = (ValueEncoder) this.zzg.get(obj.getClass());
        if (valueEncoder != null) {
            zzfk zzfkVar = this.zzi;
            zzfkVar.zza = false;
            zzfkVar.zzc = fieldDescriptor;
            zzfkVar.zzb = z2;
            valueEncoder.encode(obj, zzfkVar);
            return;
        }
        if (obj instanceof zzfc) {
            zzd(fieldDescriptor, ((zzfc) obj).zza(), true);
        } else if (obj instanceof Enum) {
            zzd(fieldDescriptor, ((Enum) obj).ordinal(), true);
        } else {
            zzk(this.zzh, fieldDescriptor, obj, z2);
        }
    }

    public final void zzd(@NonNull FieldDescriptor fieldDescriptor, int i2, boolean z2) throws IOException {
        if (z2 && i2 == 0) {
            return;
        }
        zzez zzezVar = (zzez) zzj(fieldDescriptor);
        int iOrdinal = zzezVar.zzb.ordinal();
        if (iOrdinal == 0) {
            zzn(zzezVar.zza << 3);
            zzn(i2);
        } else if (iOrdinal == 1) {
            zzn(zzezVar.zza << 3);
            zzn((i2 + i2) ^ (i2 >> 31));
        } else {
            if (iOrdinal != 2) {
                return;
            }
            zzn((zzezVar.zza << 3) | 5);
            this.zze.write(zzm(4).putInt(i2).array());
        }
    }

    public final void zze(@NonNull FieldDescriptor fieldDescriptor, long j2, boolean z2) throws IOException {
        if (z2 && j2 == 0) {
            return;
        }
        zzez zzezVar = (zzez) zzj(fieldDescriptor);
        int iOrdinal = zzezVar.zzb.ordinal();
        if (iOrdinal == 0) {
            zzn(zzezVar.zza << 3);
            zzo(j2);
        } else if (iOrdinal == 1) {
            zzn(zzezVar.zza << 3);
            zzo((j2 >> 63) ^ (j2 + j2));
        } else {
            if (iOrdinal != 2) {
                return;
            }
            zzn((zzezVar.zza << 3) | 1);
            this.zze.write(zzm(8).putLong(j2).array());
        }
    }

    public final void zzk(ObjectEncoder objectEncoder, FieldDescriptor fieldDescriptor, Object obj, boolean z2) throws IOException {
        zzfb zzfbVar = new zzfb();
        try {
            OutputStream outputStream = this.zze;
            this.zze = zzfbVar;
            try {
                objectEncoder.encode(obj, this);
                this.zze = outputStream;
                long j2 = zzfbVar.zza;
                zzfbVar.close();
                if (z2 && j2 == 0) {
                    return;
                }
                zzn((zzh(fieldDescriptor) << 3) | 2);
                zzo(j2);
                objectEncoder.encode(obj, this);
            } catch (Throwable th) {
                this.zze = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                zzfbVar.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public final void zzn(int i2) throws IOException {
        while (true) {
            int i3 = i2 & 127;
            if ((i2 & WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT) == 0) {
                this.zze.write(i3);
                return;
            } else {
                this.zze.write(i3 | 128);
                i2 >>>= 7;
            }
        }
    }

    public final void zzo(long j2) throws IOException {
        while (true) {
            int i2 = ((int) j2) & 127;
            if (((-128) & j2) == 0) {
                this.zze.write(i2);
                return;
            } else {
                this.zze.write(i2 | 128);
                j2 >>>= 7;
            }
        }
    }
}
