package com.google.common.io;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.common.base.Preconditions;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes12.dex */
public abstract class ByteSink {

    public final class AsCharSink extends CharSink {
        public final Charset charset;

        public AsCharSink(Charset charset) {
            this.charset = (Charset) Preconditions.checkNotNull(charset);
        }

        @Override // com.google.common.io.CharSink
        public final OutputStreamWriter openStream() throws IOException {
            return new OutputStreamWriter(ByteSink.this.openStream(), this.charset);
        }

        public final String toString() {
            return ByteSink.this.toString() + ".asCharSink(" + this.charset + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    public abstract FileOutputStream openStream() throws IOException;
}
