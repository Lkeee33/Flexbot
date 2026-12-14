package com.amazon.vce.lib.algorithm;

import com.amazon.vce.lib.exceptions.ProcessingFailureException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.List;

/* JADX INFO: loaded from: classes18.dex */
public interface HasherAndMatcher {
    String getHashedVerificationCode(String str, List<String> list) throws ProcessingFailureException, NoSuchAlgorithmException, InvalidKeyException, IllegalArgumentException;

    boolean matchHashedVerificationCode(String str, String str2, List<String> list) throws ProcessingFailureException, NoSuchAlgorithmException, InvalidKeyException, IllegalArgumentException;
}
