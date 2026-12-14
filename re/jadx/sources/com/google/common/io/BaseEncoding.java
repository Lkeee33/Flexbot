package com.google.common.io;

import a.F$$ExternalSyntheticOutline3;
import a.G$$ExternalSyntheticOutline0;
import androidx.compose.foundation.MarqueeAnimationMode$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.business.localrushretail.LocalRushRetailHelper;
import com.google.common.base.Ascii;
import com.google.common.base.Preconditions;
import com.google.common.math.IntMath;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes12.dex */
public abstract class BaseEncoding {
    private static final BaseEncoding BASE64 = new Base64Encoding("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
    private static final BaseEncoding BASE64_URL = new Base64Encoding("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");
    private static final BaseEncoding BASE32 = new StandardBaseEncoding("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
    private static final BaseEncoding BASE32_HEX = new StandardBaseEncoding("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
    private static final BaseEncoding BASE16 = new Base16Encoding(new Alphabet("base16()", "0123456789ABCDEF".toCharArray()));

    public static final class Alphabet {
        public final int bitsPerChar;
        public final int bytesPerChunk;
        public final char[] chars;
        public final int charsPerChunk;
        public final byte[] decodabet;
        public final boolean ignoreCase;
        public final int mask;
        public final String name;
        public final boolean[] validPadding;

        public Alphabet(String str, char[] cArr) {
            this(str, cArr, decodabetFor(cArr), false);
        }

        public Alphabet(String str, char[] cArr, byte[] bArr, boolean z2) {
            this.name = (String) Preconditions.checkNotNull(str);
            this.chars = (char[]) Preconditions.checkNotNull(cArr);
            try {
                int iLog2 = IntMath.log2(cArr.length, RoundingMode.UNNECESSARY);
                this.bitsPerChar = iLog2;
                int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(iLog2);
                int i2 = 1 << (3 - iNumberOfTrailingZeros);
                this.charsPerChunk = i2;
                this.bytesPerChunk = iLog2 >> iNumberOfTrailingZeros;
                this.mask = cArr.length - 1;
                this.decodabet = bArr;
                boolean[] zArr = new boolean[i2];
                for (int i3 = 0; i3 < this.bytesPerChunk; i3++) {
                    zArr[IntMath.divide(i3 * 8, this.bitsPerChar, RoundingMode.CEILING)] = true;
                }
                this.validPadding = zArr;
                this.ignoreCase = z2;
            } catch (ArithmeticException e2) {
                throw new IllegalArgumentException("Illegal alphabet length " + cArr.length, e2);
            }
        }

        private static byte[] decodabetFor(char[] cArr) {
            byte[] bArr = new byte[128];
            Arrays.fill(bArr, (byte) -1);
            for (int i2 = 0; i2 < cArr.length; i2++) {
                char c2 = cArr[i2];
                boolean z2 = true;
                Preconditions.checkArgument(c2 < 128, "Non-ASCII character: %s", c2);
                if (bArr[c2] != -1) {
                    z2 = false;
                }
                Preconditions.checkArgument(z2, "Duplicate character: %s", c2);
                bArr[c2] = (byte) i2;
            }
            return bArr;
        }

        public final int decode(char c2) throws DecodingException {
            if (c2 > 127) {
                throw new DecodingException(F$$ExternalSyntheticOutline3.m(c2, new StringBuilder("Unrecognized character: 0x")));
            }
            byte b2 = this.decodabet[c2];
            if (b2 != -1) {
                return b2;
            }
            if (c2 <= ' ' || c2 == 127) {
                throw new DecodingException(F$$ExternalSyntheticOutline3.m(c2, new StringBuilder("Unrecognized character: 0x")));
            }
            throw new DecodingException(MarqueeAnimationMode$$ExternalSyntheticOutline0.m("Unrecognized character: ", c2));
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Alphabet)) {
                return false;
            }
            Alphabet alphabet = (Alphabet) obj;
            return this.ignoreCase == alphabet.ignoreCase && Arrays.equals(this.chars, alphabet.chars);
        }

        public final int hashCode() {
            return Arrays.hashCode(this.chars) + (this.ignoreCase ? LocalRushRetailHelper.INTENT_BROADCAST_REQ_CODE : 1237);
        }

        public final Alphabet ignoreCase() {
            if (this.ignoreCase) {
                return this;
            }
            byte[] bArr = this.decodabet;
            byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
            int i2 = 65;
            while (true) {
                if (i2 > 90) {
                    return new Alphabet(G$$ExternalSyntheticOutline0.m(new StringBuilder(), this.name, ".ignoreCase()"), this.chars, bArrCopyOf, true);
                }
                int i3 = i2 | 32;
                byte b2 = bArr[i2];
                byte b3 = bArr[i3];
                if (b2 == -1) {
                    bArrCopyOf[i2] = b3;
                } else {
                    Preconditions.checkState(b3 == -1, "Can't ignoreCase() since '%s' and '%s' encode different values", (char) i2, (char) i3);
                    bArrCopyOf[i3] = b2;
                }
                i2++;
            }
        }

        public final String toString() {
            return this.name;
        }
    }

    public static final class Base16Encoding extends StandardBaseEncoding {
        public final char[] encoding;

        public Base16Encoding(Alphabet alphabet) {
            super(alphabet, (Character) null);
            this.encoding = new char[512];
            Preconditions.checkArgument(alphabet.chars.length == 16);
            for (int i2 = 0; i2 < 256; i2++) {
                char[] cArr = this.encoding;
                char[] cArr2 = alphabet.chars;
                cArr[i2] = cArr2[i2 >>> 4];
                cArr[i2 | 256] = cArr2[i2 & 15];
            }
        }

        @Override // com.google.common.io.BaseEncoding.StandardBaseEncoding, com.google.common.io.BaseEncoding
        public final int decodeTo(byte[] bArr, CharSequence charSequence) throws DecodingException {
            Preconditions.checkNotNull(bArr);
            if (charSequence.length() % 2 == 1) {
                throw new DecodingException("Invalid input length " + charSequence.length());
            }
            int i2 = 0;
            int i3 = 0;
            while (i2 < charSequence.length()) {
                char cCharAt = charSequence.charAt(i2);
                Alphabet alphabet = this.alphabet;
                bArr[i3] = (byte) ((alphabet.decode(cCharAt) << 4) | alphabet.decode(charSequence.charAt(i2 + 1)));
                i2 += 2;
                i3++;
            }
            return i3;
        }

        @Override // com.google.common.io.BaseEncoding.StandardBaseEncoding, com.google.common.io.BaseEncoding
        public final void encodeTo(StringBuilder sb, byte[] bArr, int i2, int i3) throws IOException {
            Preconditions.checkNotNull(sb);
            Preconditions.checkPositionIndexes(i2, i2 + i3, bArr.length);
            for (int i4 = 0; i4 < i3; i4++) {
                int i5 = bArr[i2 + i4] & 255;
                char[] cArr = this.encoding;
                sb.append(cArr[i5]);
                sb.append(cArr[i5 | 256]);
            }
        }

        @Override // com.google.common.io.BaseEncoding.StandardBaseEncoding
        public final BaseEncoding newInstance(Alphabet alphabet, Character ch) {
            return new Base16Encoding(alphabet);
        }
    }

    public static final class Base64Encoding extends StandardBaseEncoding {
        public Base64Encoding(Alphabet alphabet, Character ch) {
            super(alphabet, ch);
            Preconditions.checkArgument(alphabet.chars.length == 64);
        }

        public Base64Encoding(String str, String str2) {
            this(new Alphabet(str, str2.toCharArray()), (Character) '=');
        }

        @Override // com.google.common.io.BaseEncoding.StandardBaseEncoding, com.google.common.io.BaseEncoding
        public final int decodeTo(byte[] bArr, CharSequence charSequence) throws DecodingException {
            Preconditions.checkNotNull(bArr);
            CharSequence charSequenceTrimTrailingPadding = trimTrailingPadding(charSequence);
            int length = charSequenceTrimTrailingPadding.length();
            Alphabet alphabet = this.alphabet;
            if (!alphabet.validPadding[length % alphabet.charsPerChunk]) {
                throw new DecodingException("Invalid input length " + charSequenceTrimTrailingPadding.length());
            }
            int i2 = 0;
            int i3 = 0;
            while (i2 < charSequenceTrimTrailingPadding.length()) {
                int i4 = i2 + 2;
                int iDecode = (alphabet.decode(charSequenceTrimTrailingPadding.charAt(i2 + 1)) << 12) | (alphabet.decode(charSequenceTrimTrailingPadding.charAt(i2)) << 18);
                int i5 = i3 + 1;
                bArr[i3] = (byte) (iDecode >>> 16);
                if (i4 < charSequenceTrimTrailingPadding.length()) {
                    int i6 = i2 + 3;
                    int iDecode2 = iDecode | (alphabet.decode(charSequenceTrimTrailingPadding.charAt(i4)) << 6);
                    int i7 = i3 + 2;
                    bArr[i5] = (byte) ((iDecode2 >>> 8) & 255);
                    if (i6 < charSequenceTrimTrailingPadding.length()) {
                        i2 += 4;
                        i3 += 3;
                        bArr[i7] = (byte) ((iDecode2 | alphabet.decode(charSequenceTrimTrailingPadding.charAt(i6))) & 255);
                    } else {
                        i3 = i7;
                        i2 = i6;
                    }
                } else {
                    i3 = i5;
                    i2 = i4;
                }
            }
            return i3;
        }

        @Override // com.google.common.io.BaseEncoding.StandardBaseEncoding, com.google.common.io.BaseEncoding
        public final void encodeTo(StringBuilder sb, byte[] bArr, int i2, int i3) throws IOException {
            Preconditions.checkNotNull(sb);
            int i4 = i2 + i3;
            Preconditions.checkPositionIndexes(i2, i4, bArr.length);
            while (i3 >= 3) {
                int i5 = i2 + 2;
                int i6 = ((bArr[i2 + 1] & 255) << 8) | ((bArr[i2] & 255) << 16);
                i2 += 3;
                int i7 = i6 | (bArr[i5] & 255);
                Alphabet alphabet = this.alphabet;
                char[] cArr = alphabet.chars;
                char[] cArr2 = alphabet.chars;
                sb.append(cArr[i7 >>> 18]);
                sb.append(cArr2[(i7 >>> 12) & 63]);
                sb.append(cArr2[(i7 >>> 6) & 63]);
                sb.append(cArr2[i7 & 63]);
                i3 -= 3;
            }
            if (i2 < i4) {
                encodeChunkTo(sb, bArr, i2, i4 - i2);
            }
        }

        @Override // com.google.common.io.BaseEncoding.StandardBaseEncoding
        public final BaseEncoding newInstance(Alphabet alphabet, Character ch) {
            return new Base64Encoding(alphabet, ch);
        }
    }

    public static final class DecodingException extends IOException {
    }

    public static class StandardBaseEncoding extends BaseEncoding {
        public final Alphabet alphabet;
        public volatile BaseEncoding ignoreCase;
        public volatile BaseEncoding lowerCase;
        public final Character paddingChar;

        /* JADX WARN: Code duplicated, block: B:9:0x001d  */
        public StandardBaseEncoding(Alphabet alphabet, Character ch) {
            boolean z2;
            this.alphabet = (Alphabet) Preconditions.checkNotNull(alphabet);
            if (ch != null) {
                char cCharValue = ch.charValue();
                byte[] bArr = alphabet.decodabet;
                if (cCharValue >= bArr.length || bArr[cCharValue] == -1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } else {
                z2 = true;
            }
            Preconditions.checkArgument(z2, "Padding character %s was already in alphabet", ch);
            this.paddingChar = ch;
        }

        public StandardBaseEncoding(String str, String str2) {
            this(new Alphabet(str, str2.toCharArray()), (Character) '=');
        }

        @Override // com.google.common.io.BaseEncoding
        public int decodeTo(byte[] bArr, CharSequence charSequence) throws DecodingException {
            Preconditions.checkNotNull(bArr);
            CharSequence charSequenceTrimTrailingPadding = trimTrailingPadding(charSequence);
            int length = charSequenceTrimTrailingPadding.length();
            Alphabet alphabet = this.alphabet;
            boolean[] zArr = alphabet.validPadding;
            int i2 = alphabet.bitsPerChar;
            int i3 = alphabet.charsPerChunk;
            if (!zArr[length % i3]) {
                throw new DecodingException("Invalid input length " + charSequenceTrimTrailingPadding.length());
            }
            int i4 = 0;
            for (int i5 = 0; i5 < charSequenceTrimTrailingPadding.length(); i5 += i3) {
                long jDecode = 0;
                int i6 = 0;
                for (int i7 = 0; i7 < i3; i7++) {
                    jDecode <<= i2;
                    if (i5 + i7 < charSequenceTrimTrailingPadding.length()) {
                        jDecode |= (long) alphabet.decode(charSequenceTrimTrailingPadding.charAt(i6 + i5));
                        i6++;
                    }
                }
                int i8 = alphabet.bytesPerChunk;
                int i9 = (i8 * 8) - (i6 * i2);
                int i10 = (i8 - 1) * 8;
                while (i10 >= i9) {
                    bArr[i4] = (byte) ((jDecode >>> i10) & 255);
                    i10 -= 8;
                    i4++;
                }
            }
            return i4;
        }

        public final void encodeChunkTo(StringBuilder sb, byte[] bArr, int i2, int i3) throws IOException {
            Preconditions.checkNotNull(sb);
            Preconditions.checkPositionIndexes(i2, i2 + i3, bArr.length);
            Alphabet alphabet = this.alphabet;
            int i4 = alphabet.bytesPerChunk;
            int i5 = alphabet.bitsPerChar;
            int i6 = 0;
            Preconditions.checkArgument(i3 <= i4);
            long j2 = 0;
            for (int i7 = 0; i7 < i3; i7++) {
                j2 = (j2 | ((long) (bArr[i2 + i7] & 255))) << 8;
            }
            int i8 = ((i3 + 1) * 8) - i5;
            while (i6 < i3 * 8) {
                sb.append(alphabet.chars[((int) (j2 >>> (i8 - i6))) & alphabet.mask]);
                i6 += i5;
            }
            Character ch = this.paddingChar;
            if (ch != null) {
                while (i6 < alphabet.bytesPerChunk * 8) {
                    sb.append(ch.charValue());
                    i6 += i5;
                }
            }
        }

        @Override // com.google.common.io.BaseEncoding
        public void encodeTo(StringBuilder sb, byte[] bArr, int i2, int i3) throws IOException {
            Preconditions.checkNotNull(sb);
            Preconditions.checkPositionIndexes(i2, i2 + i3, bArr.length);
            int i4 = 0;
            while (i4 < i3) {
                Alphabet alphabet = this.alphabet;
                encodeChunkTo(sb, bArr, i2 + i4, Math.min(alphabet.bytesPerChunk, i3 - i4));
                i4 += alphabet.bytesPerChunk;
            }
        }

        public final boolean equals(Object obj) {
            if (obj instanceof StandardBaseEncoding) {
                StandardBaseEncoding standardBaseEncoding = (StandardBaseEncoding) obj;
                if (this.alphabet.equals(standardBaseEncoding.alphabet) && Objects.equals(this.paddingChar, standardBaseEncoding.paddingChar)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hashCode(this.paddingChar) ^ this.alphabet.hashCode();
        }

        @Override // com.google.common.io.BaseEncoding
        public final BaseEncoding ignoreCase() {
            BaseEncoding baseEncodingNewInstance = this.ignoreCase;
            if (baseEncodingNewInstance == null) {
                Alphabet alphabetIgnoreCase = this.alphabet.ignoreCase();
                baseEncodingNewInstance = alphabetIgnoreCase == this.alphabet ? this : newInstance(alphabetIgnoreCase, this.paddingChar);
                this.ignoreCase = baseEncodingNewInstance;
            }
            return baseEncodingNewInstance;
        }

        @Override // com.google.common.io.BaseEncoding
        public final BaseEncoding lowerCase() {
            boolean z2;
            BaseEncoding baseEncodingNewInstance = this.lowerCase;
            if (baseEncodingNewInstance == null) {
                Alphabet alphabetIgnoreCase = this.alphabet;
                char[] cArr = alphabetIgnoreCase.chars;
                for (char c2 : cArr) {
                    if (Ascii.isUpperCase(c2)) {
                        int length = cArr.length;
                        int i2 = 0;
                        while (true) {
                            if (i2 >= length) {
                                z2 = false;
                                break;
                            }
                            if (Ascii.isLowerCase(cArr[i2])) {
                                z2 = true;
                                break;
                            }
                            i2++;
                        }
                        Preconditions.checkState(!z2, "Cannot call lowerCase() on a mixed-case alphabet");
                        char[] cArr2 = new char[cArr.length];
                        for (int i3 = 0; i3 < cArr.length; i3++) {
                            cArr2[i3] = Ascii.toLowerCase(cArr[i3]);
                        }
                        Alphabet alphabet = new Alphabet(G$$ExternalSyntheticOutline0.m(new StringBuilder(), alphabetIgnoreCase.name, ".lowerCase()"), cArr2);
                        if (!alphabetIgnoreCase.ignoreCase) {
                            alphabetIgnoreCase = alphabet;
                            break;
                        }
                        alphabetIgnoreCase = alphabet.ignoreCase();
                        break;
                    }
                }
                baseEncodingNewInstance = alphabetIgnoreCase == this.alphabet ? this : newInstance(alphabetIgnoreCase, this.paddingChar);
                this.lowerCase = baseEncodingNewInstance;
            }
            return baseEncodingNewInstance;
        }

        @Override // com.google.common.io.BaseEncoding
        public final int maxDecodedSize(int i2) {
            return (int) (((((long) this.alphabet.bitsPerChar) * ((long) i2)) + 7) / 8);
        }

        @Override // com.google.common.io.BaseEncoding
        public final int maxEncodedSize(int i2) {
            Alphabet alphabet = this.alphabet;
            return IntMath.divide(i2, alphabet.bytesPerChunk, RoundingMode.CEILING) * alphabet.charsPerChunk;
        }

        public BaseEncoding newInstance(Alphabet alphabet, Character ch) {
            return new StandardBaseEncoding(alphabet, ch);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("BaseEncoding.");
            Alphabet alphabet = this.alphabet;
            sb.append(alphabet);
            if (8 % alphabet.bitsPerChar != 0) {
                Character ch = this.paddingChar;
                if (ch == null) {
                    sb.append(".omitPadding()");
                } else {
                    sb.append(".withPadChar('");
                    sb.append(ch);
                    sb.append("')");
                }
            }
            return sb.toString();
        }

        @Override // com.google.common.io.BaseEncoding
        public final CharSequence trimTrailingPadding(CharSequence charSequence) {
            Preconditions.checkNotNull(charSequence);
            Character ch = this.paddingChar;
            if (ch == null) {
                return charSequence;
            }
            char cCharValue = ch.charValue();
            int length = charSequence.length() - 1;
            while (length >= 0 && charSequence.charAt(length) == cCharValue) {
                length--;
            }
            return charSequence.subSequence(0, length + 1);
        }
    }

    public static BaseEncoding base16() {
        return BASE16;
    }

    public static BaseEncoding base32() {
        return BASE32;
    }

    public static BaseEncoding base32Hex() {
        return BASE32_HEX;
    }

    public static BaseEncoding base64() {
        return BASE64;
    }

    public static BaseEncoding base64Url() {
        return BASE64_URL;
    }

    private static byte[] extract(byte[] bArr, int i2) {
        if (i2 == bArr.length) {
            return bArr;
        }
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, 0, bArr2, 0, i2);
        return bArr2;
    }

    public static Reader ignoringReader(final Reader reader, final String str) {
        Preconditions.checkNotNull(reader);
        Preconditions.checkNotNull(str);
        return new Reader() { // from class: com.google.common.io.BaseEncoding.3
            @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
            public final void close() throws IOException {
                reader.close();
            }

            @Override // java.io.Reader
            public final int read() throws IOException {
                int i2;
                do {
                    i2 = reader.read();
                    if (i2 == -1) {
                        break;
                    }
                } while (str.indexOf((char) i2) >= 0);
                return i2;
            }

            @Override // java.io.Reader
            public final int read(char[] cArr, int i2, int i3) throws IOException {
                throw new UnsupportedOperationException();
            }
        };
    }

    public static Appendable separatingAppendable(Appendable appendable, String str, int i2) {
        Preconditions.checkNotNull(appendable);
        Preconditions.checkNotNull(str);
        Preconditions.checkArgument(i2 > 0);
        return new Appendable(appendable, str, i2) { // from class: com.google.common.io.BaseEncoding.4
            public int charsUntilSeparator;
            public final /* synthetic */ int val$afterEveryChars;
            public final /* synthetic */ Appendable val$delegate;
            public final /* synthetic */ String val$separator;

            {
                this.val$afterEveryChars = i2;
                this.charsUntilSeparator = i2;
            }

            @Override // java.lang.Appendable
            public final Appendable append(char c2) throws IOException {
                int i3 = this.charsUntilSeparator;
                Appendable appendable2 = this.val$delegate;
                if (i3 == 0) {
                    appendable2.append(this.val$separator);
                    this.charsUntilSeparator = this.val$afterEveryChars;
                }
                appendable2.append(c2);
                this.charsUntilSeparator--;
                return this;
            }

            @Override // java.lang.Appendable
            public final Appendable append(CharSequence charSequence) {
                throw new UnsupportedOperationException();
            }

            @Override // java.lang.Appendable
            public final Appendable append(CharSequence charSequence, int i3, int i4) {
                throw new UnsupportedOperationException();
            }
        };
    }

    public static Writer separatingWriter(final Writer writer, String str, int i2) {
        final Appendable appendableSeparatingAppendable = separatingAppendable(writer, str, i2);
        return new Writer() { // from class: com.google.common.io.BaseEncoding.5
            @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
            public final void close() throws IOException {
                writer.close();
            }

            @Override // java.io.Writer, java.io.Flushable
            public final void flush() throws IOException {
                writer.flush();
            }

            @Override // java.io.Writer
            public final void write(int i3) throws IOException {
                appendableSeparatingAppendable.append((char) i3);
            }

            @Override // java.io.Writer
            public final void write(char[] cArr, int i3, int i4) throws IOException {
                throw new UnsupportedOperationException();
            }
        };
    }

    public final byte[] decode(String str) {
        try {
            CharSequence charSequenceTrimTrailingPadding = trimTrailingPadding(str);
            byte[] bArr = new byte[maxDecodedSize(charSequenceTrimTrailingPadding.length())];
            return extract(bArr, decodeTo(bArr, charSequenceTrimTrailingPadding));
        } catch (DecodingException e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public abstract int decodeTo(byte[] bArr, CharSequence charSequence) throws DecodingException;

    public final String encode(int i2, int i3, byte[] bArr) {
        Preconditions.checkPositionIndexes(i2, i2 + i3, bArr.length);
        StringBuilder sb = new StringBuilder(maxEncodedSize(i3));
        try {
            encodeTo(sb, bArr, i2, i3);
            return sb.toString();
        } catch (IOException e2) {
            throw new AssertionError(e2);
        }
    }

    public abstract void encodeTo(StringBuilder sb, byte[] bArr, int i2, int i3) throws IOException;

    public abstract BaseEncoding ignoreCase();

    public abstract BaseEncoding lowerCase();

    public abstract int maxDecodedSize(int i2);

    public abstract int maxEncodedSize(int i2);

    public CharSequence trimTrailingPadding(CharSequence charSequence) {
        return (CharSequence) Preconditions.checkNotNull(charSequence);
    }
}
