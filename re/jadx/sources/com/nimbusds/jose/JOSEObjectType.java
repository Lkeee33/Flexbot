package com.nimbusds.jose;

import java.io.Serializable;

/* JADX INFO: loaded from: classes17.dex */
public final class JOSEObjectType implements Serializable {
    public static final JOSEObjectType JOSE = new JOSEObjectType("JOSE");
    public static final JOSEObjectType JOSE_JSON = new JOSEObjectType("JOSE+JSON");
    public static final JOSEObjectType JWT = new JOSEObjectType("JWT");
    private static final long serialVersionUID = 1;
    public final String type;

    public JOSEObjectType(String str) {
        this.type = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof JOSEObjectType) {
            return this.type.equalsIgnoreCase(((JOSEObjectType) obj).type);
        }
        return false;
    }

    public final int hashCode() {
        return this.type.toLowerCase().hashCode();
    }

    public final String toString() {
        return this.type;
    }
}
