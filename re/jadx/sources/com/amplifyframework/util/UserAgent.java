package com.amplifyframework.util;

import android.annotation.SuppressLint;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import aws.sdk.kotlin.runtime.http.AwsUserAgentMetadataKt;
import com.amplifyframework.AmplifyException;
import com.amplifyframework.core.Amplify;
import com.amplifyframework.logging.Logger;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.BiConsumer;

/* JADX INFO: loaded from: classes26.dex */
public final class UserAgent {
    private static final Logger LOG = Amplify.Logging.logger("amplify:core");
    private static UserAgent instance = null;
    private final Map<String, String> extras;
    private final String libraryName;
    private final String libraryVersion;

    public enum Platform {
        ANDROID("amplify-android"),
        FLUTTER("amplify-flutter");

        private final String libraryName;

        Platform(String str) {
            this.libraryName = str;
        }

        public String getLibraryName() {
            return this.libraryName;
        }
    }

    private UserAgent(String str, String str2, Map<String, String> map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.extras = linkedHashMap;
        this.libraryName = str;
        this.libraryVersion = str2;
        linkedHashMap.putAll(map);
        String strEscape = escape(sanitize(Build.MANUFACTURER));
        String strEscape2 = escape(sanitize(Build.MODEL));
        String strSanitize = sanitize(System.getProperty("user.language"));
        String strSanitize2 = sanitize(System.getProperty("user.region"));
        linkedHashMap.put(strEscape, strEscape2);
        linkedHashMap.put("locale", strSanitize + "_" + strSanitize2);
    }

    public static synchronized void configure(@NonNull Map<Platform, String> map) throws AmplifyException {
        String libraryName;
        String strSanitize;
        try {
            if (instance != null) {
                throw new AmplifyException("User-Agent was already configured successfully.", "User-Agent is configured internally during Amplify configuration. This method should not be called externally.");
            }
            HashMap map2 = new HashMap();
            Platform platform = Platform.FLUTTER;
            if (map.containsKey(platform)) {
                libraryName = platform.getLibraryName();
                strSanitize = map.get(platform);
                map2.put(Platform.ANDROID.getLibraryName(), sanitize("2.33.0"));
            } else {
                libraryName = Platform.ANDROID.getLibraryName();
                strSanitize = sanitize("2.33.0");
            }
            UserAgent userAgent = new UserAgent(libraryName, strSanitize, map2);
            instance = userAgent;
            userAgent.setMetaData();
        } catch (Throwable th) {
            throw th;
        }
    }

    @NonNull
    private static String escape(@NonNull String str) {
        return str.replace(" ", "_");
    }

    private String getExtrasString() {
        final StringBuilder sb = new StringBuilder();
        this.extras.forEach(new BiConsumer() { // from class: com.amplifyframework.util.UserAgent$$ExternalSyntheticLambda0
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                UserAgent.lambda$getExtrasString$1(sb, (String) obj, (String) obj2);
            }
        });
        return sb.toString();
    }

    public static boolean isFlutter() {
        return string().contains(Platform.FLUTTER.libraryName);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getExtrasString$1(StringBuilder sb, String str, String str2) {
        sb.append(" md/" + str + "/" + str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setMetaData$0(String str, String str2) {
        System.setProperty("aws.customMetadata." + str, str2);
    }

    @VisibleForTesting
    public static synchronized void reset() {
        instance = null;
    }

    @NonNull
    private static String sanitize(@Nullable String str) {
        return str != null ? str : "UNKNOWN";
    }

    private void setMetaData() {
        System.setProperty(AwsUserAgentMetadataKt.FRAMEWORK_METADATA_PROP, this.libraryName + ":" + this.libraryVersion);
        this.extras.forEach(new UserAgent$$ExternalSyntheticLambda1());
    }

    @NonNull
    @SuppressLint({"SyntheticAccessor"})
    public static String string() {
        UserAgent userAgent = instance;
        if (userAgent != null) {
            return userAgent.toString();
        }
        LOG.debug("User-Agent is not yet configured. Returning default Android user-agent.");
        return new UserAgent(Platform.ANDROID.getLibraryName(), "2.33.0", new HashMap()).toString();
    }

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.libraryName + ":" + this.libraryVersion);
        sb.append(getExtrasString());
        return sb.toString();
    }
}
