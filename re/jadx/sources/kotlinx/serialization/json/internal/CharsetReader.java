package kotlinx.serialization.json.internal;

import androidx.camera.camera2.internal.Camera2CapturePipeline$$ExternalSyntheticOutline0;
import androidx.compose.foundation.MarqueeAnimationMode$$ExternalSyntheticOutline0;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CoderResult;
import java.nio.charset.CodingErrorAction;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CharsetReader.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class CharsetReader {
    public final ByteBuffer byteBuffer;
    public final CharsetDecoder decoder;
    public boolean hasLeftoverPotentiallySurrogateChar;
    public final InputStream inputStream;
    public char leftoverChar;

    public CharsetReader(InputStream inputStream, Charset charset) {
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        Intrinsics.checkNotNullParameter(charset, "charset");
        this.inputStream = inputStream;
        CharsetDecoder charsetDecoderNewDecoder = charset.newDecoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
        CharsetDecoder charsetDecoderOnUnmappableCharacter = charsetDecoderNewDecoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction);
        Intrinsics.checkNotNullExpressionValue(charsetDecoderOnUnmappableCharacter, "onUnmappableCharacter(...)");
        this.decoder = charsetDecoderOnUnmappableCharacter;
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(ByteArrayPool8k.INSTANCE.take(8196));
        Intrinsics.checkNotNullExpressionValue(byteBufferWrap, "wrap(...)");
        this.byteBuffer = byteBufferWrap;
        byteBufferWrap.flip();
    }

    public final int read(char[] array, int i2, int i3) throws CharacterCodingException {
        int i4;
        CharsetDecoder charsetDecoder;
        char c2;
        Intrinsics.checkNotNullParameter(array, "array");
        if (i3 == 0) {
            return 0;
        }
        if (i2 < 0 || i2 >= array.length || i3 < 0 || i2 + i3 > array.length) {
            StringBuilder sbM = Camera2CapturePipeline$$ExternalSyntheticOutline0.m("Unexpected arguments: ", i2, ", ", i3, ", ");
            sbM.append(array.length);
            throw new IllegalArgumentException(sbM.toString().toString());
        }
        boolean z2 = true;
        if (this.hasLeftoverPotentiallySurrogateChar) {
            array[i2] = this.leftoverChar;
            i2++;
            i3--;
            this.hasLeftoverPotentiallySurrogateChar = false;
            if (i3 == 0) {
                return 1;
            }
            i4 = 1;
        } else {
            i4 = 0;
        }
        if (i3 == 1) {
            if (this.hasLeftoverPotentiallySurrogateChar) {
                this.hasLeftoverPotentiallySurrogateChar = false;
                c2 = this.leftoverChar;
            } else {
                char[] cArr = new char[2];
                int i5 = read(cArr, 0, 2);
                if (i5 == -1) {
                    c2 = 65535;
                } else if (i5 == 1) {
                    c2 = cArr[0];
                } else {
                    if (i5 != 2) {
                        throw new IllegalStateException(MarqueeAnimationMode$$ExternalSyntheticOutline0.m(i5, "Unreachable state: "));
                    }
                    this.leftoverChar = cArr[1];
                    this.hasLeftoverPotentiallySurrogateChar = true;
                    c2 = cArr[0];
                }
            }
            if (c2 != 65535) {
                array[i2] = c2;
                return i4 + 1;
            }
            if (i4 == 0) {
                return -1;
            }
            return i4;
        }
        CharBuffer charBufferWrap = CharBuffer.wrap(array, i2, i3);
        if (charBufferWrap.position() != 0) {
            charBufferWrap = charBufferWrap.slice();
        }
        CharBuffer charBuffer = charBufferWrap;
        boolean z3 = false;
        while (true) {
            charsetDecoder = this.decoder;
            ByteBuffer byteBuffer = this.byteBuffer;
            CoderResult coderResultDecode = charsetDecoder.decode(byteBuffer, charBuffer, z3);
            if (coderResultDecode.isUnderflow()) {
                if (z3 || !charBuffer.hasRemaining()) {
                    z2 = z3;
                    break;
                }
                byteBuffer.compact();
                try {
                    int iLimit = byteBuffer.limit();
                    int iPosition = byteBuffer.position();
                    int iRemaining = this.inputStream.read(byteBuffer.array(), byteBuffer.arrayOffset() + iPosition, iPosition <= iLimit ? iLimit - iPosition : 0);
                    if (iRemaining < 0) {
                        byteBuffer.flip();
                    } else {
                        Intrinsics.checkNotNull(byteBuffer, "null cannot be cast to non-null type java.nio.Buffer");
                        byteBuffer.position(iPosition + iRemaining);
                        byteBuffer.flip();
                        iRemaining = byteBuffer.remaining();
                    }
                    if (iRemaining < 0) {
                        if (charBuffer.position() == 0 && !byteBuffer.hasRemaining()) {
                            break;
                        }
                        charsetDecoder.reset();
                        z3 = true;
                    } else {
                        continue;
                    }
                } catch (Throwable th) {
                    byteBuffer.flip();
                    throw th;
                }
            } else {
                if (coderResultDecode.isOverflow()) {
                    charBuffer.position();
                    z2 = z3;
                    break;
                }
                coderResultDecode.throwException();
            }
        }
        if (z2) {
            charsetDecoder.reset();
        }
        return (charBuffer.position() != 0 ? charBuffer.position() : -1) + i4;
    }
}
