package com.amazonaws.services.cognitoidentityprovider.model;

import com.amazon.rabbit.android.communication.business.CommunicationMetricFailedReason;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes18.dex */
public enum ChallengeResponse {
    Success(CommunicationMetricFailedReason.SUCCESS),
    Failure("Failure");

    private static final Map<String, ChallengeResponse> enumMap;
    private String value;

    static {
        ChallengeResponse challengeResponse = Success;
        ChallengeResponse challengeResponse2 = Failure;
        HashMap map = new HashMap();
        enumMap = map;
        map.put(CommunicationMetricFailedReason.SUCCESS, challengeResponse);
        map.put("Failure", challengeResponse2);
    }

    ChallengeResponse(String str) {
        this.value = str;
    }

    public static ChallengeResponse fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        }
        Map<String, ChallengeResponse> map = enumMap;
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
