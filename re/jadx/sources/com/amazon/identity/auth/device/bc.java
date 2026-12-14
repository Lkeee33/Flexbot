package com.amazon.identity.auth.device;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class bc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f1324a;

    public bc(String str) {
        if (a(str)) {
            this.f1324a = str;
        } else {
            o7.a("SoftwareVersion", "SoftwareVersion: constructed with invalid software version. Was not set.");
            this.f1324a = null;
        }
    }

    public static boolean a(String str) {
        if (str == null) {
            o7.d("SoftwareVersion", "SoftwareVersion: isValidVersion: returning false because a null version was given.");
            return false;
        }
        if (str.length() < 1 || str.length() > 37) {
            o7.d("SoftwareVersion", "SoftwareVersion: isValidVersion: returning false because an invalid length was given (must be between 1 and 37 characters).");
            return false;
        }
        if (str.matches("[0-9]*")) {
            return true;
        }
        o7.d("SoftwareVersion", "SoftwareVersion: isValidVersion: returning false because version contains invalid characters (can only contain digits)");
        return false;
    }

    public final String a() {
        return this.f1324a;
    }

    public final boolean b() {
        if (this.f1324a != null) {
            return true;
        }
        o7.d("SoftwareVersion", "SoftwareVersion: isValid: returning false because a valid software version has not been set.");
        return false;
    }
}
