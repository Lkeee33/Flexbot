package com.google.android.gms.internal.clearcut;

import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import libcore.io.Memory;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes8.dex */
public final class zzfd {
    private static final Logger logger = Logger.getLogger(zzfd.class.getName());
    private static final Class<?> zzfb;
    private static final boolean zzfy;
    private static final Unsafe zzmh;
    private static final boolean zzpg;
    private static final boolean zzph;
    private static final zzd zzpi;
    private static final boolean zzpj;
    private static final long zzpk;
    private static final long zzpl;
    private static final long zzpm;
    private static final long zzpn;
    private static final long zzpo;
    private static final long zzpp;
    private static final long zzpq;
    private static final long zzpr;
    private static final long zzps;
    private static final long zzpt;
    private static final long zzpu;
    private static final long zzpv;
    private static final long zzpw;
    private static final long zzpx;
    private static final long zzpy;
    private static final boolean zzpz;

    public static final class zza extends zzd {
        @Override // com.google.android.gms.internal.clearcut.zzfd.zzd
        public final void zza(long j2, byte b2) {
            Memory.pokeByte((int) j2, b2);
        }

        @Override // com.google.android.gms.internal.clearcut.zzfd.zzd
        public final void zza(Object obj, long j2, double d2) {
            zza(obj, j2, Double.doubleToLongBits(d2));
        }

        @Override // com.google.android.gms.internal.clearcut.zzfd.zzd
        public final void zza(Object obj, long j2, float f2) {
            zza(obj, j2, Float.floatToIntBits(f2));
        }

        @Override // com.google.android.gms.internal.clearcut.zzfd.zzd
        public final void zza(Object obj, long j2, boolean z2) {
            if (zzfd.zzpz) {
                zzfd.zzb(obj, j2, z2);
            } else {
                zzfd.zzc(obj, j2, z2);
            }
        }

        @Override // com.google.android.gms.internal.clearcut.zzfd.zzd
        public final void zza(byte[] bArr, long j2, long j3, long j4) {
            Memory.pokeByteArray((int) j3, bArr, (int) j2, (int) j4);
        }

        @Override // com.google.android.gms.internal.clearcut.zzfd.zzd
        public final void zze(Object obj, long j2, byte b2) {
            if (zzfd.zzpz) {
                zzfd.zza(obj, j2, b2);
            } else {
                zzfd.zzb(obj, j2, b2);
            }
        }

        @Override // com.google.android.gms.internal.clearcut.zzfd.zzd
        public final boolean zzl(Object obj, long j2) {
            return zzfd.zzpz ? zzfd.zzr(obj, j2) : zzfd.zzs(obj, j2);
        }

        @Override // com.google.android.gms.internal.clearcut.zzfd.zzd
        public final float zzm(Object obj, long j2) {
            return Float.intBitsToFloat(zzj(obj, j2));
        }

        @Override // com.google.android.gms.internal.clearcut.zzfd.zzd
        public final double zzn(Object obj, long j2) {
            return Double.longBitsToDouble(zzk(obj, j2));
        }

        @Override // com.google.android.gms.internal.clearcut.zzfd.zzd
        public final byte zzx(long j2, Object obj) {
            return zzfd.zzpz ? zzfd.zzp(obj, j2) : zzfd.zzq(obj, j2);
        }
    }

    public static final class zzb extends zzd {
        @Override // com.google.android.gms.internal.clearcut.zzfd.zzd
        public final void zza(long j2, byte b2) {
            Memory.pokeByte(j2, b2);
        }

        @Override // com.google.android.gms.internal.clearcut.zzfd.zzd
        public final void zza(Object obj, long j2, double d2) {
            zza(obj, j2, Double.doubleToLongBits(d2));
        }

        @Override // com.google.android.gms.internal.clearcut.zzfd.zzd
        public final void zza(Object obj, long j2, float f2) {
            zza(obj, j2, Float.floatToIntBits(f2));
        }

        @Override // com.google.android.gms.internal.clearcut.zzfd.zzd
        public final void zza(Object obj, long j2, boolean z2) {
            if (zzfd.zzpz) {
                zzfd.zzb(obj, j2, z2);
            } else {
                zzfd.zzc(obj, j2, z2);
            }
        }

        @Override // com.google.android.gms.internal.clearcut.zzfd.zzd
        public final void zza(byte[] bArr, long j2, long j3, long j4) {
            Memory.pokeByteArray(j3, bArr, (int) j2, (int) j4);
        }

        @Override // com.google.android.gms.internal.clearcut.zzfd.zzd
        public final void zze(Object obj, long j2, byte b2) {
            if (zzfd.zzpz) {
                zzfd.zza(obj, j2, b2);
            } else {
                zzfd.zzb(obj, j2, b2);
            }
        }

        @Override // com.google.android.gms.internal.clearcut.zzfd.zzd
        public final boolean zzl(Object obj, long j2) {
            return zzfd.zzpz ? zzfd.zzr(obj, j2) : zzfd.zzs(obj, j2);
        }

        @Override // com.google.android.gms.internal.clearcut.zzfd.zzd
        public final float zzm(Object obj, long j2) {
            return Float.intBitsToFloat(zzj(obj, j2));
        }

        @Override // com.google.android.gms.internal.clearcut.zzfd.zzd
        public final double zzn(Object obj, long j2) {
            return Double.longBitsToDouble(zzk(obj, j2));
        }

        @Override // com.google.android.gms.internal.clearcut.zzfd.zzd
        public final byte zzx(long j2, Object obj) {
            return zzfd.zzpz ? zzfd.zzp(obj, j2) : zzfd.zzq(obj, j2);
        }
    }

    public static final class zzc extends zzd {
        @Override // com.google.android.gms.internal.clearcut.zzfd.zzd
        public final void zza(long j2, byte b2) {
            this.zzqa.putByte(j2, b2);
        }

        @Override // com.google.android.gms.internal.clearcut.zzfd.zzd
        public final void zza(Object obj, long j2, double d2) {
            this.zzqa.putDouble(obj, j2, d2);
        }

        @Override // com.google.android.gms.internal.clearcut.zzfd.zzd
        public final void zza(Object obj, long j2, float f2) {
            this.zzqa.putFloat(obj, j2, f2);
        }

        @Override // com.google.android.gms.internal.clearcut.zzfd.zzd
        public final void zza(Object obj, long j2, boolean z2) {
            this.zzqa.putBoolean(obj, j2, z2);
        }

        @Override // com.google.android.gms.internal.clearcut.zzfd.zzd
        public final void zza(byte[] bArr, long j2, long j3, long j4) {
            this.zzqa.copyMemory(bArr, zzfd.zzpk + j2, (Object) null, j3, j4);
        }

        @Override // com.google.android.gms.internal.clearcut.zzfd.zzd
        public final void zze(Object obj, long j2, byte b2) {
            this.zzqa.putByte(obj, j2, b2);
        }

        @Override // com.google.android.gms.internal.clearcut.zzfd.zzd
        public final boolean zzl(Object obj, long j2) {
            return this.zzqa.getBoolean(obj, j2);
        }

        @Override // com.google.android.gms.internal.clearcut.zzfd.zzd
        public final float zzm(Object obj, long j2) {
            return this.zzqa.getFloat(obj, j2);
        }

        @Override // com.google.android.gms.internal.clearcut.zzfd.zzd
        public final double zzn(Object obj, long j2) {
            return this.zzqa.getDouble(obj, j2);
        }

        @Override // com.google.android.gms.internal.clearcut.zzfd.zzd
        public final byte zzx(long j2, Object obj) {
            return this.zzqa.getByte(obj, j2);
        }
    }

    public static abstract class zzd {
        public final Unsafe zzqa;

        public zzd(Unsafe unsafe) {
            this.zzqa = unsafe;
        }

        public final long zza(Field field) {
            return this.zzqa.objectFieldOffset(field);
        }

        public abstract void zza(long j2, byte b2);

        public abstract void zza(Object obj, long j2, double d2);

        public abstract void zza(Object obj, long j2, float f2);

        public final void zza(Object obj, long j2, int i2) {
            this.zzqa.putInt(obj, j2, i2);
        }

        public final void zza(Object obj, long j2, long j3) {
            this.zzqa.putLong(obj, j2, j3);
        }

        public abstract void zza(Object obj, long j2, boolean z2);

        public abstract void zza(byte[] bArr, long j2, long j3, long j4);

        public abstract void zze(Object obj, long j2, byte b2);

        public final int zzj(Object obj, long j2) {
            return this.zzqa.getInt(obj, j2);
        }

        public final long zzk(Object obj, long j2) {
            return this.zzqa.getLong(obj, j2);
        }

        public abstract boolean zzl(Object obj, long j2);

        public abstract float zzm(Object obj, long j2);

        public abstract double zzn(Object obj, long j2);

        public abstract byte zzx(long j2, Object obj);
    }

    /* JADX WARN: Code duplicated, block: B:4:0x002b  */
    static {
        zzd zzcVar;
        Unsafe unsafeZzef = zzef();
        zzmh = unsafeZzef;
        zzfb = zzaw.zzy();
        boolean zZzi = zzi(Long.TYPE);
        zzpg = zZzi;
        boolean zZzi2 = zzi(Integer.TYPE);
        zzph = zZzi2;
        Field field = null;
        if (unsafeZzef == null) {
            zzcVar = null;
        } else if (!zzaw.zzx()) {
            zzcVar = new zzc(unsafeZzef);
        } else if (zZzi) {
            zzcVar = new zzb(unsafeZzef);
        } else if (zZzi2) {
            zzcVar = new zza(unsafeZzef);
        } else {
            zzcVar = null;
        }
        zzpi = zzcVar;
        zzpj = zzeh();
        zzfy = zzeg();
        zzpk = zzg(byte[].class);
        zzpl = zzg(boolean[].class);
        zzpm = zzh(boolean[].class);
        zzpn = zzg(int[].class);
        zzpo = zzh(int[].class);
        zzpp = zzg(long[].class);
        zzpq = zzh(long[].class);
        zzpr = zzg(float[].class);
        zzps = zzh(float[].class);
        zzpt = zzg(double[].class);
        zzpu = zzh(double[].class);
        zzpv = zzg(Object[].class);
        zzpw = zzh(Object[].class);
        zzpx = zzb(zzei());
        Field fieldZzb = zzb(String.class, "value");
        if (fieldZzb != null && fieldZzb.getType() == char[].class) {
            field = fieldZzb;
        }
        zzpy = zzb(field);
        zzpz = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    private zzfd() {
    }

    public static byte zza(byte[] bArr, long j2) {
        return zzpi.zzx(zzpk + j2, bArr);
    }

    public static long zza(Field field) {
        return zzpi.zza(field);
    }

    public static void zza(long j2, byte b2) {
        zzpi.zza(j2, b2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zza(Object obj, long j2, byte b2) {
        long j3 = (-4) & j2;
        int iZzj = zzj(obj, j3);
        int i2 = ((~((int) j2)) & 3) << 3;
        zza(obj, j3, ((255 & b2) << i2) | (iZzj & (~(255 << i2))));
    }

    public static void zza(Object obj, long j2, double d2) {
        zzpi.zza(obj, j2, d2);
    }

    public static void zza(Object obj, long j2, float f2) {
        zzpi.zza(obj, j2, f2);
    }

    public static void zza(Object obj, long j2, int i2) {
        zzpi.zza(obj, j2, i2);
    }

    public static void zza(Object obj, long j2, long j3) {
        zzpi.zza(obj, j2, j3);
    }

    public static void zza(Object obj, long j2, Object obj2) {
        zzpi.zzqa.putObject(obj, j2, obj2);
    }

    public static void zza(Object obj, long j2, boolean z2) {
        zzpi.zza(obj, j2, z2);
    }

    public static void zza(byte[] bArr, long j2, byte b2) {
        zzpi.zze(bArr, zzpk + j2, b2);
    }

    public static void zza(byte[] bArr, long j2, long j3, long j4) {
        zzpi.zza(bArr, j2, j3, j4);
    }

    private static long zzb(Field field) {
        zzd zzdVar;
        if (field == null || (zzdVar = zzpi) == null) {
            return -1L;
        }
        return zzdVar.zza(field);
    }

    public static long zzb(ByteBuffer byteBuffer) {
        return zzpi.zzk(byteBuffer, zzpx);
    }

    private static Field zzb(Class<?> cls, String str) {
        try {
            Field declaredField = cls.getDeclaredField(str);
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zzb(Object obj, long j2, byte b2) {
        long j3 = (-4) & j2;
        int i2 = (((int) j2) & 3) << 3;
        zza(obj, j3, ((255 & b2) << i2) | (zzj(obj, j3) & (~(255 << i2))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zzb(Object obj, long j2, boolean z2) {
        zza(obj, j2, z2 ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zzc(Object obj, long j2, boolean z2) {
        zzb(obj, j2, z2 ? (byte) 1 : (byte) 0);
    }

    public static boolean zzed() {
        return zzfy;
    }

    public static boolean zzee() {
        return zzpj;
    }

    public static Unsafe zzef() {
        try {
            return (Unsafe) AccessController.doPrivileged(new zzfe());
        } catch (Throwable unused) {
            return null;
        }
    }

    private static boolean zzeg() {
        Unsafe unsafe = zzmh;
        if (unsafe == null) {
            return false;
        }
        try {
            Class<?> cls = unsafe.getClass();
            cls.getMethod("objectFieldOffset", Field.class);
            cls.getMethod("arrayBaseOffset", Class.class);
            cls.getMethod("arrayIndexScale", Class.class);
            Class cls2 = Long.TYPE;
            cls.getMethod("getInt", Object.class, cls2);
            cls.getMethod("putInt", Object.class, cls2, Integer.TYPE);
            cls.getMethod("getLong", Object.class, cls2);
            cls.getMethod("putLong", Object.class, cls2, cls2);
            cls.getMethod("getObject", Object.class, cls2);
            cls.getMethod("putObject", Object.class, cls2, Object.class);
            if (zzaw.zzx()) {
                return true;
            }
            cls.getMethod("getByte", Object.class, cls2);
            cls.getMethod("putByte", Object.class, cls2, Byte.TYPE);
            cls.getMethod("getBoolean", Object.class, cls2);
            cls.getMethod("putBoolean", Object.class, cls2, Boolean.TYPE);
            cls.getMethod("getFloat", Object.class, cls2);
            cls.getMethod("putFloat", Object.class, cls2, Float.TYPE);
            cls.getMethod("getDouble", Object.class, cls2);
            cls.getMethod("putDouble", Object.class, cls2, Double.TYPE);
            return true;
        } catch (Throwable th) {
            Logger logger2 = logger;
            Level level = Level.WARNING;
            String strValueOf = String.valueOf(th);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 71);
            sb.append("platform method missing - proto runtime falling back to safer methods: ");
            sb.append(strValueOf);
            logger2.logp(level, "com.google.protobuf.UnsafeUtil", "supportsUnsafeArrayOperations", sb.toString());
            return false;
        }
    }

    private static boolean zzeh() {
        Unsafe unsafe = zzmh;
        if (unsafe == null) {
            return false;
        }
        try {
            Class<?> cls = unsafe.getClass();
            cls.getMethod("objectFieldOffset", Field.class);
            Class cls2 = Long.TYPE;
            cls.getMethod("getLong", Object.class, cls2);
            if (zzei() == null) {
                return false;
            }
            if (zzaw.zzx()) {
                return true;
            }
            cls.getMethod("getByte", cls2);
            cls.getMethod("putByte", cls2, Byte.TYPE);
            cls.getMethod("getInt", cls2);
            cls.getMethod("putInt", cls2, Integer.TYPE);
            cls.getMethod("getLong", cls2);
            cls.getMethod("putLong", cls2, cls2);
            cls.getMethod("copyMemory", cls2, cls2, cls2);
            cls.getMethod("copyMemory", Object.class, cls2, Object.class, cls2, cls2);
            return true;
        } catch (Throwable th) {
            Logger logger2 = logger;
            Level level = Level.WARNING;
            String strValueOf = String.valueOf(th);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 71);
            sb.append("platform method missing - proto runtime falling back to safer methods: ");
            sb.append(strValueOf);
            logger2.logp(level, "com.google.protobuf.UnsafeUtil", "supportsUnsafeByteBufferOperations", sb.toString());
            return false;
        }
    }

    private static Field zzei() {
        Field fieldZzb;
        if (zzaw.zzx() && (fieldZzb = zzb(Buffer.class, "effectiveDirectAddress")) != null) {
            return fieldZzb;
        }
        Field fieldZzb2 = zzb(Buffer.class, PlaceEnrichmentDaoImpl.COL_PLACE_ADDRESS);
        if (fieldZzb2 == null || fieldZzb2.getType() != Long.TYPE) {
            return null;
        }
        return fieldZzb2;
    }

    private static int zzg(Class<?> cls) {
        if (zzfy) {
            return zzpi.zzqa.arrayBaseOffset(cls);
        }
        return -1;
    }

    private static int zzh(Class<?> cls) {
        if (zzfy) {
            return zzpi.zzqa.arrayIndexScale(cls);
        }
        return -1;
    }

    private static boolean zzi(Class<?> cls) {
        if (!zzaw.zzx()) {
            return false;
        }
        try {
            Class<?> cls2 = zzfb;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static int zzj(Object obj, long j2) {
        return zzpi.zzj(obj, j2);
    }

    public static long zzk(Object obj, long j2) {
        return zzpi.zzk(obj, j2);
    }

    public static boolean zzl(Object obj, long j2) {
        return zzpi.zzl(obj, j2);
    }

    public static float zzm(Object obj, long j2) {
        return zzpi.zzm(obj, j2);
    }

    public static double zzn(Object obj, long j2) {
        return zzpi.zzn(obj, j2);
    }

    public static Object zzo(Object obj, long j2) {
        return zzpi.zzqa.getObject(obj, j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte zzp(Object obj, long j2) {
        return (byte) (zzj(obj, (-4) & j2) >>> ((int) (((~j2) & 3) << 3)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte zzq(Object obj, long j2) {
        return (byte) (zzj(obj, (-4) & j2) >>> ((int) ((j2 & 3) << 3)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean zzr(Object obj, long j2) {
        return zzp(obj, j2) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean zzs(Object obj, long j2) {
        return zzq(obj, j2) != 0;
    }
}
