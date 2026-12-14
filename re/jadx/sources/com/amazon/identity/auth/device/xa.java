package com.amazon.identity.auth.device;

import java.security.NoSuchAlgorithmException;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public abstract class xa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected String f2992a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected String f2993b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected String f2994c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected String f2995d;

    public abstract id a();

    public final void a(String str) {
        if (lb.a(str)) {
            o7.b("RequestValidationHelper", "isValidDeviceSerialNumber: returning false because a null or empty device serial number was given.");
        } else if (str == null || !str.matches("[a-zA-Z0-9]*")) {
            o7.b("RequestValidationHelper", "isValidDeviceSerialNumber: returning false because a non alpha numeric serial number was given.");
        } else {
            if (str.length() <= 51) {
                this.f2993b = str;
                String strSubstring = null;
                if (str != null) {
                    try {
                        strSubstring = hc.d(str).substring(23, 31);
                    } catch (NoSuchAlgorithmException e2) {
                        o7.a("PIDGenerator", "SHA-256 algorithm does not exist.  PANICK!", e2);
                    }
                }
                this.f2994c = strSubstring;
                return;
            }
            o7.d("RequestValidationHelper", "isValidDeviceSerialNumber: returning false because a serial number that is too long (more than 51 characters) was given.");
        }
        o7.a("RegisterRequest", "setDeviceSerialNumber: device serial number was invalid. Cannot be set.");
    }

    public final void b(String str) {
        if (lb.a(str)) {
            o7.b("RequestValidationHelper", "isValidDeviceType: returning false because a null or empty device type was given.");
        } else {
            if (str != null && str.matches("[a-zA-Z0-9]*")) {
                this.f2992a = str;
                return;
            }
            o7.b("RequestValidationHelper", "isValidDeviceType: returning false because a non alpha numeric device type was given.");
        }
        o7.a("RegisterRequest", "setDeviceType: deviceType was invalid. Cannot be set.");
    }

    public final void c(String str) {
        if (lb.a(str)) {
            o7.b("RegisterRequest");
        } else {
            this.f2995d = str;
        }
    }
}
