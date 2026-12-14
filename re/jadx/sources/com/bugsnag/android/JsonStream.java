package com.bugsnag.android;

import androidx.compose.material3.DatePickerDefaults$$ExternalSyntheticOutline0;
import com.amplifyframework.core.model.ModelIdentifier;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.Flushable;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Writer;
import kotlin.jvm.JvmStatic;
import org.apache.commons.math3.geometry.VectorFormat;
import org.locationtech.jts.io.OrdinateFormat;

/* JADX INFO: compiled from: JsonStream.kt */
/* JADX INFO: loaded from: classes27.dex */
public final class JsonStream implements Closeable, Flushable {
    public static final Companion Companion;
    private static final String[] HTML_SAFE_REPLACEMENT_CHARS;
    private static final String[] REPLACEMENT_CHARS = new String[128];
    public String deferredName;
    public final ObjectJsonStreamer objectJsonStreamer;
    public final Writer out;
    public final String separator;
    public int[] stack;
    public int stackSize;

    /* JADX INFO: compiled from: JsonStream.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\t\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R(\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u0012\u0004\b\n\u0010\u0003\u001a\u0004\b\b\u0010\tR(\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u000b\u0010\u0007\u0012\u0004\b\r\u0010\u0003\u001a\u0004\b\f\u0010\t¨\u0006\u000e"}, d2 = {"Lcom/bugsnag/android/JsonStream$Companion;", "", "<init>", "()V", "", "", "REPLACEMENT_CHARS", "[Ljava/lang/String;", "getREPLACEMENT_CHARS$bugsnag_android_core_release", "()[Ljava/lang/String;", "getREPLACEMENT_CHARS$bugsnag_android_core_release$annotations", "HTML_SAFE_REPLACEMENT_CHARS", "getHTML_SAFE_REPLACEMENT_CHARS$bugsnag_android_core_release", "getHTML_SAFE_REPLACEMENT_CHARS$bugsnag_android_core_release$annotations", "bugsnag-android-core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        @JvmStatic
        public static /* synthetic */ void getHTML_SAFE_REPLACEMENT_CHARS$bugsnag_android_core_release$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getREPLACEMENT_CHARS$bugsnag_android_core_release$annotations() {
        }
    }

    /* JADX INFO: compiled from: JsonStream.kt */
    public interface Streamable {
        void toStream(JsonStream jsonStream) throws IOException;
    }

    static {
        int i2 = 0;
        Companion = new Companion(i2);
        while (i2 < 32) {
            REPLACEMENT_CHARS[i2] = DatePickerDefaults$$ExternalSyntheticOutline0.m("\\u%04x", "format(this, *args)", 1, new Object[]{Integer.valueOf(i2)});
            i2++;
        }
        String[] strArr = REPLACEMENT_CHARS;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        HTML_SAFE_REPLACEMENT_CHARS = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public JsonStream(Writer writer) {
        this(writer, new ObjectJsonStreamer());
    }

    public JsonStream(Writer writer, ObjectJsonStreamer objectJsonStreamer) {
        this.out = writer;
        this.objectJsonStreamer = objectJsonStreamer;
        this.stack = new int[32];
        push(6);
        this.separator = ":";
    }

    public static final String[] getHTML_SAFE_REPLACEMENT_CHARS$bugsnag_android_core_release() {
        Companion.getClass();
        return HTML_SAFE_REPLACEMENT_CHARS;
    }

    public static final String[] getREPLACEMENT_CHARS$bugsnag_android_core_release() {
        Companion.getClass();
        return REPLACEMENT_CHARS;
    }

    public final void beforeValue() throws IOException {
        int iPeek = peek();
        if (iPeek == 1) {
            this.stack[this.stackSize - 1] = 2;
            return;
        }
        Writer writer = this.out;
        if (iPeek == 2) {
            writer.write(44);
            return;
        }
        if (iPeek == 4) {
            writer.write(this.separator);
            this.stack[this.stackSize - 1] = 5;
        } else if (iPeek == 6) {
            this.stack[this.stackSize - 1] = 7;
        } else {
            if (iPeek != 7) {
                throw new IllegalStateException("Nesting problem.");
            }
            throw new IllegalStateException("JSON must have only one top-level value.");
        }
    }

    public final void beginArray() throws IOException {
        writeDeferredName();
        beforeValue();
        push(1);
        this.out.write("[");
    }

    public final void beginObject() throws IOException {
        writeDeferredName();
        beforeValue();
        push(3);
        this.out.write(VectorFormat.DEFAULT_PREFIX);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.out.close();
        int i2 = this.stackSize;
        if (i2 > 1 || (i2 == 1 && this.stack[i2 - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.stackSize = 0;
    }

    public final void close(int i2, int i3, String str) throws IOException {
        int iPeek = peek();
        if (iPeek != i3 && iPeek != i2) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.deferredName == null) {
            this.stackSize--;
            this.out.write(str);
        } else {
            throw new IllegalStateException(("Dangling name: " + this.deferredName).toString());
        }
    }

    public final void endArray() throws IOException {
        close(1, 2, "]");
    }

    public final void endObject() throws IOException {
        close(3, 5, VectorFormat.DEFAULT_SUFFIX);
    }

    @Override // java.io.Flushable
    public final void flush() throws IOException {
        if (this.stackSize == 0) {
            throw new IllegalStateException("JsonStream is closed.");
        }
        this.out.flush();
    }

    public final void name(String str) throws IOException {
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        if (this.deferredName != null) {
            throw new IllegalStateException("Check failed.");
        }
        if (this.stackSize == 0) {
            throw new IllegalStateException("JsonStream is closed.");
        }
        this.deferredName = str;
    }

    public final void nullValue() throws IOException {
        if (this.deferredName != null) {
            this.deferredName = null;
        } else {
            beforeValue();
            this.out.write("null");
        }
    }

    public final int peek() {
        int i2 = this.stackSize;
        if (i2 != 0) {
            return this.stack[i2 - 1];
        }
        throw new IllegalStateException("JsonStream is closed.");
    }

    public final void push(int i2) {
        int i3 = this.stackSize;
        int[] iArr = this.stack;
        if (i3 == iArr.length) {
            int[] iArr2 = new int[i3 * 2];
            System.arraycopy(iArr, 0, iArr2, 0, i3);
            this.stack = iArr2;
        }
        int[] iArr3 = this.stack;
        int i4 = this.stackSize;
        this.stackSize = i4 + 1;
        iArr3[i4] = i2;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002d  */
    public final void string(String str) throws IOException {
        String str2;
        String[] strArr = REPLACEMENT_CHARS;
        Writer writer = this.out;
        writer.write(ModelIdentifier.Helper.PRIMARY_KEY_ENCAPSULATE_CHAR);
        int length = str.length();
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            char cCharAt = str.charAt(i3);
            if (cCharAt < 128) {
                str2 = strArr[cCharAt];
                if (str2 != null) {
                    if (i2 < i3) {
                        writer.write(str, i2, i3 - i2);
                    }
                    writer.write(str2);
                    i2 = i3 + 1;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i2 < i3) {
                    writer.write(str, i2, i3 - i2);
                }
                writer.write(str2);
                i2 = i3 + 1;
            }
        }
        if (i2 < length) {
            writer.write(str, i2, length - i2);
        }
        writer.write(ModelIdentifier.Helper.PRIMARY_KEY_ENCAPSULATE_CHAR);
    }

    public final void value(long j2) throws IOException {
        writeDeferredName();
        beforeValue();
        this.out.write(String.valueOf(j2));
    }

    public final void value(File file) throws Throwable {
        BufferedReader bufferedReader;
        Throwable th;
        if (file == null || file.length() <= 0) {
            return;
        }
        Writer writer = this.out;
        writer.flush();
        beforeValue();
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), "UTF-8"));
            try {
                IOUtils.copy(bufferedReader, writer);
                IOUtils.closeQuietly(bufferedReader);
                writer.flush();
            } catch (Throwable th2) {
                th = th2;
                IOUtils.closeQuietly(bufferedReader);
                throw th;
            }
        } catch (Throwable th3) {
            bufferedReader = null;
            th = th3;
        }
    }

    public final void value(Boolean bool) throws IOException {
        if (bool == null) {
            nullValue();
            return;
        }
        writeDeferredName();
        beforeValue();
        this.out.write(bool.booleanValue() ? "true" : "false");
    }

    public final void value(Number number) throws IOException {
        if (number == null) {
            nullValue();
            return;
        }
        String string = number.toString();
        if (kotlin.jvm.internal.Intrinsics.areEqual(string, "-Infinity") || kotlin.jvm.internal.Intrinsics.areEqual(string, "Infinity") || kotlin.jvm.internal.Intrinsics.areEqual(string, OrdinateFormat.REP_NAN)) {
            this.deferredName = null;
            return;
        }
        writeDeferredName();
        beforeValue();
        this.out.write(string);
    }

    public final void value(Object obj) throws Throwable {
        if (obj instanceof File) {
            value((File) obj);
        } else {
            value(obj, false);
        }
    }

    public final void value(Object obj, boolean z2) throws IOException {
        if (obj instanceof Streamable) {
            ((Streamable) obj).toStream(this);
        } else {
            this.objectJsonStreamer.objectToStream(obj, this, z2);
        }
    }

    public final void value(String str) throws IOException {
        if (str == null) {
            nullValue();
            return;
        }
        writeDeferredName();
        beforeValue();
        string(str);
    }

    public final void value(boolean z2) throws IOException {
        writeDeferredName();
        beforeValue();
        this.out.write(z2 ? "true" : "false");
    }

    public final void writeDeferredName() throws IOException {
        if (this.deferredName != null) {
            int iPeek = peek();
            if (iPeek == 5) {
                this.out.write(44);
            } else if (iPeek != 3) {
                throw new IllegalStateException("Nesting problem.");
            }
            this.stack[this.stackSize - 1] = 4;
            String str = this.deferredName;
            kotlin.jvm.internal.Intrinsics.checkNotNull(str);
            string(str);
            this.deferredName = null;
        }
    }
}
