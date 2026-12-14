package com.amazon.rabbit.android.business.weblabs;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.amazon.rabbit.android.auth.MAPAuthenticator$3$$ExternalSyntheticOutline0;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.util.Locale;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes28.dex */
@Singleton
public class WeblabSessionManager {
    private static final String SESSION_ID_KEY = "sessionId";
    private static final String SHARED_PREF_FILE = "session_prefs";
    private final Context mContext;

    @Inject
    public WeblabSessionManager(Context context) {
        this.mContext = context;
    }

    private String createSessionIdFromInteger(BigInteger bigInteger) {
        StringBuilder sb = new StringBuilder(String.format(Locale.US, "%017d", bigInteger));
        int length = sb.length();
        if (length > 17) {
            sb.delete(0, length - 17);
        }
        sb.insert(3, '-');
        sb.insert(11, '-');
        return sb.toString();
    }

    private String getAnonymousSessionId() {
        SharedPreferences sharedPreferences = this.mContext.getSharedPreferences(SHARED_PREF_FILE, 0);
        String string = sharedPreferences.getString("sessionId", null);
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        UUID uuidRandomUUID = UUID.randomUUID();
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[16]);
        byteBufferWrap.putLong(uuidRandomUUID.getMostSignificantBits());
        byteBufferWrap.putLong(uuidRandomUUID.getLeastSignificantBits());
        String strCreateSessionIdFromInteger = createSessionIdFromInteger(new BigInteger(byteBufferWrap.array()));
        MAPAuthenticator$3$$ExternalSyntheticOutline0.m(sharedPreferences, "sessionId", strCreateSessionIdFromInteger);
        return strCreateSessionIdFromInteger;
    }

    public String getSessionId(String str) {
        if (str != null) {
            Matcher matcher = Pattern.compile("[A-Za-z0-9]+$").matcher(str);
            if (matcher.find()) {
                return createSessionIdFromInteger(new BigInteger(matcher.group(), 36));
            }
        }
        return getAnonymousSessionId();
    }
}
