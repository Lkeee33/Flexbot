package com.amplifyframework.predictions.aws.models;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes18.dex */
public enum BinaryFeatureType {
    BEARD("Beard"),
    SUNGLASSES("Sunglasses"),
    SMILE("Smile"),
    EYE_GLASSES("EyeGlasses"),
    MUSTACHE("Mustache"),
    MOUTH_OPEN("MouthOpen"),
    EYES_OPEN("EyesOpen");

    private final String typeAlias;

    BinaryFeatureType(String str) {
        this.typeAlias = str;
    }

    @NonNull
    public String getAlias() {
        return this.typeAlias;
    }
}
