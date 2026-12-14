package com.google.common.io;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.common.base.Ascii;
import com.google.common.base.Preconditions;
import com.google.common.base.Splitter;
import com.google.common.collect.AbstractIterator;
import com.google.common.collect.ImmutableList;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.UncheckedIOException;
import java.util.Iterator;

/* JADX INFO: loaded from: classes12.dex */
public abstract class CharSource {

    public static class CharSequenceCharSource extends CharSource {
        private static final Splitter LINE_SPLITTER = Splitter.onPattern("\r\n|\n|\r");
        public final CharSequence seq;

        /* JADX INFO: renamed from: com.google.common.io.CharSource$CharSequenceCharSource$1, reason: invalid class name */
        public final class AnonymousClass1 extends AbstractIterator<String> {
            public final Iterator<String> lines;

            public AnonymousClass1(CharSequenceCharSource charSequenceCharSource) {
                Splitter splitter = CharSequenceCharSource.LINE_SPLITTER;
                CharSequence charSequence = charSequenceCharSource.seq;
                splitter.getClass();
                Preconditions.checkNotNull(charSequence);
                this.lines = Splitter.access$000(splitter, charSequence);
            }

            @Override // com.google.common.collect.AbstractIterator
            public final String computeNext() {
                Iterator<String> it = this.lines;
                if (it.hasNext()) {
                    String next = it.next();
                    if (it.hasNext() || !next.isEmpty()) {
                        return next;
                    }
                }
                this.state = AbstractIterator.State.DONE;
                return null;
            }
        }

        public CharSequenceCharSource(CharSequence charSequence) {
            this.seq = (CharSequence) Preconditions.checkNotNull(charSequence);
        }

        @Override // com.google.common.io.CharSource
        public Reader openStream() {
            return new CharSequenceReader(this.seq);
        }

        @Override // com.google.common.io.CharSource
        public final String read() {
            return this.seq.toString();
        }

        @Override // com.google.common.io.CharSource
        public final String readFirstLine() {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this);
            if (anonymousClass1.hasNext()) {
                return anonymousClass1.next();
            }
            return null;
        }

        @Override // com.google.common.io.CharSource
        public final <T> T readLines(LineProcessor<T> lineProcessor) throws IOException {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this);
            while (anonymousClass1.hasNext()) {
                ((Files.AnonymousClass1) lineProcessor).result.add(anonymousClass1.next());
            }
            return (T) ((Files.AnonymousClass1) lineProcessor).result;
        }

        public String toString() {
            return "CharSource.wrap(" + Ascii.truncate(this.seq, 30, "...") + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    public static final class ConcatenatedCharSource extends CharSource {
        public final Iterable<? extends CharSource> sources;

        public ConcatenatedCharSource(Iterable<? extends CharSource> iterable) {
            this.sources = (Iterable) Preconditions.checkNotNull(iterable);
        }

        @Override // com.google.common.io.CharSource
        public final Reader openStream() throws IOException {
            return new MultiReader(this.sources.iterator());
        }

        public final String toString() {
            return "CharSource.concat(" + this.sources + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    public static final class EmptyCharSource extends StringCharSource {
        private static final EmptyCharSource INSTANCE = new EmptyCharSource();

        private EmptyCharSource() {
            super("");
        }

        @Override // com.google.common.io.CharSource.CharSequenceCharSource
        public final String toString() {
            return "CharSource.empty()";
        }
    }

    public static class StringCharSource extends CharSequenceCharSource {
        @Override // com.google.common.io.CharSource
        public final void copyTo(Appendable appendable) throws IOException {
            CharSequence charSequence = this.seq;
            appendable.append(charSequence);
            charSequence.length();
        }

        @Override // com.google.common.io.CharSource.CharSequenceCharSource, com.google.common.io.CharSource
        public final Reader openStream() {
            return new StringReader((String) this.seq);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void closeUnchecked(Closeable closeable) {
        try {
            closeable.close();
        } catch (IOException e2) {
            throw new UncheckedIOException(e2);
        }
    }

    public static CharSource concat(Iterable<? extends CharSource> iterable) {
        return new ConcatenatedCharSource(iterable);
    }

    public static CharSource concat(Iterator<? extends CharSource> it) {
        return concat(ImmutableList.copyOf(it));
    }

    public static CharSource concat(CharSource... charSourceArr) {
        return concat(ImmutableList.copyOf(charSourceArr));
    }

    public static CharSource empty() {
        return EmptyCharSource.INSTANCE;
    }

    public static CharSource wrap(CharSequence charSequence) {
        return charSequence instanceof String ? new StringCharSource((String) charSequence) : new CharSequenceCharSource(charSequence);
    }

    public void copyTo(Appendable appendable) throws IOException {
        Preconditions.checkNotNull(appendable);
        Closer closerCreate = Closer.create();
        try {
            Reader readerOpenStream = openStream();
            closerCreate.register(readerOpenStream);
            CharStreams.copy(readerOpenStream, appendable);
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

    public abstract Reader openStream() throws IOException;

    public String read() throws Throwable {
        Closer closerCreate = Closer.create();
        try {
            Reader readerOpenStream = openStream();
            closerCreate.register(readerOpenStream);
            String string = CharStreams.toString(readerOpenStream);
            closerCreate.close();
            return string;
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

    public String readFirstLine() throws Throwable {
        Closer closerCreate = Closer.create();
        try {
            Reader readerOpenStream = openStream();
            BufferedReader bufferedReader = readerOpenStream instanceof BufferedReader ? (BufferedReader) readerOpenStream : new BufferedReader(readerOpenStream);
            closerCreate.register(bufferedReader);
            String line = bufferedReader.readLine();
            closerCreate.close();
            return line;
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

    public <T> T readLines(LineProcessor<T> lineProcessor) throws Throwable {
        Preconditions.checkNotNull(lineProcessor);
        Closer closerCreate = Closer.create();
        try {
            Reader readerOpenStream = openStream();
            closerCreate.register(readerOpenStream);
            T t2 = (T) CharStreams.readLines(readerOpenStream, lineProcessor);
            closerCreate.close();
            return t2;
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
}
