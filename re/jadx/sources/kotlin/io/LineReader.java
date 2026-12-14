package kotlin.io;

import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CoderResult;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Console.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u0019\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001b\u001a\u00060\u0019j\u0002`\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lkotlin/io/LineReader;", "", "<init>", "()V", "", "BUFFER_SIZE", "I", "Ljava/nio/charset/CharsetDecoder;", "decoder", "Ljava/nio/charset/CharsetDecoder;", "", "directEOL", "Z", "", "bytes", "[B", "", "chars", "[C", "Ljava/nio/ByteBuffer;", "byteBuf", "Ljava/nio/ByteBuffer;", "Ljava/nio/CharBuffer;", "charBuf", "Ljava/nio/CharBuffer;", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "sb", "Ljava/lang/StringBuilder;", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LineReader {
    private static final int BUFFER_SIZE = 32;
    public static final LineReader INSTANCE = new LineReader();
    private static final ByteBuffer byteBuf;
    private static final byte[] bytes;
    private static final CharBuffer charBuf;
    private static final char[] chars;
    private static CharsetDecoder decoder;
    private static boolean directEOL;
    private static final StringBuilder sb;

    static {
        byte[] bArr = new byte[32];
        bytes = bArr;
        char[] cArr = new char[32];
        chars = cArr;
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        Intrinsics.checkNotNullExpressionValue(byteBufferWrap, "wrap(...)");
        byteBuf = byteBufferWrap;
        CharBuffer charBufferWrap = CharBuffer.wrap(cArr);
        Intrinsics.checkNotNullExpressionValue(charBufferWrap, "wrap(...)");
        charBuf = charBufferWrap;
        sb = new StringBuilder();
    }

    private LineReader() {
    }

    public static int decode(boolean z2) throws CharacterCodingException {
        while (true) {
            CharsetDecoder charsetDecoder = decoder;
            CharsetDecoder charsetDecoder2 = null;
            if (charsetDecoder == null) {
                Intrinsics.throwUninitializedPropertyAccessException("decoder");
                charsetDecoder = null;
            }
            ByteBuffer byteBuffer = byteBuf;
            CharBuffer charBuffer = charBuf;
            CoderResult coderResultDecode = charsetDecoder.decode(byteBuffer, charBuffer, z2);
            Intrinsics.checkNotNullExpressionValue(coderResultDecode, "decode(...)");
            if (coderResultDecode.isError()) {
                CharsetDecoder charsetDecoder3 = decoder;
                if (charsetDecoder3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("decoder");
                } else {
                    charsetDecoder2 = charsetDecoder3;
                }
                charsetDecoder2.reset();
                byteBuffer.position(0);
                sb.setLength(0);
                coderResultDecode.throwException();
            }
            int iPosition = charBuffer.position();
            if (!coderResultDecode.isOverflow()) {
                return iPosition;
            }
            StringBuilder sb2 = sb;
            char[] cArr = chars;
            int i2 = iPosition - 1;
            sb2.append(cArr, 0, i2);
            charBuffer.position(0);
            charBuffer.limit(32);
            charBuffer.put(cArr[i2]);
        }
    }

    public static void updateCharset(Charset charset) {
        CharsetDecoder charsetDecoderNewDecoder = charset.newDecoder();
        Intrinsics.checkNotNullExpressionValue(charsetDecoderNewDecoder, "newDecoder(...)");
        decoder = charsetDecoderNewDecoder;
        ByteBuffer byteBuffer = byteBuf;
        byteBuffer.clear();
        CharBuffer charBuffer = charBuf;
        charBuffer.clear();
        byteBuffer.put((byte) 10);
        byteBuffer.flip();
        CharsetDecoder charsetDecoder = decoder;
        CharsetDecoder charsetDecoder2 = null;
        if (charsetDecoder == null) {
            Intrinsics.throwUninitializedPropertyAccessException("decoder");
            charsetDecoder = null;
        }
        charsetDecoder.decode(byteBuffer, charBuffer, false);
        directEOL = charBuffer.position() == 1 && charBuffer.get(0) == '\n';
        CharsetDecoder charsetDecoder3 = decoder;
        if (charsetDecoder3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("decoder");
        } else {
            charsetDecoder2 = charsetDecoder3;
        }
        charsetDecoder2.reset();
        byteBuffer.position(0);
        sb.setLength(0);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00a3  */
    public final synchronized String readLine(InputStream inputStream, Charset charset) {
        int iDecode;
        try {
            Intrinsics.checkNotNullParameter(inputStream, "inputStream");
            Intrinsics.checkNotNullParameter(charset, "charset");
            CharsetDecoder charsetDecoder = decoder;
            if (charsetDecoder == null || !Intrinsics.areEqual(charsetDecoder.charset(), charset)) {
                updateCharset(charset);
            }
            int i2 = 0;
            int iDecode2 = 0;
            while (true) {
                int i3 = inputStream.read();
                if (i3 == -1) {
                    CharsetDecoder charsetDecoder2 = null;
                    if (sb.length() != 0 || i2 != 0 || iDecode2 != 0) {
                        ByteBuffer byteBuffer = byteBuf;
                        byteBuffer.limit(i2);
                        charBuf.position(iDecode2);
                        iDecode = decode(true);
                        CharsetDecoder charsetDecoder3 = decoder;
                        if (charsetDecoder3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("decoder");
                        } else {
                            charsetDecoder2 = charsetDecoder3;
                        }
                        charsetDecoder2.reset();
                        byteBuffer.position(0);
                        break;
                    }
                    return null;
                }
                int i4 = i2 + 1;
                bytes[i2] = (byte) i3;
                if (i3 == 10 || i4 == 32 || !directEOL) {
                    ByteBuffer byteBuffer2 = byteBuf;
                    byteBuffer2.limit(i4);
                    charBuf.position(iDecode2);
                    iDecode2 = decode(false);
                    if (iDecode2 > 0 && chars[iDecode2 - 1] == '\n') {
                        byteBuffer2.position(0);
                        iDecode = iDecode2;
                        break;
                    }
                    byteBuffer2.compact();
                    int iPosition = byteBuffer2.position();
                    byteBuffer2.position(0);
                    i2 = iPosition;
                } else {
                    i2 = i4;
                }
            }
            if (iDecode > 0) {
                char[] cArr = chars;
                if (cArr[iDecode - 1] == '\n') {
                    int i5 = iDecode - 1;
                    if (i5 > 0) {
                        iDecode -= 2;
                        if (cArr[iDecode] != '\r') {
                            iDecode = i5;
                        }
                    } else {
                        iDecode = i5;
                    }
                }
            }
            StringBuilder sb2 = sb;
            if (sb2.length() == 0) {
                return new String(chars, 0, iDecode);
            }
            sb2.append(chars, 0, iDecode);
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            if (sb2.length() > 32) {
                sb2.setLength(32);
                sb2.trimToSize();
            }
            sb2.setLength(0);
            return string;
        } catch (Throwable th) {
            throw th;
        }
    }
}
