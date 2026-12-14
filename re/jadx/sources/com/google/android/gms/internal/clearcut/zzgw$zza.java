package com.google.android.gms.internal.clearcut;

/* JADX INFO: loaded from: classes8.dex */
public final class zzgw$zza extends zzcg<zzgw$zza, zza> implements zzdq {
    private static volatile zzdz<zzgw$zza> zzbg;
    private static final zzgw$zza zzbir;
    private zzcn<zzb> zzbiq = zzcg.zzbb();

    public static final class zza extends zzcg.zza<zzgw$zza, zza> {
        private zza() {
            super(zzgw$zza.zzbir);
        }

        public /* synthetic */ zza(int i2) {
            this();
        }
    }

    public static final class zzb extends zzcg<zzb, zza> implements zzdq {
        private static volatile zzdz<zzb> zzbg;
        private static final zzb zzbiv;
        private int zzbb;
        private String zzbis = "";
        private long zzbit;
        private long zzbiu;
        private int zzya;

        public static final class zza extends zzcg.zza<zzb, zza> {
            private zza() {
                super(zzb.zzbiv);
            }

            public /* synthetic */ zza(int i2) {
                this();
            }
        }

        static {
            zzb zzbVar = new zzb();
            zzbiv = zzbVar;
            zzcg.zza((Class<zzb>) zzb.class, zzbVar);
        }

        private zzb() {
        }

        public static void zza(zzb zzbVar, long j2) {
            zzbVar.zzbb |= 4;
            zzbVar.zzbit = j2;
        }

        public static void zza(zzb zzbVar, String str) {
            zzbVar.getClass();
            str.getClass();
            zzbVar.zzbb |= 2;
            zzbVar.zzbis = str;
        }

        public static void zzb(zzb zzbVar, long j2) {
            zzbVar.zzbb |= 8;
            zzbVar.zzbiu = j2;
        }

        public static zza zzfz() {
            return (zza) ((zzcg.zza) zzbiv.zza(zzcg.zzg.zzkh));
        }

        public final int getEventCode() {
            return this.zzya;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v13, types: [com.google.android.gms.internal.clearcut.zzau, com.google.android.gms.internal.clearcut.zzdz<com.google.android.gms.internal.clearcut.zzgw$zza$zzb>] */
        @Override // com.google.android.gms.internal.clearcut.zzcg
        public final Object zza(int i2) {
            Object obj;
            switch (zzgx.zzba[i2 - 1]) {
                case 1:
                    return new zzb();
                case 2:
                    return new zza(0);
                case 3:
                    return zzcg.zza(zzbiv, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0005\u0000\u0000\u0000\u0001\u0004\u0000\u0002\b\u0001\u0003\u0002\u0002\u0004\u0002\u0003", new Object[]{"zzbb", "zzya", "zzbis", "zzbit", "zzbiu"});
                case 4:
                    return zzbiv;
                case 5:
                    zzdz<zzb> zzdzVar = zzbg;
                    if (zzdzVar != null) {
                        return zzdzVar;
                    }
                    synchronized (zzb.class) {
                        try {
                            zzdz<zzb> zzdzVar2 = zzbg;
                            obj = zzdzVar2;
                            if (zzdzVar2 == null) {
                                ?? zzbVar = new zzcg.zzb();
                                zzbg = zzbVar;
                                obj = zzbVar;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    return obj;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public final boolean zzfv() {
            return (this.zzbb & 1) == 1;
        }

        public final String zzfw() {
            return this.zzbis;
        }

        public final long zzfx() {
            return this.zzbit;
        }

        public final long zzfy() {
            return this.zzbiu;
        }
    }

    static {
        zzgw$zza zzgw_zza = new zzgw$zza();
        zzbir = zzgw_zza;
        zzcg.zza((Class<zzgw$zza>) zzgw$zza.class, zzgw_zza);
    }

    private zzgw$zza() {
    }

    public static zzgw$zza zzft() {
        return zzbir;
    }

    public static zzgw$zza zzi(byte[] bArr) throws zzco {
        return (zzgw$zza) zzcg.zzb(zzbir, bArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v13, types: [com.google.android.gms.internal.clearcut.zzau, com.google.android.gms.internal.clearcut.zzdz<com.google.android.gms.internal.clearcut.zzgw$zza>] */
    @Override // com.google.android.gms.internal.clearcut.zzcg
    public final Object zza(int i2) {
        Object obj;
        switch (zzgx.zzba[i2 - 1]) {
            case 1:
                return new zzgw$zza();
            case 2:
                return new zza(0);
            case 3:
                return zzcg.zza(zzbir, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0002\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzbiq", zzb.class});
            case 4:
                return zzbir;
            case 5:
                zzdz<zzgw$zza> zzdzVar = zzbg;
                if (zzdzVar != null) {
                    return zzdzVar;
                }
                synchronized (zzgw$zza.class) {
                    try {
                        zzdz<zzgw$zza> zzdzVar2 = zzbg;
                        obj = zzdzVar2;
                        if (zzdzVar2 == null) {
                            ?? zzbVar = new zzcg.zzb();
                            zzbg = zzbVar;
                            obj = zzbVar;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return obj;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public final zzcn zzfs() {
        return this.zzbiq;
    }
}
