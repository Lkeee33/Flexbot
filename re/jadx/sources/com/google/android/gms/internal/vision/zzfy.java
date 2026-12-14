package com.google.android.gms.internal.vision;

import com.google.android.gms.internal.vision.zzfy;
import com.google.android.gms.internal.vision.zzfy.zza;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes10.dex */
public abstract class zzfy<MessageType extends zzfy<MessageType, BuilderType>, BuilderType extends zza<MessageType, BuilderType>> extends zzec<MessageType, BuilderType> {
    private static Map<Object, zzfy<?, ?>> zzwl = new ConcurrentHashMap();
    protected zzip zzwj = zzip.zzhe();
    private int zzwk = -1;

    public static abstract class zza<MessageType extends zzfy<MessageType, BuilderType>, BuilderType extends zza<MessageType, BuilderType>> extends zzed<MessageType, BuilderType> {
        public final MessageType zzwm;
        public MessageType zzwn;
        public boolean zzwo = false;

        public zza(zzcz$zzg zzcz_zzg) {
            this.zzwm = zzcz_zzg;
            this.zzwn = (MessageType) zzcz_zzg.zza(zzg.zzxa);
        }

        private static void zza(MessageType messagetype, MessageType messagetype2) {
            zzhs zzhsVarZzgl = zzhs.zzgl();
            zzhsVarZzgl.getClass();
            zzhsVarZzgl.zzf(messagetype.getClass()).zzc(messagetype, messagetype2);
        }

        @Override // com.google.android.gms.internal.vision.zzed
        public final /* synthetic */ Object clone() throws CloneNotSupportedException {
            zza zzaVar = (zza) this.zzwm.zza(zzg.zzxb);
            zzaVar.zza(zzff());
            return zzaVar;
        }

        public final void zza(zzfy zzfyVar) {
            if (this.zzwo) {
                MessageType messagetype = (MessageType) this.zzwn.zza(zzg.zzxa);
                zza(messagetype, this.zzwn);
                this.zzwn = messagetype;
                this.zzwo = false;
            }
            zza(this.zzwn, zzfyVar);
        }

        @Override // com.google.android.gms.internal.vision.zzed
        /* JADX INFO: renamed from: zzcg */
        public final /* synthetic */ zza clone() {
            return (zza) clone();
        }

        @Override // com.google.android.gms.internal.vision.zzhh
        public final /* synthetic */ zzhf zzfb() {
            throw null;
        }

        public final zzfy zzff() {
            if (this.zzwo) {
                return this.zzwn;
            }
            MessageType messagetype = this.zzwn;
            zzhs zzhsVarZzgl = zzhs.zzgl();
            zzhsVarZzgl.getClass();
            zzhsVarZzgl.zzf(messagetype.getClass()).zze(messagetype);
            this.zzwo = true;
            return this.zzwn;
        }
    }

    public static class zzb<T extends zzfy<T, ?>> extends zzee<T> {
        public final T zzwm;

        public zzb(zzcz$zzg zzcz_zzg) {
            this.zzwm = zzcz_zzg;
        }

        @Override // com.google.android.gms.internal.vision.zzhq
        public final /* synthetic */ zzfy zza(zzfb zzfbVar, zzfk zzfkVar) throws zzgf {
            return zzfy.zza(this.zzwm, zzfbVar, zzfkVar);
        }
    }

    public static abstract class zzd<MessageType extends zzd<MessageType, BuilderType>, BuilderType> extends zzfy<MessageType, BuilderType> implements zzhh {
        protected zzfp<zze> zzwp = zzfp.zzep();
    }

    public static final class zze implements zzfr<zze> {
        public final zzjd zzwr;

        public zze(zzjd zzjdVar) {
            this.zzwr = zzjdVar;
        }

        @Override // java.lang.Comparable
        public final /* synthetic */ int compareTo(Object obj) {
            ((zze) obj).getClass();
            return 0;
        }

        @Override // com.google.android.gms.internal.vision.zzfr
        public final zzjd zzes() {
            return this.zzwr;
        }

        @Override // com.google.android.gms.internal.vision.zzfr
        public final zzji zzet() {
            return this.zzwr.zzho();
        }
    }

    public static class zzf<ContainingType extends zzhf, Type> extends zzfi<ContainingType, Type> {
        public final Type zzgq;
        public final ContainingType zzwu;
        public final zzhf zzwv;
        public final zze zzww;

        /* JADX WARN: Multi-variable type inference failed */
        public zzf(zzhf zzhfVar, zzhf zzhfVar2, zze zzeVar) {
            Type type = (Type) Collections.EMPTY_LIST;
            if (zzhfVar == 0) {
                throw new IllegalArgumentException("Null containingTypeDefaultInstance");
            }
            if (zzeVar.zzwr == zzjd.zzace && zzhfVar2 == null) {
                throw new IllegalArgumentException("Null messageDefaultInstance");
            }
            this.zzwu = zzhfVar;
            this.zzgq = type;
            this.zzwv = zzhfVar2;
            this.zzww = zzeVar;
        }
    }

    public static final enum zzg {
        public static final int zzwx = 1;
        public static final int zzwy = 2;
        public static final int zzwz = 3;
        public static final int zzxa = 4;
        public static final int zzxb = 5;
        public static final int zzxc = 6;
        public static final int zzxd = 7;
        private static final /* synthetic */ int[] zzxe = {1, 2, 3, 4, 5, 6, 7};
        public static final int zzxf = 1;
        public static final int zzxg = 2;
        private static final /* synthetic */ int[] zzxh = {1, 2};
        public static final int zzxi = 1;
        public static final int zzxj = 2;
        private static final /* synthetic */ int[] zzxk = {1, 2};

        public static int[] values$50KLMJ33DTMIUPRFDTJMOP9FE1P6UT3FC9QMCBQ7CLN6ASJ1EHIM8JB5EDPM2PR59HKN8P949LIN8Q3FCHA6UIBEEPNMMP9R0() {
            return (int[]) zzxe.clone();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <MessageType extends zzd<MessageType, BuilderType>, BuilderType, T> zzf<MessageType, T> zza(zzfi<MessageType, T> zzfiVar) {
        return (zzf) zzfiVar;
    }

    public static <ContainingType extends zzhf, Type> zzf<ContainingType, Type> zza(ContainingType containingtype, zzhf zzhfVar, zzgc<?> zzgcVar, int i2, zzjd zzjdVar, boolean z2, Class cls) {
        List list = Collections.EMPTY_LIST;
        return new zzf<>(containingtype, zzhfVar, new zze(zzjdVar));
    }

    public static <T extends zzfy<T, ?>> T zza(T t2, zzez zzezVar, zzfk zzfkVar) throws zzgf {
        T t3 = (T) t2.zza(zzg.zzxa);
        try {
            zzhs zzhsVarZzgl = zzhs.zzgl();
            zzhsVarZzgl.getClass();
            zzhsVarZzgl.zzf(t3.getClass()).zza(t3, zzfc.zza(zzezVar), zzfkVar);
            zzhs zzhsVarZzgl2 = zzhs.zzgl();
            zzhsVarZzgl2.getClass();
            zzhsVarZzgl2.zzf(t3.getClass()).zze(t3);
            return t3;
        } catch (IOException e2) {
            if (e2.getCause() instanceof zzgf) {
                throw ((zzgf) e2.getCause());
            }
            throw new zzgf(e2.getMessage());
        } catch (RuntimeException e3) {
            if (e3.getCause() instanceof zzgf) {
                throw ((zzgf) e3.getCause());
            }
            throw e3;
        }
    }

    private static <T extends zzfy<T, ?>> T zza(T t2, byte[] bArr) throws zzgf {
        T t3 = (T) t2.zza(zzg.zzxa);
        try {
            zzhs zzhsVarZzgl = zzhs.zzgl();
            zzhsVarZzgl.getClass();
            zzhsVarZzgl.zzf(t3.getClass()).zza(t3, bArr, 0, bArr.length, new zzei());
            zzhs zzhsVarZzgl2 = zzhs.zzgl();
            zzhsVarZzgl2.getClass();
            zzhsVarZzgl2.zzf(t3.getClass()).zze(t3);
            if (t3.zzri == 0) {
                return t3;
            }
            throw new RuntimeException();
        } catch (IOException e2) {
            if (e2.getCause() instanceof zzgf) {
                throw ((zzgf) e2.getCause());
            }
            throw new zzgf(e2.getMessage());
        } catch (IndexOutOfBoundsException unused) {
            zzgf zzgfVarZzfh = zzgf.zzfh();
            zzgfVarZzfh.getClass();
            throw zzgfVarZzfh;
        }
    }

    private static <T extends zzfy<T, ?>> T zza(T t2, byte[] bArr, zzfk zzfkVar) throws zzgf {
        zzez zzezVarZzf = zzez.zzf(bArr);
        T t3 = (T) zza(t2, zzezVarZzf, zzfkVar);
        zzezVarZzf.zzak(0);
        return t3;
    }

    public static Object zza(zzhf zzhfVar, String str, Object[] objArr) {
        return new zzhu(zzhfVar, str, objArr);
    }

    public static Object zza(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e2);
        } catch (InvocationTargetException e3) {
            Throwable cause = e3.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    public static <T extends zzfy<?, ?>> void zza(Class<T> cls, T t2) {
        zzwl.put(cls, t2);
    }

    public static final <T extends zzfy<T, ?>> boolean zza(T t2, boolean z2) {
        byte bByteValue = ((Byte) t2.zza(zzg.zzwx)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        zzhs zzhsVarZzgl = zzhs.zzgl();
        zzhsVarZzgl.getClass();
        return zzhsVarZzgl.zzf(t2.getClass()).zzr(t2);
    }

    public static <T extends zzfy<T, ?>> T zzb(T t2, byte[] bArr) throws zzgf {
        T t3 = (T) zza(t2, bArr);
        if (t3 != null) {
            byte bByteValue = ((Byte) t3.zza(zzg.zzwx)).byteValue();
            boolean zZzr = true;
            if (bByteValue != 1) {
                if (bByteValue == 0) {
                    zZzr = false;
                } else {
                    zzhs zzhsVarZzgl = zzhs.zzgl();
                    zzhsVarZzgl.getClass();
                    zZzr = zzhsVarZzgl.zzf(t3.getClass()).zzr(t3);
                    t3.zza(zzg.zzwy);
                }
            }
            if (!zZzr) {
                throw new zzgf(new zzin().getMessage());
            }
        }
        return t3;
    }

    public static <T extends zzfy<T, ?>> T zzb(T t2, byte[] bArr, zzfk zzfkVar) throws zzgf {
        T t3 = (T) zza(t2, bArr, zzfkVar);
        if (t3 != null) {
            byte bByteValue = ((Byte) t3.zza(zzg.zzwx)).byteValue();
            boolean zZzr = true;
            if (bByteValue != 1) {
                if (bByteValue == 0) {
                    zZzr = false;
                } else {
                    zzhs zzhsVarZzgl = zzhs.zzgl();
                    zzhsVarZzgl.getClass();
                    zZzr = zzhsVarZzgl.zzf(t3.getClass()).zzr(t3);
                    t3.zza(zzg.zzwy);
                }
            }
            if (!zZzr) {
                throw new zzgf(new zzin().getMessage());
            }
        }
        return t3;
    }

    public static <T extends zzfy<?, ?>> T zzd(Class<T> cls) {
        T t2 = (T) zzwl.get(cls);
        if (t2 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                t2 = (T) zzwl.get(cls);
            } catch (ClassNotFoundException e2) {
                throw new IllegalStateException("Class initialization cannot fail.", e2);
            }
        }
        if (t2 != null) {
            return t2;
        }
        T t3 = (T) ((zzfy) zziu.zzh(cls)).zza(zzg.zzxc);
        if (t3 == null) {
            throw new IllegalStateException();
        }
        zzwl.put(cls, t3);
        return t3;
    }

    public static <E> zzge<E> zzey() {
        return zzht.zzgm();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!((zzfy) zza(zzg.zzxc)).getClass().isInstance(obj)) {
            return false;
        }
        zzhs zzhsVarZzgl = zzhs.zzgl();
        zzhsVarZzgl.getClass();
        return zzhsVarZzgl.zzf(getClass()).equals(this, (zzfy) obj);
    }

    public final int hashCode() {
        int i2 = this.zzri;
        if (i2 != 0) {
            return i2;
        }
        zzhs zzhsVarZzgl = zzhs.zzgl();
        zzhsVarZzgl.getClass();
        int iHashCode = zzhsVarZzgl.zzf(getClass()).hashCode(this);
        this.zzri = iHashCode;
        return iHashCode;
    }

    @Override // com.google.android.gms.internal.vision.zzhh
    public final boolean isInitialized() {
        byte bByteValue = ((Byte) zza(zzg.zzwx)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        zzhs zzhsVarZzgl = zzhs.zzgl();
        zzhsVarZzgl.getClass();
        boolean zZzr = zzhsVarZzgl.zzf(getClass()).zzr(this);
        zza(zzg.zzwy);
        return zZzr;
    }

    public final String toString() {
        return zzhi.zza(this, super.toString());
    }

    public abstract Object zza(int i2);

    @Override // com.google.android.gms.internal.vision.zzhf
    public final void zzb(zzfe zzfeVar) throws IOException {
        zzhs.zzgl().zzf(getClass()).zza(this, zzfg.zza(zzfeVar));
    }

    @Override // com.google.android.gms.internal.vision.zzec
    public final int zzcf() {
        return this.zzwk;
    }

    @Override // com.google.android.gms.internal.vision.zzhf
    public final int zzeq() {
        if (this.zzwk == -1) {
            zzhs zzhsVarZzgl = zzhs.zzgl();
            zzhsVarZzgl.getClass();
            this.zzwk = zzhsVarZzgl.zzf(getClass()).zzp(this);
        }
        return this.zzwk;
    }

    @Override // com.google.android.gms.internal.vision.zzhf
    public final /* synthetic */ zza zzez() {
        zza zzaVar = (zza) zza(zzg.zzxb);
        zzaVar.zza(this);
        return zzaVar;
    }

    @Override // com.google.android.gms.internal.vision.zzhf
    public final /* synthetic */ zza zzfa() {
        return (zza) zza(zzg.zzxb);
    }

    @Override // com.google.android.gms.internal.vision.zzhh
    public final /* synthetic */ zzhf zzfb() {
        return (zzfy) zza(zzg.zzxc);
    }

    @Override // com.google.android.gms.internal.vision.zzec
    public final void zzy(int i2) {
        this.zzwk = i2;
    }
}
