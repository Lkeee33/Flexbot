package com.google.android.gms.internal.mlkit_vision_common;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.impl.utils.Exif$$ExternalSyntheticOutline0;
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

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes8.dex */
public final class zzak implements ObjectEncoderContext {
    private static final Charset zza = Charset.forName("UTF-8");
    private static final FieldDescriptor zzb;
    private static final FieldDescriptor zzc;
    private static final ObjectEncoder zzd;
    public OutputStream zze;
    public final HashMap zzf;
    public final HashMap zzg;
    public final ObjectEncoder zzh;
    public final zzao zzi = new zzao(this);

    static {
        FieldDescriptor.Builder builder = FieldDescriptor.builder("key");
        zzae zzaeVar = new zzae();
        zzaeVar.zza = 1;
        zzb = Exif$$ExternalSyntheticOutline0.m(zzaeVar, builder);
        FieldDescriptor.Builder builder2 = FieldDescriptor.builder("value");
        zzae zzaeVar2 = new zzae();
        zzaeVar2.zza = 2;
        zzc = Exif$$ExternalSyntheticOutline0.m(zzaeVar2, builder2);
        zzd = new ObjectEncoder() { // from class: com.google.android.gms.internal.mlkit_vision_common.zzaj
            @Override // com.google.firebase.encoders.Encoder
            public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
                zzak.zzg((Map.Entry) obj, objectEncoderContext);
            }
        };
    }

    public zzak(ByteArrayOutputStream byteArrayOutputStream, HashMap map, HashMap map2, ObjectEncoder objectEncoder) {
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
        zzai zzaiVar = (zzai) fieldDescriptor.getProperty(zzai.class);
        if (zzaiVar != null) {
            return ((zzad) zzaiVar).zza;
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    private static zzai zzj(FieldDescriptor fieldDescriptor) {
        zzai zzaiVar = (zzai) fieldDescriptor.getProperty(zzai.class);
        if (zzaiVar != null) {
            return zzaiVar;
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    private static ByteBuffer zzm(int i2) {
        return ByteBuffer.allocate(i2).order(ByteOrder.LITTLE_ENDIAN);
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    @NonNull
    public final /* synthetic */ ObjectEncoderContext add(@NonNull FieldDescriptor fieldDescriptor, int i2) throws IOException {
        zzd$1(fieldDescriptor, i2, true);
        return this;
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    @NonNull
    public final /* synthetic */ ObjectEncoderContext add(@NonNull FieldDescriptor fieldDescriptor, long j2) throws IOException {
        zze$1(fieldDescriptor, j2, true);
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
            zzn$1((zzh(fieldDescriptor) << 3) | 2);
            byte[] bytes = charSequence.toString().getBytes(zza);
            zzn$1(bytes.length);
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
                zzk$1(zzd, fieldDescriptor, (Map.Entry) it2.next(), false);
            }
            return;
        }
        if (obj instanceof Double) {
            double dDoubleValue = ((Double) obj).doubleValue();
            if (z2 && dDoubleValue == 0.0d) {
                return;
            }
            zzn$1((zzh(fieldDescriptor) << 3) | 1);
            this.zze.write(zzm(8).putDouble(dDoubleValue).array());
            return;
        }
        if (obj instanceof Float) {
            float fFloatValue = ((Float) obj).floatValue();
            if (z2 && fFloatValue == 0.0f) {
                return;
            }
            zzn$1((zzh(fieldDescriptor) << 3) | 5);
            this.zze.write(zzm(4).putFloat(fFloatValue).array());
            return;
        }
        if (obj instanceof Number) {
            zze$1(fieldDescriptor, ((Number) obj).longValue(), z2);
            return;
        }
        if (obj instanceof Boolean) {
            zzd$1(fieldDescriptor, ((Boolean) obj).booleanValue() ? 1 : 0, z2);
            return;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            if (z2 && bArr.length == 0) {
                return;
            }
            zzn$1((zzh(fieldDescriptor) << 3) | 2);
            zzn$1(bArr.length);
            this.zze.write(bArr);
            return;
        }
        ObjectEncoder objectEncoder = (ObjectEncoder) this.zzf.get(obj.getClass());
        if (objectEncoder != null) {
            zzk$1(objectEncoder, fieldDescriptor, obj, z2);
            return;
        }
        ValueEncoder valueEncoder = (ValueEncoder) this.zzg.get(obj.getClass());
        if (valueEncoder != null) {
            zzao zzaoVar = this.zzi;
            zzaoVar.zza = false;
            zzaoVar.zzc = fieldDescriptor;
            zzaoVar.zzb = z2;
            valueEncoder.encode(obj, zzaoVar);
            return;
        }
        if (obj instanceof zzag) {
            zzd$1(fieldDescriptor, ((zzag) obj).zza(), true);
        } else if (obj instanceof Enum) {
            zzd$1(fieldDescriptor, ((Enum) obj).ordinal(), true);
        } else {
            zzk$1(this.zzh, fieldDescriptor, obj, z2);
        }
    }

    public final void zzd$1(@NonNull FieldDescriptor fieldDescriptor, int i2, boolean z2) throws IOException {
        if (z2 && i2 == 0) {
            return;
        }
        zzai zzaiVarZzj = zzj(fieldDescriptor);
        zzah zzahVar = zzah.DEFAULT;
        zzad zzadVar = (zzad) zzaiVarZzj;
        int iOrdinal = zzadVar.zzb.ordinal();
        if (iOrdinal == 0) {
            zzn$1(zzadVar.zza << 3);
            zzn$1(i2);
        } else if (iOrdinal == 1) {
            zzn$1(zzadVar.zza << 3);
            zzn$1((i2 + i2) ^ (i2 >> 31));
        } else {
            if (iOrdinal != 2) {
                return;
            }
            zzn$1((zzadVar.zza << 3) | 5);
            this.zze.write(zzm(4).putInt(i2).array());
        }
    }

    public final void zze$1(@NonNull FieldDescriptor fieldDescriptor, long j2, boolean z2) throws IOException {
        if (z2 && j2 == 0) {
            return;
        }
        zzai zzaiVarZzj = zzj(fieldDescriptor);
        zzah zzahVar = zzah.DEFAULT;
        zzad zzadVar = (zzad) zzaiVarZzj;
        int iOrdinal = zzadVar.zzb.ordinal();
        if (iOrdinal == 0) {
            zzn$1(zzadVar.zza << 3);
            zzo$1(j2);
        } else if (iOrdinal == 1) {
            zzn$1(zzadVar.zza << 3);
            zzo$1((j2 >> 63) ^ (j2 + j2));
        } else {
            if (iOrdinal != 2) {
                return;
            }
            zzn$1((zzadVar.zza << 3) | 1);
            this.zze.write(zzm(8).putLong(j2).array());
        }
    }

    public final void zzk$1(ObjectEncoder objectEncoder, FieldDescriptor fieldDescriptor, Object obj, boolean z2) throws IOException {
        zzaf zzafVar = new zzaf();
        try {
            OutputStream outputStream = this.zze;
            this.zze = zzafVar;
            try {
                objectEncoder.encode(obj, this);
                this.zze = outputStream;
                long j2 = zzafVar.zza;
                zzafVar.close();
                if (z2 && j2 == 0) {
                    return;
                }
                zzn$1((zzh(fieldDescriptor) << 3) | 2);
                zzo$1(j2);
                objectEncoder.encode(obj, this);
            } catch (Throwable th) {
                this.zze = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                zzafVar.close();
            } catch (Throwable th3) {
                try {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th3);
                } catch (Exception unused) {
                }
            }
            throw th2;
        }
    }

    public final void zzn$1(int i2) throws IOException {
        while ((i2 & WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT) != 0) {
            this.zze.write((i2 & 127) | 128);
            i2 >>>= 7;
        }
        this.zze.write(i2 & 127);
    }

    public final void zzo$1(long j2) throws IOException {
        while (((-128) & j2) != 0) {
            this.zze.write((((int) j2) & 127) | 128);
            j2 >>>= 7;
        }
        this.zze.write(((int) j2) & 127);
    }
}
