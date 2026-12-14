package com.google.android.gms.internal.clearcut;

import com.google.android.gms.internal.clearcut.zzcg;
import com.google.android.gms.internal.clearcut.zzcg.zza;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes8.dex */
public abstract class zzcg<MessageType extends zzcg<MessageType, BuilderType>, BuilderType extends zza<MessageType, BuilderType>> extends zzas<MessageType, BuilderType> {
    private static Map<Object, zzcg<?, ?>> zzjr = new ConcurrentHashMap();
    protected zzey zzjp = zzey.zzea();
    private int zzjq = -1;

    public static abstract class zza<MessageType extends zzcg<MessageType, BuilderType>, BuilderType extends zza<MessageType, BuilderType>> extends zzat<MessageType, BuilderType> {
        public final MessageType zzjs;
        public MessageType zzjt;
        public boolean zzju = false;

        public zza(MessageType messagetype) {
            this.zzjs = messagetype;
            this.zzjt = (MessageType) messagetype.zza(zzg.zzkg);
        }

        private static void zza(MessageType messagetype, MessageType messagetype2) {
            zzea zzeaVarZzcm = zzea.zzcm();
            zzeaVarZzcm.getClass();
            zzeaVarZzcm.zze(messagetype.getClass()).zzc(messagetype, messagetype2);
        }

        @Override // com.google.android.gms.internal.clearcut.zzat
        public final /* synthetic */ Object clone() throws CloneNotSupportedException {
            zza zzaVar = (zza) this.zzjs.zza(zzg.zzkh);
            zzaVar.zza(zzbi());
            return zzaVar;
        }

        public final void zza(zzcg zzcgVar) {
            zzbf();
            zza(this.zzjt, zzcgVar);
        }

        @Override // com.google.android.gms.internal.clearcut.zzdq
        public final /* synthetic */ zzdo zzbe() {
            throw null;
        }

        public final void zzbf() {
            if (this.zzju) {
                MessageType messagetype = (MessageType) this.zzjt.zza(zzg.zzkg);
                zza(messagetype, this.zzjt);
                this.zzjt = messagetype;
                this.zzju = false;
            }
        }

        public final zzcg zzbi() {
            if (this.zzju) {
                return this.zzjt;
            }
            MessageType messagetype = this.zzjt;
            zzea zzeaVarZzcm = zzea.zzcm();
            zzeaVarZzcm.getClass();
            zzeaVarZzcm.zze(messagetype.getClass()).zzc(messagetype);
            this.zzju = true;
            return this.zzjt;
        }

        @Override // com.google.android.gms.internal.clearcut.zzat
        /* JADX INFO: renamed from: zzt */
        public final /* synthetic */ zza clone() {
            return (zza) clone();
        }
    }

    public static class zzb<T extends zzcg<T, ?>> extends zzau<T> {
    }

    public static abstract class zzd<MessageType extends zzd<MessageType, BuilderType>, BuilderType> extends zzcg<MessageType, BuilderType> implements zzdq {
        protected zzby<zze> zzjv = zzby.zzar();
    }

    public static final class zze implements zzca<zze> {
        public final zzfl zzjx;

        public zze(zzfl zzflVar) {
            this.zzjx = zzflVar;
        }

        @Override // java.lang.Comparable
        public final /* synthetic */ int compareTo(Object obj) {
            ((zze) obj).getClass();
            return 0;
        }

        @Override // com.google.android.gms.internal.clearcut.zzca
        public final zza zza(zzat zzatVar, zzdo zzdoVar) {
            zza zzaVar = (zza) zzatVar;
            zzaVar.zza((zzcg) zzdoVar);
            return zzaVar;
        }

        @Override // com.google.android.gms.internal.clearcut.zzca
        public final zzdv zza() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.android.gms.internal.clearcut.zzca
        public final zzfl zzau() {
            return this.zzjx;
        }

        @Override // com.google.android.gms.internal.clearcut.zzca
        public final zzfq zzav() {
            return this.zzjx.zzek();
        }
    }

    public static class zzf<ContainingType extends zzdo, Type> extends zzbr<ContainingType, Type> {
        public final Type zzdu;
        public final ContainingType zzka;
        public final zzdo zzkb;

        /* JADX WARN: Multi-variable type inference failed */
        public zzf(zzdo zzdoVar, Object obj, zzdo zzdoVar2, zze zzeVar) {
            if (zzdoVar == 0) {
                throw new IllegalArgumentException("Null containingTypeDefaultInstance");
            }
            if (zzeVar.zzjx == zzfl.zzqm && zzdoVar2 == null) {
                throw new IllegalArgumentException("Null messageDefaultInstance");
            }
            this.zzka = zzdoVar;
            this.zzdu = obj;
            this.zzkb = zzdoVar2;
        }
    }

    public static final enum zzg {
        public static final int zzkd = 1;
        public static final int zzke = 2;
        public static final int zzkf = 3;
        public static final int zzkg = 4;
        public static final int zzkh = 5;
        public static final int zzki = 6;
        public static final int zzkj = 7;
        private static final /* synthetic */ int[] zzkk = {1, 2, 3, 4, 5, 6, 7};
        public static final int zzkl = 1;
        public static final int zzkm = 2;
        private static final /* synthetic */ int[] zzkn = {1, 2};
        public static final int zzko = 1;
        public static final int zzkp = 2;
        private static final /* synthetic */ int[] zzkq = {1, 2};

        public static int[] values$50KLMJ33DTMIUPRFDTJMOP9FE1P6UT3FC9QMCBQ7CLN6ASJ1EHIM8JB5EDPM2PR59HKN8P949LIN8Q3FCHA6UIBEEPNMMP9R0() {
            return (int[]) zzkk.clone();
        }
    }

    public static <ContainingType extends zzdo, Type> zzf<ContainingType, Type> zza(ContainingType containingtype, Type type, zzdo zzdoVar, zzck<?> zzckVar, int i2, zzfl zzflVar, Class cls) {
        return new zzf<>(containingtype, type, zzdoVar, new zze(zzflVar));
    }

    private static <T extends zzcg<T, ?>> T zza(T t2, byte[] bArr) throws zzco {
        T t3 = (T) t2.zza(zzg.zzkg);
        try {
            zzea zzeaVarZzcm = zzea.zzcm();
            zzeaVarZzcm.getClass();
            zzeaVarZzcm.zze(t3.getClass()).zza(t3, bArr, 0, bArr.length, new zzay());
            zzea zzeaVarZzcm2 = zzea.zzcm();
            zzeaVarZzcm2.getClass();
            zzeaVarZzcm2.zze(t3.getClass()).zzc(t3);
            if (t3.zzex == 0) {
                return t3;
            }
            throw new RuntimeException();
        } catch (IOException e2) {
            if (e2.getCause() instanceof zzco) {
                throw ((zzco) e2.getCause());
            }
            throw new zzco(e2.getMessage());
        } catch (IndexOutOfBoundsException unused) {
            zzco zzcoVarZzbl = zzco.zzbl();
            zzcoVarZzbl.getClass();
            throw zzcoVarZzbl;
        }
    }

    public static Object zza(zzdo zzdoVar, String str, Object[] objArr) {
        return new zzec(zzdoVar, str, objArr);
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

    public static <T extends zzcg<?, ?>> void zza(Class<T> cls, T t2) {
        zzjr.put(cls, t2);
    }

    public static final <T extends zzcg<T, ?>> boolean zza(T t2, boolean z2) {
        byte bByteValue = ((Byte) t2.zza(zzg.zzkd)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        zzea zzeaVarZzcm = zzea.zzcm();
        zzeaVarZzcm.getClass();
        return zzeaVarZzcm.zze(t2.getClass()).zzo(t2);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.internal.clearcut.zzch, com.google.android.gms.internal.clearcut.zzcl] */
    public static zzcl zzaz() {
        return zzch.zzbk();
    }

    public static <T extends zzcg<T, ?>> T zzb(T t2, byte[] bArr) throws zzco {
        T t3 = (T) zza(t2, bArr);
        if (t3 != null) {
            byte bByteValue = ((Byte) t3.zza(zzg.zzkd)).byteValue();
            boolean zZzo = true;
            if (bByteValue != 1) {
                if (bByteValue == 0) {
                    zZzo = false;
                } else {
                    zzea zzeaVarZzcm = zzea.zzcm();
                    zzeaVarZzcm.getClass();
                    zZzo = zzeaVarZzcm.zze(t3.getClass()).zzo(t3);
                    t3.zza(zzg.zzke);
                }
            }
            if (!zZzo) {
                throw new zzco(new zzew().getMessage());
            }
        }
        return t3;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.internal.clearcut.zzcm, com.google.android.gms.internal.clearcut.zzdc] */
    public static zzcm zzba() {
        return zzdc.zzbx();
    }

    public static <E> zzcn<E> zzbb() {
        return zzeb.zzcn();
    }

    public static <T extends zzcg<?, ?>> T zzc(Class<T> cls) {
        T t2 = (T) zzjr.get(cls);
        if (t2 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                t2 = (T) zzjr.get(cls);
            } catch (ClassNotFoundException e2) {
                throw new IllegalStateException("Class initialization cannot fail.", e2);
            }
        }
        if (t2 != null) {
            return t2;
        }
        String name = cls.getName();
        throw new IllegalStateException(name.length() != 0 ? "Unable to get default instance for: ".concat(name) : new String("Unable to get default instance for: "));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!((zzcg) zza(zzg.zzki)).getClass().isInstance(obj)) {
            return false;
        }
        zzea zzeaVarZzcm = zzea.zzcm();
        zzeaVarZzcm.getClass();
        return zzeaVarZzcm.zze(getClass()).equals(this, (zzcg) obj);
    }

    public final int hashCode() {
        int i2 = this.zzex;
        if (i2 != 0) {
            return i2;
        }
        zzea zzeaVarZzcm = zzea.zzcm();
        zzeaVarZzcm.getClass();
        int iHashCode = zzeaVarZzcm.zze(getClass()).hashCode(this);
        this.zzex = iHashCode;
        return iHashCode;
    }

    @Override // com.google.android.gms.internal.clearcut.zzdq
    public final boolean isInitialized() {
        byte bByteValue = ((Byte) zza(zzg.zzkd)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        zzea zzeaVarZzcm = zzea.zzcm();
        zzeaVarZzcm.getClass();
        boolean zZzo = zzeaVarZzcm.zze(getClass()).zzo(this);
        zza(zzg.zzke);
        return zZzo;
    }

    public final String toString() {
        return zzdr.zza(this, super.toString());
    }

    public abstract Object zza(int i2);

    @Override // com.google.android.gms.internal.clearcut.zzdo
    public final int zzas() {
        if (this.zzjq == -1) {
            zzea zzeaVarZzcm = zzea.zzcm();
            zzeaVarZzcm.getClass();
            this.zzjq = zzeaVarZzcm.zze(getClass()).zzm(this);
        }
        return this.zzjq;
    }

    @Override // com.google.android.gms.internal.clearcut.zzdo
    public final void zzb(zzbn zzbnVar) throws IOException {
        zzea.zzcm().zze(getClass()).zza(this, zzbp.zza(zzbnVar));
    }

    @Override // com.google.android.gms.internal.clearcut.zzdo
    public final /* synthetic */ zza zzbc() {
        zza zzaVar = (zza) zza(zzg.zzkh);
        zzaVar.zza(this);
        return zzaVar;
    }

    @Override // com.google.android.gms.internal.clearcut.zzdo
    public final /* synthetic */ zza zzbd() {
        return (zza) zza(zzg.zzkh);
    }

    @Override // com.google.android.gms.internal.clearcut.zzdq
    public final /* synthetic */ zzdo zzbe() {
        return (zzcg) zza(zzg.zzki);
    }

    @Override // com.google.android.gms.internal.clearcut.zzas
    public final void zzf(int i2) {
        this.zzjq = i2;
    }

    @Override // com.google.android.gms.internal.clearcut.zzas
    public final int zzs() {
        return this.zzjq;
    }
}
