package com.amazonaws.services.s3.internal;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.smartpackage.SmartPackageBuildingMatcherImpl;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes18.dex */
public final class S3HttpUtils {
    private static final String DEFAULT_ENCODING = "UTF-8";
    private static final Pattern ENCODED_CHARACTERS_PATTERN = Pattern.compile(Pattern.quote("+") + SmartPackageBuildingMatcherImpl.PIPE_DELIMITER + Pattern.quote("*") + SmartPackageBuildingMatcherImpl.PIPE_DELIMITER + Pattern.quote("%7E") + SmartPackageBuildingMatcherImpl.PIPE_DELIMITER + Pattern.quote("%2F") + SmartPackageBuildingMatcherImpl.PIPE_DELIMITER + Pattern.quote("%3A") + SmartPackageBuildingMatcherImpl.PIPE_DELIMITER + Pattern.quote("%27") + SmartPackageBuildingMatcherImpl.PIPE_DELIMITER + Pattern.quote("%28") + SmartPackageBuildingMatcherImpl.PIPE_DELIMITER + Pattern.quote("%29") + SmartPackageBuildingMatcherImpl.PIPE_DELIMITER + Pattern.quote("%21") + SmartPackageBuildingMatcherImpl.PIPE_DELIMITER + Pattern.quote("%5B") + SmartPackageBuildingMatcherImpl.PIPE_DELIMITER + Pattern.quote("%5D") + SmartPackageBuildingMatcherImpl.PIPE_DELIMITER + Pattern.quote("%24"));

    public static String urlDecode(String str) {
        if (str == null) {
            return null;
        }
        try {
            return URLDecoder.decode(str, "UTF-8");
        } catch (UnsupportedEncodingException e2) {
            throw new RuntimeException(e2);
        }
    }

    public static String urlEncode(String str, boolean z2) {
        if (str == null) {
            return "";
        }
        try {
            String strEncode = URLEncoder.encode(str, "UTF-8");
            Matcher matcher = ENCODED_CHARACTERS_PATTERN.matcher(strEncode);
            StringBuffer stringBuffer = new StringBuffer(strEncode.length());
            while (matcher.find()) {
                String strGroup = matcher.group(0);
                if ("+".equals(strGroup)) {
                    strGroup = " ";
                } else if ("*".equals(strGroup)) {
                    strGroup = "%2A";
                } else if ("%7E".equals(strGroup)) {
                    strGroup = "~";
                } else if (z2 && "%2F".equals(strGroup)) {
                    strGroup = "/";
                } else if (z2 && "%3A".equals(strGroup)) {
                    strGroup = ":";
                } else if (z2 && "%27".equals(strGroup)) {
                    strGroup = "'";
                } else if (z2 && "%28".equals(strGroup)) {
                    strGroup = "(";
                } else if (z2 && "%29".equals(strGroup)) {
                    strGroup = CrashDetailKeys.CLOSED_PARENTHESIS;
                } else if (z2 && "%21".equals(strGroup)) {
                    strGroup = "!";
                } else if (z2 && "%5B".equals(strGroup)) {
                    strGroup = "[";
                } else if (z2 && "%5D".equals(strGroup)) {
                    strGroup = "]";
                }
                matcher.appendReplacement(stringBuffer, strGroup);
            }
            matcher.appendTail(stringBuffer);
            return stringBuffer.toString();
        } catch (UnsupportedEncodingException e2) {
            throw new RuntimeException(e2);
        }
    }
}
