package com.google.common.io;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.common.base.Ascii;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.hash.Funnels;
import com.google.common.hash.HashCode;
import com.google.common.hash.HashFunction;
import com.google.common.hash.Hasher;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes12.dex */
public abstract class ByteSource {

    public class AsCharSource extends CharSource {
        public final Charset charset;

        public AsCharSource(Charset charset) {
            this.charset = (Charset) Preconditions.checkNotNull(charset);
        }

        @Override // com.google.common.io.CharSource
        public final Reader openStream() throws IOException {
            return new InputStreamReader(ByteSource.this.openStream(), this.charset);
        }

        @Override // com.google.common.io.CharSource
        public final String read() throws IOException {
            return new String(ByteSource.this.mo20656read(), this.charset);
        }

        public final String toString() {
            return ByteSource.this.toString() + ".asCharSource(" + this.charset + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    public static class ByteArrayByteSource extends ByteSource {
        public final byte[] bytes;
        public final int length;

        public ByteArrayByteSource(byte[] bArr) {
            int length = bArr.length;
            this.bytes = bArr;
            this.length = length;
        }

        @Override // com.google.common.io.ByteSource
        public final void copyTo(OutputStream outputStream) throws IOException {
            outputStream.write(this.bytes, 0, this.length);
        }

        @Override // com.google.common.io.ByteSource
        public final HashCode hash(HashFunction hashFunction) throws IOException {
            return hashFunction.hashBytes(this.length, this.bytes);
        }

        @Override // com.google.common.io.ByteSource
        public final InputStream openStream() {
            return new ByteArrayInputStream(this.bytes, 0, this.length);
        }

        @Override // com.google.common.io.ByteSource
        public final Object read() throws IOException {
            throw null;
        }

        @Override // com.google.common.io.ByteSource
        /* JADX INFO: renamed from: read */
        public byte[] mo20656read() {
            return Arrays.copyOfRange(this.bytes, 0, this.length);
        }

        @Override // com.google.common.io.ByteSource
        public final Optional<Long> sizeIfKnown() {
            return Optional.of(Long.valueOf(this.length));
        }

        public String toString() {
            return "ByteSource.wrap(" + Ascii.truncate(BaseEncoding.base16().encode(0, this.length, this.bytes), 30, "...") + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    public static final class ConcatenatedByteSource extends ByteSource {
        public final Iterable<? extends ByteSource> sources;

        public ConcatenatedByteSource(Iterable<? extends ByteSource> iterable) {
            this.sources = (Iterable) Preconditions.checkNotNull(iterable);
        }

        @Override // com.google.common.io.ByteSource
        public final InputStream openStream() throws IOException {
            Iterator<? extends ByteSource> it = this.sources.iterator();
            MultiInputStream multiInputStream = new MultiInputStream();
            multiInputStream.it = (Iterator) Preconditions.checkNotNull(it);
            multiInputStream.advance();
            return multiInputStream;
        }

        @Override // com.google.common.io.ByteSource
        public final Optional<Long> sizeIfKnown() {
            Iterable<? extends ByteSource> iterable = this.sources;
            if (!(iterable instanceof Collection)) {
                return Optional.absent();
            }
            Iterator<? extends ByteSource> it = iterable.iterator();
            long jLongValue = 0;
            while (it.hasNext()) {
                Optional<Long> optionalSizeIfKnown = it.next().sizeIfKnown();
                if (!optionalSizeIfKnown.isPresent()) {
                    return Optional.absent();
                }
                jLongValue += optionalSizeIfKnown.get().longValue();
                if (jLongValue < 0) {
                    return Optional.of(Long.MAX_VALUE);
                }
            }
            return Optional.of(Long.valueOf(jLongValue));
        }

        public final String toString() {
            return "ByteSource.concat(" + this.sources + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    public static final class EmptyByteSource extends ByteArrayByteSource {
        static final EmptyByteSource INSTANCE = new EmptyByteSource();

        public EmptyByteSource() {
            super(new byte[0]);
        }

        @Override // com.google.common.io.ByteSource
        public final CharSource asCharSource(Charset charset) {
            Preconditions.checkNotNull(charset);
            return CharSource.empty();
        }

        @Override // com.google.common.io.ByteSource.ByteArrayByteSource, com.google.common.io.ByteSource
        /* JADX INFO: renamed from: read */
        public final byte[] mo20656read() {
            return this.bytes;
        }

        @Override // com.google.common.io.ByteSource.ByteArrayByteSource
        public final String toString() {
            return "ByteSource.empty()";
        }
    }

    public static ByteSource concat(Iterable<? extends ByteSource> iterable) {
        return new ConcatenatedByteSource(iterable);
    }

    public static ByteSource concat(Iterator<? extends ByteSource> it) {
        return concat(ImmutableList.copyOf(it));
    }

    public static ByteSource concat(ByteSource... byteSourceArr) {
        return concat(ImmutableList.copyOf(byteSourceArr));
    }

    public static ByteSource empty() {
        return EmptyByteSource.INSTANCE;
    }

    public static ByteSource wrap(byte[] bArr) {
        return new ByteArrayByteSource(bArr);
    }

    public CharSource asCharSource(Charset charset) {
        return new AsCharSource(charset);
    }

    public void copyTo(OutputStream outputStream) throws IOException {
        Preconditions.checkNotNull(outputStream);
        Closer closerCreate = Closer.create();
        try {
            InputStream inputStreamOpenStream = openStream();
            closerCreate.register(inputStreamOpenStream);
            ByteStreams.copy(inputStreamOpenStream, outputStream);
            closerCreate.close();
        } catch (Throwable th) {
            try {
                closerCreate.rethrow(th);
                throw null;
            } catch (Throwable th2) {
                closerCreate.close();
                throw th2;
            }
        }
    }

    public HashCode hash(HashFunction hashFunction) throws IOException {
        Hasher hasherNewHasher = hashFunction.newHasher();
        copyTo(Funnels.asOutputStream(hasherNewHasher));
        return hasherNewHasher.hash();
    }

    public abstract InputStream openStream() throws IOException;

    public Object read() throws Throwable {
        Preconditions.checkNotNull(null);
        Closer closerCreate = Closer.create();
        try {
            InputStream inputStreamOpenStream = openStream();
            closerCreate.register(inputStreamOpenStream);
            Object bytes = ByteStreams.readBytes(inputStreamOpenStream, null);
            closerCreate.close();
            return bytes;
        } catch (Throwable th) {
            try {
                closerCreate.rethrow(th);
                throw null;
            } catch (Throwable th2) {
                closerCreate.close();
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: read, reason: collision with other method in class */
    public byte[] mo20656read() throws Throwable {
        Closer closerCreate = Closer.create();
        try {
            InputStream inputStreamOpenStream = openStream();
            closerCreate.register(inputStreamOpenStream);
            Optional<Long> optionalSizeIfKnown = sizeIfKnown();
            byte[] byteArray = optionalSizeIfKnown.isPresent() ? ByteStreams.toByteArray(inputStreamOpenStream, optionalSizeIfKnown.get().longValue()) : ByteStreams.toByteArray(inputStreamOpenStream);
            closerCreate.close();
            return byteArray;
        } catch (Throwable th) {
            try {
                closerCreate.rethrow(th);
                throw null;
            } catch (Throwable th2) {
                closerCreate.close();
                throw th2;
            }
        }
    }

    public Optional<Long> sizeIfKnown() {
        return Optional.absent();
    }
}
