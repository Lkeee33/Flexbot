package com.google.android.gms.internal.vision;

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

/* JADX INFO: loaded from: classes10.dex */
public final class zziu {
    private static final Logger logger = Logger.getLogger(zziu.class.getName());
    private static final boolean zzaaz;
    private static final boolean zzaba;
    private static final zzd zzabb;
    private static final boolean zzabc;
    private static final long zzabd;
    private static final long zzabe;
    private static final long zzabf;
    private static final long zzabg;
    private static final long zzabh;
    private static final long zzabi;
    private static final long zzabj;
    private static final long zzabk;
    private static final long zzabl;
    private static final long zzabm;
    private static final long zzabn;
    private static final long zzabo;
    private static final long zzabp;
    private static final long zzabq;
    private static final boolean zzabr;
    private static final Class<?> zzrm;
    private static final boolean zzsr;
    private static final Unsafe zzzc;

    public static final class zza extends zzd {
        @Override // com.google.android.gms.internal.vision.zziu.zzd
        public final void zza(long j2, byte b2) {
            Memory.pokeByte((int) j2, b2);
        }

        @Override // com.google.android.gms.internal.vision.zziu.zzd
        public final void zza(Object obj, long j2, double d2) {
            zza(obj, j2, Double.doubleToLongBits(d2));
        }

        @Override // com.google.android.gms.internal.vision.zziu.zzd
        public final void zza(Object obj, long j2, float f2) {
            zzb(obj, j2, Float.floatToIntBits(f2));
        }

        @Override // com.google.android.gms.internal.vision.zziu.zzd
        public final void zza(Object obj, long j2, boolean z2) {
            if (zziu.zzabr) {
                zziu.zzb(obj, j2, z2);
            } else {
                zziu.zzc(obj, j2, z2);
            }
        }

        @Override // com.google.android.gms.internal.vision.zziu.zzd
        public final void zza(byte[] bArr, long j2, long j3, long j4) {
            Memory.pokeByteArray((int) j3, bArr, (int) j2, (int) j4);
        }

        @Override // com.google.android.gms.internal.vision.zziu.zzd
        public final void zze(Object obj, long j2, byte b2) {
            if (zziu.zzabr) {
                zziu.zza(obj, j2, b2);
            } else {
                zziu.zzb(obj, j2, b2);
            }
        }

        @Override // com.google.android.gms.internal.vision.zziu.zzd
        public final boolean zzm(Object obj, long j2) {
            return zziu.zzabr ? zziu.zzs(obj, j2) : zziu.zzt(obj, j2);
        }

        @Override // com.google.android.gms.internal.vision.zziu.zzd
        public final float zzn(Object obj, long j2) {
            return Float.intBitsToFloat(zzk(obj, j2));
        }

        @Override // com.google.android.gms.internal.vision.zziu.zzd
        public final double zzo(Object obj, long j2) {
            return Double.longBitsToDouble(zzl(obj, j2));
        }

        @Override // com.google.android.gms.internal.vision.zziu.zzd
        public final byte zzy(long j2, Object obj) {
            return zziu.zzabr ? zziu.zzq(obj, j2) : zziu.zzr(obj, j2);
        }
    }

    public static final class zzb extends zzd {
        @Override // com.google.android.gms.internal.vision.zziu.zzd
        public final void zza(long j2, byte b2) {
            Memory.pokeByte(j2, b2);
        }

        @Override // com.google.android.gms.internal.vision.zziu.zzd
        public final void zza(Object obj, long j2, double d2) {
            zza(obj, j2, Double.doubleToLongBits(d2));
        }

        @Override // com.google.android.gms.internal.vision.zziu.zzd
        public final void zza(Object obj, long j2, float f2) {
            zzb(obj, j2, Float.floatToIntBits(f2));
        }

        @Override // com.google.android.gms.internal.vision.zziu.zzd
        public final void zza(Object obj, long j2, boolean z2) {
            if (zziu.zzabr) {
                zziu.zzb(obj, j2, z2);
            } else {
                zziu.zzc(obj, j2, z2);
            }
        }

        @Override // com.google.android.gms.internal.vision.zziu.zzd
        public final void zza(byte[] bArr, long j2, long j3, long j4) {
            Memory.pokeByteArray(j3, bArr, (int) j2, (int) j4);
        }

        @Override // com.google.android.gms.internal.vision.zziu.zzd
        public final void zze(Object obj, long j2, byte b2) {
            if (zziu.zzabr) {
                zziu.zza(obj, j2, b2);
            } else {
                zziu.zzb(obj, j2, b2);
            }
        }

        @Override // com.google.android.gms.internal.vision.zziu.zzd
        public final boolean zzm(Object obj, long j2) {
            return zziu.zzabr ? zziu.zzs(obj, j2) : zziu.zzt(obj, j2);
        }

        @Override // com.google.android.gms.internal.vision.zziu.zzd
        public final float zzn(Object obj, long j2) {
            return Float.intBitsToFloat(zzk(obj, j2));
        }

        @Override // com.google.android.gms.internal.vision.zziu.zzd
        public final double zzo(Object obj, long j2) {
            return Double.longBitsToDouble(zzl(obj, j2));
        }

        @Override // com.google.android.gms.internal.vision.zziu.zzd
        public final byte zzy(long j2, Object obj) {
            return zziu.zzabr ? zziu.zzq(obj, j2) : zziu.zzr(obj, j2);
        }
    }

    public static final class zzc extends zzd {
        @Override // com.google.android.gms.internal.vision.zziu.zzd
        public final void zza(long j2, byte b2) {
            this.zzabs.putByte(j2, b2);
        }

        @Override // com.google.android.gms.internal.vision.zziu.zzd
        public final void zza(Object obj, long j2, double d2) {
            this.zzabs.putDouble(obj, j2, d2);
        }

        @Override // com.google.android.gms.internal.vision.zziu.zzd
        public final void zza(Object obj, long j2, float f2) {
            this.zzabs.putFloat(obj, j2, f2);
        }

        @Override // com.google.android.gms.internal.vision.zziu.zzd
        public final void zza(Object obj, long j2, boolean z2) {
            this.zzabs.putBoolean(obj, j2, z2);
        }

        @Override // com.google.android.gms.internal.vision.zziu.zzd
        public final void zza(byte[] bArr, long j2, long j3, long j4) {
            this.zzabs.copyMemory(bArr, zziu.zzabd + j2, (Object) null, j3, j4);
        }

        @Override // com.google.android.gms.internal.vision.zziu.zzd
        public final void zze(Object obj, long j2, byte b2) {
            this.zzabs.putByte(obj, j2, b2);
        }

        @Override // com.google.android.gms.internal.vision.zziu.zzd
        public final boolean zzm(Object obj, long j2) {
            return this.zzabs.getBoolean(obj, j2);
        }

        @Override // com.google.android.gms.internal.vision.zziu.zzd
        public final float zzn(Object obj, long j2) {
            return this.zzabs.getFloat(obj, j2);
        }

        @Override // com.google.android.gms.internal.vision.zziu.zzd
        public final double zzo(Object obj, long j2) {
            return this.zzabs.getDouble(obj, j2);
        }

        @Override // com.google.android.gms.internal.vision.zziu.zzd
        public final byte zzy(long j2, Object obj) {
            return this.zzabs.getByte(obj, j2);
        }
    }

    public static abstract class zzd {
        public final Unsafe zzabs;

        public zzd(Unsafe unsafe) {
            this.zzabs = unsafe;
        }

        public abstract void zza(long j2, byte b2);

        public abstract void zza(Object obj, long j2, double d2);

        public abstract void zza(Object obj, long j2, float f2);

        public final void zza(Object obj, long j2, long j3) {
            this.zzabs.putLong(obj, j2, j3);
        }

        public abstract void zza(Object obj, long j2, boolean z2);

        public abstract void zza(byte[] bArr, long j2, long j3, long j4);

        public final void zzb(Object obj, long j2, int i2) {
            this.zzabs.putInt(obj, j2, i2);
        }

        public abstract void zze(Object obj, long j2, byte b2);

        public final int zzk(Object obj, long j2) {
            return this.zzabs.getInt(obj, j2);
        }

        public final long zzl(Object obj, long j2) {
            return this.zzabs.getLong(obj, j2);
        }

        public abstract boolean zzm(Object obj, long j2);

        public abstract float zzn(Object obj, long j2);

        public abstract double zzo(Object obj, long j2);

        public abstract byte zzy(long j2, Object obj);
    }

    static {
        Unsafe unsafeZzhj = zzhj();
        zzzc = unsafeZzhj;
        zzrm = zzeg.zzcl();
        boolean zZzk = zzk(Long.TYPE);
        zzaaz = zZzk;
        boolean zZzk2 = zzk(Integer.TYPE);
        zzaba = zZzk2;
        zzd zzcVar = null;
        if (unsafeZzhj != null) {
            if (!zzeg.zzck()) {
                zzcVar = new zzc(unsafeZzhj);
            } else if (zZzk) {
                zzcVar = new zzb(unsafeZzhj);
            } else if (zZzk2) {
                zzcVar = new zza(unsafeZzhj);
            }
        }
        zzabb = zzcVar;
        zzabc = zzhl();
        zzsr = zzhk();
        zzabd = zzi(byte[].class);
        zzabe = zzi(boolean[].class);
        zzabf = zzj(boolean[].class);
        zzabg = zzi(int[].class);
        zzabh = zzj(int[].class);
        zzabi = zzi(long[].class);
        zzabj = zzj(long[].class);
        zzabk = zzi(float[].class);
        zzabl = zzj(float[].class);
        zzabm = zzi(double[].class);
        zzabn = zzj(double[].class);
        zzabo = zzi(Object[].class);
        zzabp = zzj(Object[].class);
        Field fieldZzhm = zzhm();
        zzabq = (fieldZzhm == null || zzcVar == null) ? -1L : zzcVar.zzabs.objectFieldOffset(fieldZzhm);
        zzabr = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    private zziu() {
    }

    public static byte zza(byte[] bArr, long j2) {
        return zzabb.zzy(zzabd + j2, bArr);
    }

    public static void zza(long j2, byte b2) {
        zzabb.zza(j2, b2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zza(Object obj, long j2, byte b2) {
        long j3 = (-4) & j2;
        int iZzk = zzk(obj, j3);
        int i2 = ((~((int) j2)) & 3) << 3;
        zzb(obj, j3, ((255 & b2) << i2) | (iZzk & (~(255 << i2))));
    }

    public static void zza(Object obj, long j2, double d2) {
        zzabb.zza(obj, j2, d2);
    }

    public static void zza(Object obj, long j2, float f2) {
        zzabb.zza(obj, j2, f2);
    }

    public static void zza(Object obj, long j2, long j3) {
        zzabb.zza(obj, j2, j3);
    }

    public static void zza(Object obj, long j2, Object obj2) {
        zzabb.zzabs.putObject(obj, j2, obj2);
    }

    public static void zza(Object obj, long j2, boolean z2) {
        zzabb.zza(obj, j2, z2);
    }

    public static void zza(byte[] bArr, long j2, byte b2) {
        zzabb.zze(bArr, zzabd + j2, b2);
    }

    public static void zza(byte[] bArr, long j2, long j3, long j4) {
        zzabb.zza(bArr, j2, j3, j4);
    }

    public static long zzb(ByteBuffer byteBuffer) {
        return zzabb.zzl(byteBuffer, zzabq);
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
        zzb(obj, j3, ((255 & b2) << i2) | (zzk(obj, j3) & (~(255 << i2))));
    }

    public static void zzb(Object obj, long j2, int i2) {
        zzabb.zzb(obj, j2, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zzb(Object obj, long j2, boolean z2) {
        zza(obj, j2, z2 ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zzc(Object obj, long j2, boolean z2) {
        zzb(obj, j2, z2 ? (byte) 1 : (byte) 0);
    }

    public static <T> T zzh(Class<T> cls) {
        try {
            return (T) zzzc.allocateInstance(cls);
        } catch (InstantiationException e2) {
            throw new IllegalStateException(e2);
        }
    }

    public static boolean zzhh() {
        return zzsr;
    }

    public static boolean zzhi() {
        return zzabc;
    }

    public static Unsafe zzhj() {
        try {
            return (Unsafe) AccessController.doPrivileged(new zziv());
        } catch (Throwable unused) {
            return null;
        }
    }

    private static boolean zzhk() {
        Unsafe unsafe = zzzc;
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
            if (zzeg.zzck()) {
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

    private static boolean zzhl() {
        Unsafe unsafe = zzzc;
        if (unsafe == null) {
            return false;
        }
        try {
            Class<?> cls = unsafe.getClass();
            cls.getMethod("objectFieldOffset", Field.class);
            Class cls2 = Long.TYPE;
            cls.getMethod("getLong", Object.class, cls2);
            if (zzhm() == null) {
                return false;
            }
            if (zzeg.zzck()) {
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

    private static Field zzhm() {
        Field fieldZzb;
        if (zzeg.zzck() && (fieldZzb = zzb(Buffer.class, "effectiveDirectAddress")) != null) {
            return fieldZzb;
        }
        Field fieldZzb2 = zzb(Buffer.class, PlaceEnrichmentDaoImpl.COL_PLACE_ADDRESS);
        if (fieldZzb2 == null || fieldZzb2.getType() != Long.TYPE) {
            return null;
        }
        return fieldZzb2;
    }

    private static int zzi(Class<?> cls) {
        if (zzsr) {
            return zzabb.zzabs.arrayBaseOffset(cls);
        }
        return -1;
    }

    private static int zzj(Class<?> cls) {
        if (zzsr) {
            return zzabb.zzabs.arrayIndexScale(cls);
        }
        return -1;
    }

    public static int zzk(Object obj, long j2) {
        return zzabb.zzk(obj, j2);
    }

    private static boolean zzk(Class<?> cls) {
        if (!zzeg.zzck()) {
            return false;
        }
        try {
            Class<?> cls2 = zzrm;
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

    public static long zzl(Object obj, long j2) {
        return zzabb.zzl(obj, j2);
    }

    public static boolean zzm(Object obj, long j2) {
        return zzabb.zzm(obj, j2);
    }

    public static float zzn(Object obj, long j2) {
        return zzabb.zzn(obj, j2);
    }

    public static double zzo(Object obj, long j2) {
        return zzabb.zzo(obj, j2);
    }

    public static Object zzp(Object obj, long j2) {
        return zzabb.zzabs.getObject(obj, j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte zzq(Object obj, long j2) {
        return (byte) (zzk(obj, (-4) & j2) >>> ((int) (((~j2) & 3) << 3)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte zzr(Object obj, long j2) {
        return (byte) (zzk(obj, (-4) & j2) >>> ((int) ((j2 & 3) << 3)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean zzs(Object obj, long j2) {
        return zzq(obj, j2) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean zzt(Object obj, long j2) {
        return zzr(obj, j2) != 0;
    }
}
