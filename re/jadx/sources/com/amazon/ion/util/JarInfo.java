package com.amazon.ion.util;

import com.amazon.ion.IonException;
import com.amazon.ion.Timestamp;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/* JADX INFO: loaded from: classes24.dex */
public final class JarInfo {
    private Timestamp ourBuildTime;
    private String ourProjectVersion;

    public JarInfo() throws IonException {
        loadBuildProperties();
    }

    private void loadBuildProperties() throws IonException {
        try {
            Properties properties = new Properties();
            InputStream resourceAsStream = JarInfo.class.getResourceAsStream("/ion-java.properties");
            if (resourceAsStream != null) {
                try {
                    properties.load(resourceAsStream);
                    resourceAsStream.close();
                } catch (Throwable th) {
                    resourceAsStream.close();
                    throw th;
                }
            }
            this.ourProjectVersion = nonEmptyProperty(properties, "build.version");
            String strNonEmptyProperty = nonEmptyProperty(properties, "build.time");
            if (strNonEmptyProperty != null) {
                try {
                    this.ourBuildTime = Timestamp.valueOf(strNonEmptyProperty);
                } catch (IllegalArgumentException unused) {
                }
            }
        } catch (IOException e2) {
            throw new IonException("Unable to load /ion-java.properties", e2);
        }
    }

    private static String nonEmptyProperty(Properties properties, String str) {
        String property = properties.getProperty(str, "");
        if (property.length() == 0) {
            return null;
        }
        return property;
    }

    public Timestamp getBuildTime() {
        return this.ourBuildTime;
    }

    public String getProjectVersion() {
        return this.ourProjectVersion;
    }
}
