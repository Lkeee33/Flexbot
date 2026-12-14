package com.amazonaws.services.iot.model;

import com.amazon.rabbit.android.reusablephotocomponent.capturephoto.takephoto.TakePhotoTaskHandlerContractKt;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes18.dex */
public enum CertificateMode {
    DEFAULT(TakePhotoTaskHandlerContractKt.DEFAULT),
    SNI_ONLY("SNI_ONLY");

    private static final Map<String, CertificateMode> enumMap;
    private String value;

    static {
        CertificateMode certificateMode = DEFAULT;
        CertificateMode certificateMode2 = SNI_ONLY;
        HashMap map = new HashMap();
        enumMap = map;
        map.put(TakePhotoTaskHandlerContractKt.DEFAULT, certificateMode);
        map.put("SNI_ONLY", certificateMode2);
    }

    CertificateMode(String str) {
        this.value = str;
    }

    public static CertificateMode fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        }
        Map<String, CertificateMode> map = enumMap;
        if (map.containsKey(str)) {
            return map.get(str);
        }
        throw new IllegalArgumentException(GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Cannot create enum from ", str, " value!"));
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }
}
