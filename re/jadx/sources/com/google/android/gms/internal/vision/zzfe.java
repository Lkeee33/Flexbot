package com.google.android.gms.internal.vision;

import androidx.work.WorkInfo;
import com.google.common.base.Ascii;
import java.io.IOException;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes10.dex */
public abstract class zzfe extends zzen {
    private static final Logger logger = Logger.getLogger(zzfe.class.getName());
    private static final boolean zzsr = zziu.zzhh();
    public zzfg zzss;

    public static class zza extends zzfe {
        public final byte[] buffer;
        public final int limit;
        public final int offset;
        public int position;

        public zza(byte[] bArr, int i2, int i3) {
            super(0);
            if (bArr == null) {
                throw new NullPointerException("buffer");
            }
            int i4 = i2 + i3;
            if ((i2 | i3 | (bArr.length - i4)) < 0) {
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), Integer.valueOf(i2), Integer.valueOf(i3)));
            }
            this.buffer = bArr;
            this.offset = i2;
            this.position = i2;
            this.limit = i4;
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public void flush() {
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void write(byte[] bArr, int i2, int i3) throws IOException {
            try {
                System.arraycopy(bArr, i2, this.buffer, this.position, i3);
                this.position += i3;
            } catch (IndexOutOfBoundsException e2) {
                throw new zzc(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.position), Integer.valueOf(this.limit), Integer.valueOf(i3)), e2);
            }
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zza(int i2, long j2) throws IOException {
            zzd(i2, 0);
            zze(j2);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zza(int i2, zzeo zzeoVar) throws IOException {
            zzd(i2, 2);
            zza(zzeoVar);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zza(int i2, zzhf zzhfVar) throws IOException {
            zzd(i2, 2);
            zzb(zzhfVar);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zza(int i2, zzhf zzhfVar, zzhw zzhwVar) throws IOException {
            zzd(i2, 2);
            zzec zzecVar = (zzec) zzhfVar;
            int iZzcf = zzecVar.zzcf();
            if (iZzcf == -1) {
                iZzcf = zzhwVar.zzp(zzecVar);
                zzecVar.zzy(iZzcf);
            }
            zzas(iZzcf);
            zzhwVar.zza(zzhfVar, this.zzss);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zza(int i2, String str) throws IOException {
            zzd(i2, 2);
            zzm(str);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zza(zzeo zzeoVar) throws IOException {
            zzas(zzeoVar.size());
            zzeoVar.zza(this);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzar(int i2) throws IOException {
            if (i2 >= 0) {
                zzas(i2);
            } else {
                zze(i2);
            }
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzas(int i2) throws IOException {
            boolean z2 = zzfe.zzsr;
            byte[] bArr = this.buffer;
            if (z2 && zzdz() >= 10) {
                while ((i2 & WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT) != 0) {
                    int i3 = this.position;
                    this.position = i3 + 1;
                    zziu.zza(bArr, i3, (byte) ((i2 & 127) | 128));
                    i2 >>>= 7;
                }
                int i4 = this.position;
                this.position = i4 + 1;
                zziu.zza(bArr, i4, (byte) i2);
                return;
            }
            while ((i2 & WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT) != 0) {
                try {
                    int i5 = this.position;
                    this.position = i5 + 1;
                    bArr[i5] = (byte) ((i2 & 127) | 128);
                    i2 >>>= 7;
                } catch (IndexOutOfBoundsException e2) {
                    throw new zzc(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.position), Integer.valueOf(this.limit), 1), e2);
                }
            }
            int i6 = this.position;
            this.position = i6 + 1;
            bArr[i6] = (byte) i2;
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzau(int i2) throws IOException {
            try {
                byte[] bArr = this.buffer;
                int i3 = this.position;
                int i4 = i3 + 1;
                this.position = i4;
                bArr[i3] = (byte) i2;
                int i5 = i3 + 2;
                this.position = i5;
                bArr[i4] = (byte) (i2 >> 8);
                int i6 = i3 + 3;
                this.position = i6;
                bArr[i5] = (byte) (i2 >> 16);
                this.position = i3 + 4;
                bArr[i6] = i2 >> Ascii.CAN;
            } catch (IndexOutOfBoundsException e2) {
                throw new zzc(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.position), Integer.valueOf(this.limit), 1), e2);
            }
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzb(int i2, zzeo zzeoVar) throws IOException {
            zzd(1, 3);
            zzf(2, i2);
            zza(3, zzeoVar);
            zzd(1, 4);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzb(int i2, zzhf zzhfVar) throws IOException {
            zzd(1, 3);
            zzf(2, i2);
            zza(3, zzhfVar);
            zzd(1, 4);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzb(int i2, boolean z2) throws IOException {
            zzd(i2, 0);
            zzc(z2 ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzb(zzhf zzhfVar) throws IOException {
            zzas(zzhfVar.zzeq());
            zzhfVar.zzb(this);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzc(byte b2) throws IOException {
            try {
                byte[] bArr = this.buffer;
                int i2 = this.position;
                this.position = i2 + 1;
                bArr[i2] = b2;
            } catch (IndexOutOfBoundsException e2) {
                throw new zzc(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.position), Integer.valueOf(this.limit), 1), e2);
            }
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzc(int i2, long j2) throws IOException {
            zzd(i2, 1);
            zzg(j2);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzd(int i2, int i3) throws IOException {
            zzas((i2 << 3) | i3);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final int zzdz() {
            return this.limit - this.position;
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zze(int i2, int i3) throws IOException {
            zzd(i2, 0);
            zzar(i3);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zze(long j2) throws IOException {
            boolean z2 = zzfe.zzsr;
            byte[] bArr = this.buffer;
            if (z2 && zzdz() >= 10) {
                while ((j2 & (-128)) != 0) {
                    int i2 = this.position;
                    this.position = i2 + 1;
                    zziu.zza(bArr, i2, (byte) ((((int) j2) & 127) | 128));
                    j2 >>>= 7;
                }
                int i3 = this.position;
                this.position = i3 + 1;
                zziu.zza(bArr, i3, (byte) j2);
                return;
            }
            while ((j2 & (-128)) != 0) {
                try {
                    int i4 = this.position;
                    this.position = i4 + 1;
                    bArr[i4] = (byte) ((((int) j2) & 127) | 128);
                    j2 >>>= 7;
                } catch (IndexOutOfBoundsException e2) {
                    throw new zzc(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.position), Integer.valueOf(this.limit), 1), e2);
                }
            }
            int i5 = this.position;
            this.position = i5 + 1;
            bArr[i5] = (byte) j2;
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzf(int i2, int i3) throws IOException {
            zzd(i2, 0);
            zzas(i3);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzf(int i2, byte[] bArr) throws IOException {
            zzas(i2);
            write(bArr, 0, i2);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzg(long j2) throws IOException {
            try {
                byte[] bArr = this.buffer;
                int i2 = this.position;
                int i3 = i2 + 1;
                this.position = i3;
                bArr[i2] = (byte) j2;
                int i4 = i2 + 2;
                this.position = i4;
                bArr[i3] = (byte) (j2 >> 8);
                int i5 = i2 + 3;
                this.position = i5;
                bArr[i4] = (byte) (j2 >> 16);
                int i6 = i2 + 4;
                this.position = i6;
                bArr[i5] = (byte) (j2 >> 24);
                int i7 = i2 + 5;
                this.position = i7;
                bArr[i6] = (byte) (j2 >> 32);
                int i8 = i2 + 6;
                this.position = i8;
                bArr[i7] = (byte) (j2 >> 40);
                int i9 = i2 + 7;
                this.position = i9;
                bArr[i8] = (byte) (j2 >> 48);
                this.position = i2 + 8;
                bArr[i9] = (byte) (j2 >> 56);
            } catch (IndexOutOfBoundsException e2) {
                throw new zzc(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.position), Integer.valueOf(this.limit), 1), e2);
            }
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzh(int i2, int i3) throws IOException {
            zzd(i2, 5);
            zzau(i3);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzm(String str) throws IOException {
            int i2 = this.position;
            try {
                int iZzax = zzfe.zzax(str.length() * 3);
                int iZzax2 = zzfe.zzax(str.length());
                byte[] bArr = this.buffer;
                if (iZzax2 != iZzax) {
                    zzas(zziw.zza(str));
                    this.position = zziw.zza(str, bArr, this.position, zzdz());
                    return;
                }
                int i3 = i2 + iZzax2;
                this.position = i3;
                int iZza = zziw.zza(str, bArr, i3, zzdz());
                this.position = i2;
                zzas((iZza - i2) - iZzax2);
                this.position = iZza;
            } catch (zzja e2) {
                this.position = i2;
                zza(str, e2);
            } catch (IndexOutOfBoundsException e3) {
                throw new zzc(e3);
            }
        }
    }

    public static final class zzb extends zza {
        public final ByteBuffer zzst;
        public final int zzsu;

        public zzb(ByteBuffer byteBuffer) {
            super(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), byteBuffer.remaining());
            this.zzst = byteBuffer;
            this.zzsu = byteBuffer.position();
        }

        @Override // com.google.android.gms.internal.vision.zzfe.zza, com.google.android.gms.internal.vision.zzfe
        public final void flush() {
            this.zzst.position((this.position - this.offset) + this.zzsu);
        }
    }

    public static class zzc extends IOException {
        public zzc() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }

        public zzc(RuntimeException runtimeException) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", runtimeException);
        }

        public zzc(String str) {
            super(str.length() != 0 ? "CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(str) : new String("CodedOutputStream was writing to a flat byte array and ran out of space.: "));
        }

        public zzc(String str, IndexOutOfBoundsException indexOutOfBoundsException) {
            super(str.length() != 0 ? "CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(str) : new String("CodedOutputStream was writing to a flat byte array and ran out of space.: "), indexOutOfBoundsException);
        }
    }

    public static final class zzd extends zzfe {
        public final ByteBuffer zzsv;
        public final ByteBuffer zzsw;

        public zzd(ByteBuffer byteBuffer) {
            super(0);
            this.zzsv = byteBuffer;
            this.zzsw = byteBuffer.duplicate().order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.position();
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void flush() {
            this.zzsv.position(this.zzsw.position());
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void write(byte[] bArr, int i2, int i3) throws IOException {
            try {
                this.zzsw.put(bArr, i2, i3);
            } catch (IndexOutOfBoundsException e2) {
                throw new zzc(e2);
            } catch (BufferOverflowException e3) {
                throw new zzc(e3);
            }
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zza(int i2, long j2) throws IOException {
            zzd(i2, 0);
            zze(j2);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zza(int i2, zzeo zzeoVar) throws IOException {
            zzd(i2, 2);
            zza(zzeoVar);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zza(int i2, zzhf zzhfVar) throws IOException {
            zzd(i2, 2);
            zzb(zzhfVar);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zza(int i2, zzhf zzhfVar, zzhw zzhwVar) throws IOException {
            zzd(i2, 2);
            zzec zzecVar = (zzec) zzhfVar;
            int iZzcf = zzecVar.zzcf();
            if (iZzcf == -1) {
                iZzcf = zzhwVar.zzp(zzecVar);
                zzecVar.zzy(iZzcf);
            }
            zzas(iZzcf);
            zzhwVar.zza(zzhfVar, this.zzss);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zza(int i2, String str) throws IOException {
            zzd(i2, 2);
            zzm(str);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zza(zzeo zzeoVar) throws IOException {
            zzas(zzeoVar.size());
            zzeoVar.zza(this);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzar(int i2) throws IOException {
            if (i2 >= 0) {
                zzas(i2);
            } else {
                zze(i2);
            }
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzas(int i2) throws IOException {
            while (true) {
                int i3 = i2 & WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT;
                ByteBuffer byteBuffer = this.zzsw;
                if (i3 == 0) {
                    byteBuffer.put((byte) i2);
                    return;
                }
                try {
                    byteBuffer.put((byte) ((i2 & 127) | 128));
                    i2 >>>= 7;
                } catch (BufferOverflowException e2) {
                    throw new zzc(e2);
                }
                throw new zzc(e2);
            }
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzau(int i2) throws IOException {
            try {
                this.zzsw.putInt(i2);
            } catch (BufferOverflowException e2) {
                throw new zzc(e2);
            }
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzb(int i2, zzeo zzeoVar) throws IOException {
            zzd(1, 3);
            zzf(2, i2);
            zza(3, zzeoVar);
            zzd(1, 4);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzb(int i2, zzhf zzhfVar) throws IOException {
            zzd(1, 3);
            zzf(2, i2);
            zza(3, zzhfVar);
            zzd(1, 4);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzb(int i2, boolean z2) throws IOException {
            zzd(i2, 0);
            zzc(z2 ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzb(zzhf zzhfVar) throws IOException {
            zzas(zzhfVar.zzeq());
            zzhfVar.zzb(this);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzc(byte b2) throws IOException {
            try {
                this.zzsw.put(b2);
            } catch (BufferOverflowException e2) {
                throw new zzc(e2);
            }
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzc(int i2, long j2) throws IOException {
            zzd(i2, 1);
            zzg(j2);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzd(int i2, int i3) throws IOException {
            zzas((i2 << 3) | i3);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final int zzdz() {
            return this.zzsw.remaining();
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zze(int i2, int i3) throws IOException {
            zzd(i2, 0);
            zzar(i3);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zze(long j2) throws IOException {
            while (true) {
                long j3 = (-128) & j2;
                ByteBuffer byteBuffer = this.zzsw;
                if (j3 == 0) {
                    byteBuffer.put((byte) j2);
                    return;
                }
                try {
                    byteBuffer.put((byte) ((((int) j2) & 127) | 128));
                    j2 >>>= 7;
                } catch (BufferOverflowException e2) {
                    throw new zzc(e2);
                }
                throw new zzc(e2);
            }
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzf(int i2, int i3) throws IOException {
            zzd(i2, 0);
            zzas(i3);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzf(int i2, byte[] bArr) throws IOException {
            zzas(i2);
            write(bArr, 0, i2);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzg(long j2) throws IOException {
            try {
                this.zzsw.putLong(j2);
            } catch (BufferOverflowException e2) {
                throw new zzc(e2);
            }
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzh(int i2, int i3) throws IOException {
            zzd(i2, 5);
            zzau(i3);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzm(String str) throws IOException {
            ByteBuffer byteBuffer = this.zzsw;
            int iPosition = byteBuffer.position();
            try {
                int iZzax = zzfe.zzax(str.length() * 3);
                int iZzax2 = zzfe.zzax(str.length());
                if (iZzax2 != iZzax) {
                    zzas(zziw.zza(str));
                    try {
                        zziw.zza(str, byteBuffer);
                        return;
                    } catch (IndexOutOfBoundsException e2) {
                        throw new zzc(e2);
                    }
                }
                int iPosition2 = byteBuffer.position() + iZzax2;
                byteBuffer.position(iPosition2);
                try {
                    zziw.zza(str, byteBuffer);
                    int iPosition3 = byteBuffer.position();
                    byteBuffer.position(iPosition);
                    zzas(iPosition3 - iPosition2);
                    byteBuffer.position(iPosition3);
                } catch (IndexOutOfBoundsException e3) {
                    throw new zzc(e3);
                }
            } catch (zzja e4) {
                byteBuffer.position(iPosition);
                zza(str, e4);
            } catch (IllegalArgumentException e5) {
                throw new zzc(e5);
            }
        }
    }

    public static final class zze extends zzfe {
        public final ByteBuffer zzsv;
        public final ByteBuffer zzsw;
        public final long zzsx;
        public final long zzsz;
        public final long zzta;
        public long zztb;

        public zze(ByteBuffer byteBuffer) {
            super(0);
            this.zzsv = byteBuffer;
            this.zzsw = byteBuffer.duplicate().order(ByteOrder.LITTLE_ENDIAN);
            long jZzb = zziu.zzb(byteBuffer);
            this.zzsx = jZzb;
            long jPosition = ((long) byteBuffer.position()) + jZzb;
            long jLimit = jZzb + ((long) byteBuffer.limit());
            this.zzsz = jLimit;
            this.zzta = jLimit - 10;
            this.zztb = jPosition;
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void flush() {
            this.zzsv.position((int) (this.zztb - this.zzsx));
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void write(byte[] bArr, int i2, int i3) throws IOException {
            long j2 = this.zzsz;
            if (bArr != null && i2 >= 0 && i3 >= 0 && bArr.length - i3 >= i2) {
                long j3 = i3;
                long j4 = j2 - j3;
                long j5 = this.zztb;
                if (j4 >= j5) {
                    zziu.zza(bArr, i2, j5, j3);
                    this.zztb += j3;
                    return;
                }
            }
            if (bArr != null) {
                throw new zzc(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(this.zztb), Long.valueOf(j2), Integer.valueOf(i3)));
            }
            throw new NullPointerException("value");
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zza(int i2, long j2) throws IOException {
            zzd(i2, 0);
            zze(j2);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zza(int i2, zzeo zzeoVar) throws IOException {
            zzd(i2, 2);
            zza(zzeoVar);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zza(int i2, zzhf zzhfVar) throws IOException {
            zzd(i2, 2);
            zzb(zzhfVar);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zza(int i2, zzhf zzhfVar, zzhw zzhwVar) throws IOException {
            zzd(i2, 2);
            zzec zzecVar = (zzec) zzhfVar;
            int iZzcf = zzecVar.zzcf();
            if (iZzcf == -1) {
                iZzcf = zzhwVar.zzp(zzecVar);
                zzecVar.zzy(iZzcf);
            }
            zzas(iZzcf);
            zzhwVar.zza(zzhfVar, this.zzss);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zza(int i2, String str) throws IOException {
            zzd(i2, 2);
            zzm(str);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zza(zzeo zzeoVar) throws IOException {
            zzas(zzeoVar.size());
            zzeoVar.zza(this);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzar(int i2) throws IOException {
            if (i2 >= 0) {
                zzas(i2);
            } else {
                zze(i2);
            }
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzas(int i2) throws IOException {
            if (this.zztb <= this.zzta) {
                while ((i2 & WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT) != 0) {
                    long j2 = this.zztb;
                    this.zztb = j2 + 1;
                    zziu.zza(j2, (byte) ((i2 & 127) | 128));
                    i2 >>>= 7;
                }
                long j3 = this.zztb;
                this.zztb = 1 + j3;
                zziu.zza(j3, (byte) i2);
                return;
            }
            while (true) {
                long j4 = this.zztb;
                long j5 = this.zzsz;
                if (j4 >= j5) {
                    throw new zzc(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(this.zztb), Long.valueOf(j5), 1));
                }
                if ((i2 & WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT) == 0) {
                    this.zztb = 1 + j4;
                    zziu.zza(j4, (byte) i2);
                    return;
                } else {
                    this.zztb = j4 + 1;
                    zziu.zza(j4, (byte) ((i2 & 127) | 128));
                    i2 >>>= 7;
                }
            }
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzau(int i2) throws IOException {
            this.zzsw.putInt((int) (this.zztb - this.zzsx), i2);
            this.zztb += 4;
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzb(int i2, zzeo zzeoVar) throws IOException {
            zzd(1, 3);
            zzf(2, i2);
            zza(3, zzeoVar);
            zzd(1, 4);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzb(int i2, zzhf zzhfVar) throws IOException {
            zzd(1, 3);
            zzf(2, i2);
            zza(3, zzhfVar);
            zzd(1, 4);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzb(int i2, boolean z2) throws IOException {
            zzd(i2, 0);
            zzc(z2 ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzb(zzhf zzhfVar) throws IOException {
            zzas(zzhfVar.zzeq());
            zzhfVar.zzb(this);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzc(byte b2) throws IOException {
            long j2 = this.zztb;
            long j3 = this.zzsz;
            if (j2 >= j3) {
                throw new zzc(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(this.zztb), Long.valueOf(j3), 1));
            }
            this.zztb = 1 + j2;
            zziu.zza(j2, b2);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzc(int i2, long j2) throws IOException {
            zzd(i2, 1);
            zzg(j2);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzd(int i2, int i3) throws IOException {
            zzas((i2 << 3) | i3);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final int zzdz() {
            return (int) (this.zzsz - this.zztb);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zze(int i2, int i3) throws IOException {
            zzd(i2, 0);
            zzar(i3);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zze(long j2) throws IOException {
            if (this.zztb <= this.zzta) {
                while ((j2 & (-128)) != 0) {
                    long j3 = this.zztb;
                    this.zztb = j3 + 1;
                    zziu.zza(j3, (byte) ((((int) j2) & 127) | 128));
                    j2 >>>= 7;
                }
                long j4 = this.zztb;
                this.zztb = 1 + j4;
                zziu.zza(j4, (byte) j2);
                return;
            }
            while (true) {
                long j5 = this.zztb;
                long j6 = this.zzsz;
                if (j5 >= j6) {
                    throw new zzc(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(this.zztb), Long.valueOf(j6), 1));
                }
                if ((j2 & (-128)) == 0) {
                    this.zztb = 1 + j5;
                    zziu.zza(j5, (byte) j2);
                    return;
                } else {
                    this.zztb = j5 + 1;
                    zziu.zza(j5, (byte) ((((int) j2) & 127) | 128));
                    j2 >>>= 7;
                }
            }
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzf(int i2, int i3) throws IOException {
            zzd(i2, 0);
            zzas(i3);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzf(int i2, byte[] bArr) throws IOException {
            zzas(i2);
            write(bArr, 0, i2);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzg(long j2) throws IOException {
            this.zzsw.putLong((int) (this.zztb - this.zzsx), j2);
            this.zztb += 8;
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzh(int i2, int i3) throws IOException {
            zzd(i2, 5);
            zzau(i3);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzm(String str) throws IOException {
            long j2 = this.zzsx;
            ByteBuffer byteBuffer = this.zzsw;
            long j3 = this.zztb;
            try {
                int iZzax = zzfe.zzax(str.length() * 3);
                int iZzax2 = zzfe.zzax(str.length());
                if (iZzax2 != iZzax) {
                    int iZza = zziw.zza(str);
                    zzas(iZza);
                    byteBuffer.position((int) (this.zztb - j2));
                    zziw.zza(str, byteBuffer);
                    this.zztb += (long) iZza;
                    return;
                }
                int i2 = ((int) (this.zztb - j2)) + iZzax2;
                byteBuffer.position(i2);
                zziw.zza(str, byteBuffer);
                int iPosition = byteBuffer.position() - i2;
                zzas(iPosition);
                this.zztb += (long) iPosition;
            } catch (zzja e2) {
                this.zztb = j3;
                byteBuffer.position((int) (j3 - j2));
                zza(str, e2);
            } catch (IllegalArgumentException e3) {
                throw new zzc(e3);
            } catch (IndexOutOfBoundsException e4) {
                throw new zzc(e4);
            }
        }
    }

    private zzfe() {
    }

    public /* synthetic */ zzfe(int i2) {
        this();
    }

    public static int zza(int i2, zzgm zzgmVar) {
        int iZzeq;
        int iZzav = zzav(i2);
        if (zzgmVar.zzyj != null) {
            iZzeq = zzgmVar.zzyj.size();
        } else {
            iZzeq = zzgmVar.zzyi != null ? zzgmVar.zzyi.zzeq() : 0;
        }
        return zzax(iZzeq) + iZzeq + iZzav;
    }

    public static int zza(zzgm zzgmVar) {
        int iZzeq;
        if (zzgmVar.zzyj != null) {
            iZzeq = zzgmVar.zzyj.size();
        } else {
            iZzeq = zzgmVar.zzyi != null ? zzgmVar.zzyi.zzeq() : 0;
        }
        return zzax(iZzeq) + iZzeq;
    }

    public static zzfe zza(ByteBuffer byteBuffer) {
        if (byteBuffer.hasArray()) {
            return new zzb(byteBuffer);
        }
        if (!byteBuffer.isDirect() || byteBuffer.isReadOnly()) {
            throw new IllegalArgumentException("ByteBuffer is read-only");
        }
        return zziu.zzhi() ? new zze(byteBuffer) : new zzd(byteBuffer);
    }

    public static int zzav(int i2) {
        return zzax(i2 << 3);
    }

    public static int zzaw(int i2) {
        if (i2 >= 0) {
            return zzax(i2);
        }
        return 10;
    }

    public static int zzax(int i2) {
        if ((i2 & WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT) == 0) {
            return 1;
        }
        if ((i2 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i2) == 0) {
            return 3;
        }
        return (i2 & (-268435456)) == 0 ? 4 : 5;
    }

    public static int zzay(int i2) {
        return zzax(zzbc(i2));
    }

    public static int zzaz(int i2) {
        return 4;
    }

    public static int zzb(double d2) {
        return 8;
    }

    public static int zzb(int i2, double d2) {
        return zzav(i2) + 8;
    }

    public static int zzb(int i2, float f2) {
        return zzav(i2) + 4;
    }

    public static int zzb(int i2, zzgm zzgmVar) {
        return zza(3, zzgmVar) + zzj(2, i2) + (zzav(1) << 1);
    }

    public static int zzb(int i2, zzhf zzhfVar, zzhw zzhwVar) {
        return zzb(zzhfVar, zzhwVar) + zzav(i2);
    }

    public static int zzb(int i2, String str) {
        return zzn(str) + zzav(i2);
    }

    public static int zzb(zzeo zzeoVar) {
        int size = zzeoVar.size();
        return zzax(size) + size;
    }

    public static int zzb(zzhf zzhfVar, zzhw zzhwVar) {
        zzec zzecVar = (zzec) zzhfVar;
        int iZzcf = zzecVar.zzcf();
        if (iZzcf == -1) {
            iZzcf = zzhwVar.zzp(zzecVar);
            zzecVar.zzy(iZzcf);
        }
        return zzax(iZzcf) + iZzcf;
    }

    public static int zzba(int i2) {
        return 4;
    }

    public static int zzbb(int i2) {
        return zzaw(i2);
    }

    private static int zzbc(int i2) {
        return (i2 >> 31) ^ (i2 << 1);
    }

    @Deprecated
    public static int zzbd(int i2) {
        return zzax(i2);
    }

    public static int zzc(int i2, zzeo zzeoVar) {
        int iZzav = zzav(i2);
        int size = zzeoVar.size();
        return zzax(size) + size + iZzav;
    }

    public static int zzc(int i2, zzhf zzhfVar) {
        return zzc(zzhfVar) + zzav(i2);
    }

    @Deprecated
    public static int zzc(int i2, zzhf zzhfVar, zzhw zzhwVar) {
        int iZzav = zzav(i2) << 1;
        zzec zzecVar = (zzec) zzhfVar;
        int iZzcf = zzecVar.zzcf();
        if (iZzcf == -1) {
            iZzcf = zzhwVar.zzp(zzecVar);
            zzecVar.zzy(iZzcf);
        }
        return iZzav + iZzcf;
    }

    public static int zzc(int i2, boolean z2) {
        return zzav(i2) + 1;
    }

    public static int zzc(zzhf zzhfVar) {
        int iZzeq = zzhfVar.zzeq();
        return zzax(iZzeq) + iZzeq;
    }

    public static int zzd(int i2, long j2) {
        return zzi(j2) + zzav(i2);
    }

    public static int zzd(int i2, zzeo zzeoVar) {
        return zzc(3, zzeoVar) + zzj(2, i2) + (zzav(1) << 1);
    }

    public static int zzd(int i2, zzhf zzhfVar) {
        return zzc(3, zzhfVar) + zzj(2, i2) + (zzav(1) << 1);
    }

    @Deprecated
    public static int zzd(zzhf zzhfVar) {
        return zzhfVar.zzeq();
    }

    public static int zze(int i2, long j2) {
        return zzi(j2) + zzav(i2);
    }

    public static int zzf(int i2, long j2) {
        return zzi(zzm(j2)) + zzav(i2);
    }

    public static int zzg(float f2) {
        return 4;
    }

    public static int zzg(int i2, long j2) {
        return zzav(i2) + 8;
    }

    public static zzfe zzg(byte[] bArr) {
        return new zza(bArr, 0, bArr.length);
    }

    public static int zzh(int i2, long j2) {
        return zzav(i2) + 8;
    }

    public static int zzh(long j2) {
        return zzi(j2);
    }

    public static int zzh(byte[] bArr) {
        int length = bArr.length;
        return zzax(length) + length;
    }

    public static int zzi(int i2, int i3) {
        return zzaw(i3) + zzav(i2);
    }

    public static int zzi(long j2) {
        int i2;
        if (((-128) & j2) == 0) {
            return 1;
        }
        if (j2 < 0) {
            return 10;
        }
        if (((-34359738368L) & j2) != 0) {
            j2 >>>= 28;
            i2 = 6;
        } else {
            i2 = 2;
        }
        if (((-2097152) & j2) != 0) {
            i2 += 2;
            j2 >>>= 14;
        }
        return (j2 & (-16384)) != 0 ? i2 + 1 : i2;
    }

    public static int zzi(boolean z2) {
        return 1;
    }

    public static int zzj(int i2, int i3) {
        return zzax(i3) + zzav(i2);
    }

    public static int zzj(long j2) {
        return zzi(zzm(j2));
    }

    public static int zzk(int i2, int i3) {
        return zzax(zzbc(i3)) + zzav(i2);
    }

    public static int zzk(long j2) {
        return 8;
    }

    public static int zzl(int i2, int i3) {
        return zzav(i2) + 4;
    }

    public static int zzl(long j2) {
        return 8;
    }

    public static int zzm(int i2, int i3) {
        return zzav(i2) + 4;
    }

    private static long zzm(long j2) {
        return (j2 >> 63) ^ (j2 << 1);
    }

    public static int zzn(int i2, int i3) {
        return zzaw(i3) + zzav(i2);
    }

    public static int zzn(String str) {
        int length;
        try {
            length = zziw.zza(str);
        } catch (zzja unused) {
            length = str.getBytes(zzga.UTF_8).length;
        }
        return zzax(length) + length;
    }

    public abstract void flush() throws IOException;

    public abstract void write(byte[] bArr, int i2, int i3) throws IOException;

    @Override // com.google.android.gms.internal.vision.zzen
    public void zza(int i2, int i3, byte[] bArr) throws IOException {
        write(bArr, i2, i3);
    }

    public abstract void zza(int i2, long j2) throws IOException;

    public abstract void zza(int i2, zzeo zzeoVar) throws IOException;

    public abstract void zza(int i2, zzhf zzhfVar) throws IOException;

    public abstract void zza(int i2, zzhf zzhfVar, zzhw zzhwVar) throws IOException;

    public abstract void zza(int i2, String str) throws IOException;

    public abstract void zza(zzeo zzeoVar) throws IOException;

    public final void zza(String str, zzja zzjaVar) throws IOException {
        logger.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) zzjaVar);
        byte[] bytes = str.getBytes(zzga.UTF_8);
        try {
            zzas(bytes.length);
            zza(0, bytes.length, bytes);
        } catch (zzc e2) {
            throw e2;
        } catch (IndexOutOfBoundsException e3) {
            throw new zzc(e3);
        }
    }

    public abstract void zzar(int i2) throws IOException;

    public abstract void zzas(int i2) throws IOException;

    public final void zzat(int i2) throws IOException {
        zzas(zzbc(i2));
    }

    public abstract void zzau(int i2) throws IOException;

    public final void zzb(int i2, long j2) throws IOException {
        zza(i2, zzm(j2));
    }

    public abstract void zzb(int i2, zzeo zzeoVar) throws IOException;

    public abstract void zzb(int i2, zzhf zzhfVar) throws IOException;

    public abstract void zzb(int i2, boolean z2) throws IOException;

    public abstract void zzb(zzhf zzhfVar) throws IOException;

    public abstract void zzc(byte b2) throws IOException;

    public abstract void zzc(int i2, long j2) throws IOException;

    public abstract void zzd(int i2, int i3) throws IOException;

    public abstract int zzdz();

    public abstract void zze(int i2, int i3) throws IOException;

    public abstract void zze(long j2) throws IOException;

    public abstract void zzf(int i2, int i3) throws IOException;

    public abstract void zzf(int i2, byte[] bArr) throws IOException;

    public final void zzf(long j2) throws IOException {
        zze(zzm(j2));
    }

    public final void zzg(int i2, int i3) throws IOException {
        zzf(i2, zzbc(i3));
    }

    public abstract void zzg(long j2) throws IOException;

    public abstract void zzh(int i2, int i3) throws IOException;

    public abstract void zzm(String str) throws IOException;
}
