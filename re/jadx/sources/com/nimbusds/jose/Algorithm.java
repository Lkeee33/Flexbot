package com.nimbusds.jose;

import java.io.Serializable;

/* JADX INFO: loaded from: classes17.dex */
public class Algorithm implements Serializable {
    public static final Algorithm NONE;
    private static final long serialVersionUID = 1;
    public final String name;

    static {
        Requirement requirement = Requirement.REQUIRED;
        NONE = new Algorithm("none");
    }

    public Algorithm(String str) {
        this.name = str;
    }

    public static Algorithm parse(String str) {
        if (str == null) {
            return null;
        }
        return new Algorithm(str);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Algorithm) {
            return this.name.equals(((Algorithm) obj).name);
        }
        return false;
    }

    public final int hashCode() {
        return this.name.hashCode();
    }

    public final String toString() {
        return this.name;
    }
}
