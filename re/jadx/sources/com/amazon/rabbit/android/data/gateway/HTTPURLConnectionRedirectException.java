package com.amazon.rabbit.android.data.gateway;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class HTTPURLConnectionRedirectException extends HTTPURLConnectionManagerException {
    private static final String CHALLENGE_REQUIRED_EXCEPTION = "ChallengeRequiredException";
    private static final String ERROR_KEY = "x-amzn-ErrorType";

    public HTTPURLConnectionRedirectException(String str, int i2, HTTPHeaders hTTPHeaders, String str2) {
        super(str, i2, hTTPHeaders, str2);
    }

    public HTTPURLConnectionRedirectException(String str, int i2, String str2) {
        super(str, i2, str2);
    }

    public static boolean hasRedirectResponse(Map<String, List<String>> map) {
        if (!map.containsKey(ERROR_KEY)) {
            return false;
        }
        Iterator<String> it = map.get(ERROR_KEY).iterator();
        while (it.hasNext()) {
            if (it.next().contains(CHALLENGE_REQUIRED_EXCEPTION)) {
                return true;
            }
        }
        return false;
    }
}
