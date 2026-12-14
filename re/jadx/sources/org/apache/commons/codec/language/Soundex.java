package org.apache.commons.codec.language;

import androidx.compose.foundation.MarqueeAnimationMode$$ExternalSyntheticOutline0;
import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.StringEncoder;

/* JADX INFO: loaded from: classes20.dex */
public class Soundex implements StringEncoder {
    private int maxLength;
    private final char[] soundexMapping;
    public static final String US_ENGLISH_MAPPING_STRING = "01230120022455012623010202";
    private static final char[] US_ENGLISH_MAPPING = US_ENGLISH_MAPPING_STRING.toCharArray();
    public static final Soundex US_ENGLISH = new Soundex();

    public Soundex() {
        this.maxLength = 4;
        this.soundexMapping = US_ENGLISH_MAPPING;
    }

    public Soundex(String str) {
        this.maxLength = 4;
        this.soundexMapping = str.toCharArray();
    }

    public Soundex(char[] cArr) {
        this.maxLength = 4;
        char[] cArr2 = new char[cArr.length];
        this.soundexMapping = cArr2;
        System.arraycopy(cArr, 0, cArr2, 0, cArr.length);
    }

    private char getMappingCode(String str, int i2) {
        char cCharAt;
        char map = map(str.charAt(i2));
        if (i2 > 1 && map != '0' && ('H' == (cCharAt = str.charAt(i2 - 1)) || 'W' == cCharAt)) {
            char cCharAt2 = str.charAt(i2 - 2);
            if (map(cCharAt2) == map || 'H' == cCharAt2 || 'W' == cCharAt2) {
                return (char) 0;
            }
        }
        return map;
    }

    private char[] getSoundexMapping() {
        return this.soundexMapping;
    }

    private char map(char c2) {
        int i2 = c2 - 'A';
        if (i2 < 0 || i2 >= getSoundexMapping().length) {
            throw new IllegalArgumentException(MarqueeAnimationMode$$ExternalSyntheticOutline0.m("The character is not mapped: ", c2));
        }
        return getSoundexMapping()[i2];
    }

    public int difference(String str, String str2) throws EncoderException {
        return SoundexUtils.difference(this, str, str2);
    }

    @Override // org.apache.commons.codec.Encoder
    public Object encode(Object obj) throws EncoderException {
        if (obj instanceof String) {
            return soundex((String) obj);
        }
        throw new EncoderException("Parameter supplied to Soundex encode is not of type java.lang.String");
    }

    @Override // org.apache.commons.codec.StringEncoder
    public String encode(String str) {
        return soundex(str);
    }

    public int getMaxLength() {
        return this.maxLength;
    }

    public void setMaxLength(int i2) {
        this.maxLength = i2;
    }

    public String soundex(String str) {
        if (str == null) {
            return null;
        }
        String strClean = SoundexUtils.clean(str);
        if (strClean.length() == 0) {
            return strClean;
        }
        int i2 = 1;
        char[] cArr = {'0', '0', '0', '0'};
        cArr[0] = strClean.charAt(0);
        char mappingCode = getMappingCode(strClean, 0);
        int i3 = 1;
        while (i2 < strClean.length() && i3 < 4) {
            int i4 = i2 + 1;
            char mappingCode2 = getMappingCode(strClean, i2);
            if (mappingCode2 != 0) {
                if (mappingCode2 != '0' && mappingCode2 != mappingCode) {
                    cArr[i3] = mappingCode2;
                    i3++;
                }
                mappingCode = mappingCode2;
            }
            i2 = i4;
        }
        return new String(cArr);
    }
}
