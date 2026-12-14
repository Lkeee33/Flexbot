package kotlin.io;

import java.io.InputStream;
import java.nio.charset.Charset;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Console.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class ConsoleKt {
    private static final void print(byte b2) {
        System.out.print(Byte.valueOf(b2));
    }

    private static final void print(char c2) {
        System.out.print(c2);
    }

    private static final void print(double d2) {
        System.out.print(d2);
    }

    private static final void print(float f2) {
        System.out.print(f2);
    }

    private static final void print(int i2) {
        System.out.print(i2);
    }

    private static final void print(long j2) {
        System.out.print(j2);
    }

    private static final void print(Object obj) {
        System.out.print(obj);
    }

    private static final void print(short s2) {
        System.out.print(Short.valueOf(s2));
    }

    private static final void print(boolean z2) {
        System.out.print(z2);
    }

    private static final void print(char[] message) {
        Intrinsics.checkNotNullParameter(message, "message");
        System.out.print(message);
    }

    private static final void println() {
        System.out.println();
    }

    private static final void println(byte b2) {
        System.out.println(Byte.valueOf(b2));
    }

    private static final void println(char c2) {
        System.out.println(c2);
    }

    private static final void println(double d2) {
        System.out.println(d2);
    }

    private static final void println(float f2) {
        System.out.println(f2);
    }

    private static final void println(int i2) {
        System.out.println(i2);
    }

    private static final void println(long j2) {
        System.out.println(j2);
    }

    private static final void println(Object obj) {
        System.out.println(obj);
    }

    private static final void println(short s2) {
        System.out.println(Short.valueOf(s2));
    }

    private static final void println(boolean z2) {
        System.out.println(z2);
    }

    private static final void println(char[] message) {
        Intrinsics.checkNotNullParameter(message, "message");
        System.out.println(message);
    }

    public static final String readLine() {
        LineReader lineReader = LineReader.INSTANCE;
        InputStream in = System.in;
        Intrinsics.checkNotNullExpressionValue(in, "in");
        Charset charsetDefaultCharset = Charset.defaultCharset();
        Intrinsics.checkNotNullExpressionValue(charsetDefaultCharset, "defaultCharset(...)");
        return lineReader.readLine(in, charsetDefaultCharset);
    }

    public static final String readln() {
        String str = readlnOrNull();
        if (str != null) {
            return str;
        }
        throw new ReadAfterEOFException("EOF has already been reached");
    }

    public static final String readlnOrNull() {
        return readLine();
    }
}
