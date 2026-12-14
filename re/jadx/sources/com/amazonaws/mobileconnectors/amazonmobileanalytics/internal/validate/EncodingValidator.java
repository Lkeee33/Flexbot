package com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.validate;

import a.G$$ExternalSyntheticOutline0;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes18.dex */
@Deprecated
public class EncodingValidator {
    private final String encoding;

    public EncodingValidator(String str) {
        this.encoding = str;
    }

    public void validate() {
        try {
            "!\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~".getBytes(this.encoding);
        } catch (UnsupportedEncodingException e2) {
            throw new RuntimeException(G$$ExternalSyntheticOutline0.m(new StringBuilder(), this.encoding, " encoding is not supported"), e2);
        }
    }
}
