package com.google.android.gms.internal.clearcut;

import androidx.work.WorkInfo;
import com.google.common.base.Ascii;
import java.io.IOException;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes8.dex */
public abstract class zzbn extends zzba {
    private static final Logger logger = Logger.getLogger(zzbn.class.getName());
    private static final boolean zzfy = zzfd.zzed();
    public zzbp zzfz;

    public static class zza extends zzbn {
        public final byte[] buffer;
        public final int limit;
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
            this.position = i2;
            this.limit = i4;
        }

        public final void write(byte[] bArr, int i2, int i3) throws IOException {
            try {
                System.arraycopy(bArr, i2, this.buffer, this.position, i3);
                this.position += i3;
            } catch (IndexOutOfBoundsException e2) {
                throw new zzc(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.position), Integer.valueOf(this.limit), Integer.valueOf(i3)), e2);
            }
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zza(byte b2) throws IOException {
            try {
                byte[] bArr = this.buffer;
                int i2 = this.position;
                this.position = i2 + 1;
                bArr[i2] = b2;
            } catch (IndexOutOfBoundsException e2) {
                throw new zzc(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.position), Integer.valueOf(this.limit), 1), e2);
            }
        }

        @Override // com.google.android.gms.internal.clearcut.zzba
        public final void zza(int i2, int i3, byte[] bArr) throws IOException {
            write(bArr, i2, i3);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zza(int i2, long j2) throws IOException {
            zzb(i2, 0);
            zzb(j2);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zza(int i2, zzbb zzbbVar) throws IOException {
            zzb(i2, 2);
            zza(zzbbVar);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zza(int i2, zzdo zzdoVar, zzef zzefVar) throws IOException {
            zzb(i2, 2);
            zzas zzasVar = (zzas) zzdoVar;
            int iZzs = zzasVar.zzs();
            if (iZzs == -1) {
                iZzs = zzefVar.zzm(zzasVar);
                zzasVar.zzf(iZzs);
            }
            zzo(iZzs);
            zzefVar.zza(zzdoVar, this.zzfz);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zza(int i2, String str) throws IOException {
            zzb(i2, 2);
            zzg(str);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zza(zzbb zzbbVar) throws IOException {
            zzo(zzbbVar.size());
            zzbbVar.zza(this);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final int zzag() {
            return this.limit - this.position;
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzb(int i2, int i3) throws IOException {
            zzo((i2 << 3) | i3);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzb(int i2, zzbb zzbbVar) throws IOException {
            zzb(1, 3);
            zzd(2, i2);
            zza(3, zzbbVar);
            zzb(1, 4);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzb(int i2, zzdo zzdoVar) throws IOException {
            zzb(1, 3);
            zzd(2, i2);
            zzb(3, 2);
            zzb(zzdoVar);
            zzb(1, 4);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzb(int i2, boolean z2) throws IOException {
            zzb(i2, 0);
            zza(z2 ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzb(long j2) throws IOException {
            boolean z2 = zzbn.zzfy;
            byte[] bArr = this.buffer;
            if (z2 && zzag() >= 10) {
                while ((j2 & (-128)) != 0) {
                    int i2 = this.position;
                    this.position = i2 + 1;
                    zzfd.zza(bArr, i2, (byte) ((((int) j2) & 127) | 128));
                    j2 >>>= 7;
                }
                int i3 = this.position;
                this.position = i3 + 1;
                zzfd.zza(bArr, i3, (byte) j2);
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

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzb(zzdo zzdoVar) throws IOException {
            zzo(zzdoVar.zzas());
            zzdoVar.zzb(this);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzc(int i2, int i3) throws IOException {
            zzb(i2, 0);
            zzn(i3);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzc(int i2, long j2) throws IOException {
            zzb(i2, 1);
            zzd(j2);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzd(int i2, int i3) throws IOException {
            zzb(i2, 0);
            zzo(i3);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzd(int i2, byte[] bArr) throws IOException {
            zzo(i2);
            write(bArr, 0, i2);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzd(long j2) throws IOException {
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

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzf(int i2, int i3) throws IOException {
            zzb(i2, 5);
            zzq(i3);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzg(String str) throws IOException {
            int iZza;
            int i2 = this.position;
            try {
                int iZzt = zzbn.zzt(str.length() * 3);
                int iZzt2 = zzbn.zzt(str.length());
                byte[] bArr = this.buffer;
                if (iZzt2 == iZzt) {
                    int i3 = i2 + iZzt2;
                    this.position = i3;
                    iZza = zzff.zza(str, bArr, i3, zzag());
                    this.position = i2;
                    zzo((iZza - i2) - iZzt2);
                } else {
                    zzo(zzff.zza(str));
                    iZza = zzff.zza(str, bArr, this.position, zzag());
                }
                this.position = iZza;
            } catch (zzfi e2) {
                this.position = i2;
                zza(str, e2);
            } catch (IndexOutOfBoundsException e3) {
                throw new zzc(e3);
            }
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzn(int i2) throws IOException {
            if (i2 >= 0) {
                zzo(i2);
            } else {
                zzb(i2);
            }
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzo(int i2) throws IOException {
            boolean z2 = zzbn.zzfy;
            byte[] bArr = this.buffer;
            if (z2 && zzag() >= 10) {
                while ((i2 & WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT) != 0) {
                    int i3 = this.position;
                    this.position = i3 + 1;
                    zzfd.zza(bArr, i3, (byte) ((i2 & 127) | 128));
                    i2 >>>= 7;
                }
                int i4 = this.position;
                this.position = i4 + 1;
                zzfd.zza(bArr, i4, (byte) i2);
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

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzq(int i2) throws IOException {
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
    }

    public static final class zzb extends zza {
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

    public static final class zzd extends zzbn {
        public final ByteBuffer zzgd;

        public zzd(ByteBuffer byteBuffer) {
            super(0);
            this.zzgd = byteBuffer.duplicate().order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.position();
        }

        public final void write(byte[] bArr, int i2, int i3) throws IOException {
            try {
                this.zzgd.put(bArr, i2, i3);
            } catch (IndexOutOfBoundsException e2) {
                throw new zzc(e2);
            } catch (BufferOverflowException e3) {
                throw new zzc(e3);
            }
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zza(byte b2) throws IOException {
            try {
                this.zzgd.put(b2);
            } catch (BufferOverflowException e2) {
                throw new zzc(e2);
            }
        }

        @Override // com.google.android.gms.internal.clearcut.zzba
        public final void zza(int i2, int i3, byte[] bArr) throws IOException {
            write(bArr, i2, i3);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zza(int i2, long j2) throws IOException {
            zzb(i2, 0);
            zzb(j2);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zza(int i2, zzbb zzbbVar) throws IOException {
            zzb(i2, 2);
            zza(zzbbVar);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zza(int i2, zzdo zzdoVar, zzef zzefVar) throws IOException {
            zzb(i2, 2);
            zzas zzasVar = (zzas) zzdoVar;
            int iZzs = zzasVar.zzs();
            if (iZzs == -1) {
                iZzs = zzefVar.zzm(zzasVar);
                zzasVar.zzf(iZzs);
            }
            zzo(iZzs);
            zzefVar.zza(zzdoVar, this.zzfz);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zza(int i2, String str) throws IOException {
            zzb(i2, 2);
            zzg(str);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zza(zzbb zzbbVar) throws IOException {
            zzo(zzbbVar.size());
            zzbbVar.zza(this);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final int zzag() {
            return this.zzgd.remaining();
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzb(int i2, int i3) throws IOException {
            zzo((i2 << 3) | i3);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzb(int i2, zzbb zzbbVar) throws IOException {
            zzb(1, 3);
            zzd(2, i2);
            zza(3, zzbbVar);
            zzb(1, 4);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzb(int i2, zzdo zzdoVar) throws IOException {
            zzb(1, 3);
            zzd(2, i2);
            zzb(3, 2);
            zzb(zzdoVar);
            zzb(1, 4);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzb(int i2, boolean z2) throws IOException {
            zzb(i2, 0);
            zza(z2 ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzb(long j2) throws IOException {
            while (true) {
                long j3 = (-128) & j2;
                ByteBuffer byteBuffer = this.zzgd;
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

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzb(zzdo zzdoVar) throws IOException {
            zzo(zzdoVar.zzas());
            zzdoVar.zzb(this);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzc(int i2, int i3) throws IOException {
            zzb(i2, 0);
            zzn(i3);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzc(int i2, long j2) throws IOException {
            zzb(i2, 1);
            zzd(j2);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzd(int i2, int i3) throws IOException {
            zzb(i2, 0);
            zzo(i3);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzd(int i2, byte[] bArr) throws IOException {
            zzo(i2);
            write(bArr, 0, i2);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzd(long j2) throws IOException {
            try {
                this.zzgd.putLong(j2);
            } catch (BufferOverflowException e2) {
                throw new zzc(e2);
            }
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzf(int i2, int i3) throws IOException {
            zzb(i2, 5);
            zzq(i3);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzg(String str) throws IOException {
            ByteBuffer byteBuffer = this.zzgd;
            int iPosition = byteBuffer.position();
            try {
                int iZzt = zzbn.zzt(str.length() * 3);
                int iZzt2 = zzbn.zzt(str.length());
                if (iZzt2 != iZzt) {
                    zzo(zzff.zza(str));
                    try {
                        zzff.zza(str, byteBuffer);
                        return;
                    } catch (IndexOutOfBoundsException e2) {
                        throw new zzc(e2);
                    }
                }
                int iPosition2 = byteBuffer.position() + iZzt2;
                byteBuffer.position(iPosition2);
                try {
                    zzff.zza(str, byteBuffer);
                    int iPosition3 = byteBuffer.position();
                    byteBuffer.position(iPosition);
                    zzo(iPosition3 - iPosition2);
                    byteBuffer.position(iPosition3);
                } catch (IndexOutOfBoundsException e3) {
                    throw new zzc(e3);
                }
            } catch (zzfi e4) {
                byteBuffer.position(iPosition);
                zza(str, e4);
            } catch (IllegalArgumentException e5) {
                throw new zzc(e5);
            }
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzn(int i2) throws IOException {
            if (i2 >= 0) {
                zzo(i2);
            } else {
                zzb(i2);
            }
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzo(int i2) throws IOException {
            while (true) {
                int i3 = i2 & WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT;
                ByteBuffer byteBuffer = this.zzgd;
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

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzq(int i2) throws IOException {
            try {
                this.zzgd.putInt(i2);
            } catch (BufferOverflowException e2) {
                throw new zzc(e2);
            }
        }
    }

    public static final class zze extends zzbn {
        public final ByteBuffer zzgd;
        public final long zzge;
        public final long zzgg;
        public final long zzgh;
        public long zzgi;

        public zze(ByteBuffer byteBuffer) {
            super(0);
            this.zzgd = byteBuffer.duplicate().order(ByteOrder.LITTLE_ENDIAN);
            long jZzb = zzfd.zzb(byteBuffer);
            this.zzge = jZzb;
            long jPosition = ((long) byteBuffer.position()) + jZzb;
            long jLimit = jZzb + ((long) byteBuffer.limit());
            this.zzgg = jLimit;
            this.zzgh = jLimit - 10;
            this.zzgi = jPosition;
        }

        public final void write(byte[] bArr, int i2, int i3) throws IOException {
            long j2 = this.zzgg;
            if (bArr != null && i2 >= 0 && i3 >= 0 && bArr.length - i3 >= i2) {
                long j3 = i3;
                long j4 = j2 - j3;
                long j5 = this.zzgi;
                if (j4 >= j5) {
                    zzfd.zza(bArr, i2, j5, j3);
                    this.zzgi += j3;
                    return;
                }
            }
            if (bArr != null) {
                throw new zzc(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(this.zzgi), Long.valueOf(j2), Integer.valueOf(i3)));
            }
            throw new NullPointerException("value");
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zza(byte b2) throws IOException {
            long j2 = this.zzgi;
            long j3 = this.zzgg;
            if (j2 >= j3) {
                throw new zzc(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(this.zzgi), Long.valueOf(j3), 1));
            }
            this.zzgi = 1 + j2;
            zzfd.zza(j2, b2);
        }

        @Override // com.google.android.gms.internal.clearcut.zzba
        public final void zza(int i2, int i3, byte[] bArr) throws IOException {
            write(bArr, i2, i3);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zza(int i2, long j2) throws IOException {
            zzb(i2, 0);
            zzb(j2);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zza(int i2, zzbb zzbbVar) throws IOException {
            zzb(i2, 2);
            zza(zzbbVar);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zza(int i2, zzdo zzdoVar, zzef zzefVar) throws IOException {
            zzb(i2, 2);
            zzas zzasVar = (zzas) zzdoVar;
            int iZzs = zzasVar.zzs();
            if (iZzs == -1) {
                iZzs = zzefVar.zzm(zzasVar);
                zzasVar.zzf(iZzs);
            }
            zzo(iZzs);
            zzefVar.zza(zzdoVar, this.zzfz);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zza(int i2, String str) throws IOException {
            zzb(i2, 2);
            zzg(str);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zza(zzbb zzbbVar) throws IOException {
            zzo(zzbbVar.size());
            zzbbVar.zza(this);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final int zzag() {
            return (int) (this.zzgg - this.zzgi);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzb(int i2, int i3) throws IOException {
            zzo((i2 << 3) | i3);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzb(int i2, zzbb zzbbVar) throws IOException {
            zzb(1, 3);
            zzd(2, i2);
            zza(3, zzbbVar);
            zzb(1, 4);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzb(int i2, zzdo zzdoVar) throws IOException {
            zzb(1, 3);
            zzd(2, i2);
            zzb(3, 2);
            zzb(zzdoVar);
            zzb(1, 4);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzb(int i2, boolean z2) throws IOException {
            zzb(i2, 0);
            zza(z2 ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzb(long j2) throws IOException {
            if (this.zzgi <= this.zzgh) {
                while ((j2 & (-128)) != 0) {
                    long j3 = this.zzgi;
                    this.zzgi = j3 + 1;
                    zzfd.zza(j3, (byte) ((((int) j2) & 127) | 128));
                    j2 >>>= 7;
                }
                long j4 = this.zzgi;
                this.zzgi = 1 + j4;
                zzfd.zza(j4, (byte) j2);
                return;
            }
            while (true) {
                long j5 = this.zzgi;
                long j6 = this.zzgg;
                if (j5 >= j6) {
                    throw new zzc(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(this.zzgi), Long.valueOf(j6), 1));
                }
                if ((j2 & (-128)) == 0) {
                    this.zzgi = 1 + j5;
                    zzfd.zza(j5, (byte) j2);
                    return;
                } else {
                    this.zzgi = j5 + 1;
                    zzfd.zza(j5, (byte) ((((int) j2) & 127) | 128));
                    j2 >>>= 7;
                }
            }
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzb(zzdo zzdoVar) throws IOException {
            zzo(zzdoVar.zzas());
            zzdoVar.zzb(this);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzc(int i2, int i3) throws IOException {
            zzb(i2, 0);
            zzn(i3);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzc(int i2, long j2) throws IOException {
            zzb(i2, 1);
            zzd(j2);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzd(int i2, int i3) throws IOException {
            zzb(i2, 0);
            zzo(i3);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzd(int i2, byte[] bArr) throws IOException {
            zzo(i2);
            write(bArr, 0, i2);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzd(long j2) throws IOException {
            this.zzgd.putLong((int) (this.zzgi - this.zzge), j2);
            this.zzgi += 8;
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzf(int i2, int i3) throws IOException {
            zzb(i2, 5);
            zzq(i3);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzg(String str) throws IOException {
            long j2 = this.zzge;
            ByteBuffer byteBuffer = this.zzgd;
            long j3 = this.zzgi;
            try {
                int iZzt = zzbn.zzt(str.length() * 3);
                int iZzt2 = zzbn.zzt(str.length());
                if (iZzt2 != iZzt) {
                    int iZza = zzff.zza(str);
                    zzo(iZza);
                    byteBuffer.position((int) (this.zzgi - j2));
                    zzff.zza(str, byteBuffer);
                    this.zzgi += (long) iZza;
                    return;
                }
                int i2 = ((int) (this.zzgi - j2)) + iZzt2;
                byteBuffer.position(i2);
                zzff.zza(str, byteBuffer);
                int iPosition = byteBuffer.position() - i2;
                zzo(iPosition);
                this.zzgi += (long) iPosition;
            } catch (zzfi e2) {
                this.zzgi = j3;
                byteBuffer.position((int) (j3 - j2));
                zza(str, e2);
            } catch (IllegalArgumentException e3) {
                throw new zzc(e3);
            } catch (IndexOutOfBoundsException e4) {
                throw new zzc(e4);
            }
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzn(int i2) throws IOException {
            if (i2 >= 0) {
                zzo(i2);
            } else {
                zzb(i2);
            }
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzo(int i2) throws IOException {
            long j2;
            if (this.zzgi <= this.zzgh) {
                while (true) {
                    int i3 = i2 & WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT;
                    j2 = this.zzgi;
                    if (i3 == 0) {
                        break;
                    }
                    this.zzgi = j2 + 1;
                    zzfd.zza(j2, (byte) ((i2 & 127) | 128));
                    i2 >>>= 7;
                }
            } else {
                while (true) {
                    j2 = this.zzgi;
                    long j3 = this.zzgg;
                    if (j2 >= j3) {
                        throw new zzc(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(this.zzgi), Long.valueOf(j3), 1));
                    }
                    if ((i2 & WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT) != 0) {
                        this.zzgi = j2 + 1;
                        zzfd.zza(j2, (byte) ((i2 & 127) | 128));
                        i2 >>>= 7;
                    }
                }
            }
            this.zzgi = 1 + j2;
            zzfd.zza(j2, (byte) i2);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzq(int i2) throws IOException {
            this.zzgd.putInt((int) (this.zzgi - this.zzge), i2);
            this.zzgi += 4;
        }
    }

    private zzbn() {
    }

    public /* synthetic */ zzbn(int i2) {
        this();
    }

    public static int zza(int i2, zzcv zzcvVar) {
        int iZzas;
        int iZzr = zzr(i2);
        if (zzcvVar.zzlp != null) {
            iZzas = zzcvVar.zzlp.size();
        } else {
            iZzas = zzcvVar.zzlo != null ? zzcvVar.zzlo.zzas() : 0;
        }
        return zzt(iZzas) + iZzas + iZzr;
    }

    public static int zza(zzcv zzcvVar) {
        int iZzas;
        if (zzcvVar.zzlp != null) {
            iZzas = zzcvVar.zzlp.size();
        } else {
            iZzas = zzcvVar.zzlo != null ? zzcvVar.zzlo.zzas() : 0;
        }
        return zzt(iZzas) + iZzas;
    }

    public static zzbn zza(ByteBuffer byteBuffer) {
        if (byteBuffer.hasArray()) {
            zzb zzbVar = new zzb(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), byteBuffer.remaining());
            byteBuffer.position();
            return zzbVar;
        }
        if (!byteBuffer.isDirect() || byteBuffer.isReadOnly()) {
            throw new IllegalArgumentException("ByteBuffer is read-only");
        }
        return zzfd.zzee() ? new zze(byteBuffer) : new zzd(byteBuffer);
    }

    public static int zzb(double d2) {
        return 8;
    }

    public static int zzb(float f2) {
        return 4;
    }

    public static int zzb(int i2, double d2) {
        return zzr(i2) + 8;
    }

    public static int zzb(int i2, float f2) {
        return zzr(i2) + 4;
    }

    public static int zzb(int i2, zzcv zzcvVar) {
        return zza(3, zzcvVar) + zzh(2, i2) + (zzr(1) << 1);
    }

    public static int zzb(int i2, zzdo zzdoVar, zzef zzefVar) {
        return zzb(zzdoVar, zzefVar) + zzr(i2);
    }

    public static int zzb(int i2, String str) {
        return zzh(str) + zzr(i2);
    }

    public static int zzb(zzbb zzbbVar) {
        int size = zzbbVar.size();
        return zzt(size) + size;
    }

    public static int zzb(zzdo zzdoVar, zzef zzefVar) {
        zzas zzasVar = (zzas) zzdoVar;
        int iZzs = zzasVar.zzs();
        if (iZzs == -1) {
            iZzs = zzefVar.zzm(zzasVar);
            zzasVar.zzf(iZzs);
        }
        return zzt(iZzs) + iZzs;
    }

    public static int zzb(boolean z2) {
        return 1;
    }

    public static int zzc(int i2, zzbb zzbbVar) {
        int iZzr = zzr(i2);
        int size = zzbbVar.size();
        return zzt(size) + size + iZzr;
    }

    public static int zzc(int i2, zzdo zzdoVar) {
        return zzc(zzdoVar) + zzr(i2);
    }

    @Deprecated
    public static int zzc(int i2, zzdo zzdoVar, zzef zzefVar) {
        int iZzr = zzr(i2) << 1;
        zzas zzasVar = (zzas) zzdoVar;
        int iZzs = zzasVar.zzs();
        if (iZzs == -1) {
            iZzs = zzefVar.zzm(zzasVar);
            zzasVar.zzf(iZzs);
        }
        return iZzr + iZzs;
    }

    public static int zzc(int i2, boolean z2) {
        return zzr(i2) + 1;
    }

    public static int zzc(zzdo zzdoVar) {
        int iZzas = zzdoVar.zzas();
        return zzt(iZzas) + iZzas;
    }

    public static zzbn zzc(byte[] bArr) {
        return new zza(bArr, 0, bArr.length);
    }

    public static int zzd(int i2, long j2) {
        return zzf(j2) + zzr(i2);
    }

    public static int zzd(int i2, zzbb zzbbVar) {
        return zzc(3, zzbbVar) + zzh(2, i2) + (zzr(1) << 1);
    }

    public static int zzd(int i2, zzdo zzdoVar) {
        return zzc(3, zzdoVar) + zzh(2, i2) + (zzr(1) << 1);
    }

    @Deprecated
    public static int zzd(zzdo zzdoVar) {
        return zzdoVar.zzas();
    }

    public static int zzd(byte[] bArr) {
        int length = bArr.length;
        return zzt(length) + length;
    }

    public static int zze(int i2, long j2) {
        return zzf(j2) + zzr(i2);
    }

    public static int zze(long j2) {
        return zzf(j2);
    }

    public static int zzf(int i2, long j2) {
        return zzf(zzj(j2)) + zzr(i2);
    }

    public static int zzf(long j2) {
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

    public static int zzg(int i2, int i3) {
        return zzs(i3) + zzr(i2);
    }

    public static int zzg(int i2, long j2) {
        return zzr(i2) + 8;
    }

    public static int zzg(long j2) {
        return zzf(zzj(j2));
    }

    public static int zzh(int i2, int i3) {
        return zzt(i3) + zzr(i2);
    }

    public static int zzh(int i2, long j2) {
        return zzr(i2) + 8;
    }

    public static int zzh(long j2) {
        return 8;
    }

    public static int zzh(String str) {
        int length;
        try {
            length = zzff.zza(str);
        } catch (zzfi unused) {
            length = str.getBytes(zzci.UTF_8).length;
        }
        return zzt(length) + length;
    }

    public static int zzi(int i2, int i3) {
        return zzt(zzy(i3)) + zzr(i2);
    }

    public static int zzi(long j2) {
        return 8;
    }

    public static int zzj(int i2, int i3) {
        return zzr(i2) + 4;
    }

    private static long zzj(long j2) {
        return (j2 >> 63) ^ (j2 << 1);
    }

    public static int zzk(int i2, int i3) {
        return zzr(i2) + 4;
    }

    public static int zzl(int i2, int i3) {
        return zzs(i3) + zzr(i2);
    }

    public static int zzr(int i2) {
        return zzt(i2 << 3);
    }

    public static int zzs(int i2) {
        if (i2 >= 0) {
            return zzt(i2);
        }
        return 10;
    }

    public static int zzt(int i2) {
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

    public static int zzu(int i2) {
        return zzt(zzy(i2));
    }

    public static int zzv(int i2) {
        return 4;
    }

    public static int zzw(int i2) {
        return 4;
    }

    public static int zzx(int i2) {
        return zzs(i2);
    }

    private static int zzy(int i2) {
        return (i2 >> 31) ^ (i2 << 1);
    }

    @Deprecated
    public static int zzz(int i2) {
        return zzt(i2);
    }

    public abstract void zza(byte b2) throws IOException;

    public abstract void zza(int i2, long j2) throws IOException;

    public abstract void zza(int i2, zzbb zzbbVar) throws IOException;

    public abstract void zza(int i2, zzdo zzdoVar, zzef zzefVar) throws IOException;

    public abstract void zza(int i2, String str) throws IOException;

    public abstract void zza(zzbb zzbbVar) throws IOException;

    public final void zza(String str, zzfi zzfiVar) throws IOException {
        logger.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) zzfiVar);
        byte[] bytes = str.getBytes(zzci.UTF_8);
        try {
            zzo(bytes.length);
            zza(0, bytes.length, bytes);
        } catch (zzc e2) {
            throw e2;
        } catch (IndexOutOfBoundsException e3) {
            throw new zzc(e3);
        }
    }

    public abstract int zzag();

    public abstract void zzb(int i2, int i3) throws IOException;

    public final void zzb(int i2, long j2) throws IOException {
        zza(i2, zzj(j2));
    }

    public abstract void zzb(int i2, zzbb zzbbVar) throws IOException;

    public abstract void zzb(int i2, zzdo zzdoVar) throws IOException;

    public abstract void zzb(int i2, boolean z2) throws IOException;

    public abstract void zzb(long j2) throws IOException;

    public abstract void zzb(zzdo zzdoVar) throws IOException;

    public abstract void zzc(int i2, int i3) throws IOException;

    public abstract void zzc(int i2, long j2) throws IOException;

    public final void zzc(long j2) throws IOException {
        zzb(zzj(j2));
    }

    public abstract void zzd(int i2, int i3) throws IOException;

    public abstract void zzd(int i2, byte[] bArr) throws IOException;

    public abstract void zzd(long j2) throws IOException;

    public final void zze(int i2, int i3) throws IOException {
        zzd(i2, zzy(i3));
    }

    public abstract void zzf(int i2, int i3) throws IOException;

    public abstract void zzg(String str) throws IOException;

    public abstract void zzn(int i2) throws IOException;

    public abstract void zzo(int i2) throws IOException;

    public final void zzp(int i2) throws IOException {
        zzo(zzy(i2));
    }

    public abstract void zzq(int i2) throws IOException;
}
