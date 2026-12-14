package com.amazon.vce.lib.algorithm.impl;

import com.amazon.vce.lib.algorithm.HasherAndMatcher;
import com.amazon.vce.lib.exceptions.ProcessingFailureException;
import com.google.common.base.Joiner;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: loaded from: classes18.dex */
public class HMACHasherAndMatcher implements HasherAndMatcher {
    private static final int CLEAR_SIGN_BIT_MASK = Integer.MAX_VALUE;
    private static final Joiner JOINER = Joiner.on("");
    private static final String KEY_ALGO = "RAW";
    private static final String MAC_ALGO = "HmacSHA512";
    private static final int OFFSET_MASKING = 15;
    private static final int OUTPUT_LENGTH = 6;
    private static final String PAD_STRING = "0";

    private long calculatePowerOf10(int i2) {
        long j2 = 10;
        for (int i3 = 1; i3 < i2; i3++) {
            j2 *= 10;
        }
        return j2;
    }

    private String computeHashedVerificationCode(String str, List<String> list) throws ProcessingFailureException, NoSuchAlgorithmException, InvalidKeyException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.putLong(0, 1L);
        SecretKeySpec secretKeySpec = new SecretKeySpec(JOINER.join(list, str, new Object[0]).getBytes(StandardCharsets.US_ASCII), KEY_ALGO);
        Mac mac = Mac.getInstance(MAC_ALGO);
        mac.init(secretKeySpec);
        byte[] bArrDoFinal = mac.doFinal(byteBufferAllocate.array());
        int i2 = bArrDoFinal[bArrDoFinal.length - 1] & 15;
        for (int i3 = 0; i3 < 4; i3++) {
            byteBufferAllocate.put(i3, bArrDoFinal[i3 + i2]);
        }
        return StringUtils.rightPad(String.valueOf(((long) (byteBufferAllocate.getInt(0) & Integer.MAX_VALUE)) % calculatePowerOf10(6)), 6, "0");
    }

    @Override // com.amazon.vce.lib.algorithm.HasherAndMatcher
    public String getHashedVerificationCode(String str, List<String> list) throws ProcessingFailureException, NoSuchAlgorithmException, InvalidKeyException, IllegalArgumentException {
        return computeHashedVerificationCode(str, list);
    }

    @Override // com.amazon.vce.lib.algorithm.HasherAndMatcher
    public boolean matchHashedVerificationCode(String str, String str2, List<String> list) throws ProcessingFailureException, NoSuchAlgorithmException, InvalidKeyException, IllegalArgumentException {
        return StringUtils.equals(str2, computeHashedVerificationCode(str, list));
    }
}
