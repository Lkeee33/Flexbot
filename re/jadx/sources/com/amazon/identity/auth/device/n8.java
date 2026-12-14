package com.amazon.identity.auth.device;

import android.os.Build;
import android.text.TextUtils;
import com.amazon.identity.auth.accounts.CentralAccountManagerCommunication;
import com.amazon.identity.auth.device.age.AgeSignal;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class n8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f2127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f2128b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f2129c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f2130d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f2131e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f2132f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private bc f2133g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f2134h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f2135i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f2136j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f2137k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private AgeSignal f2138l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f2139m = true;

    public final JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject.put("auth_data", jSONObject2);
        if (this.f2139m) {
            jSONObject2.put("use_global_authentication", "true");
        } else {
            jSONObject2.put("use_global_authentication", "false");
        }
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("password", this.f2129c);
        if (!TextUtils.isEmpty(this.f2127a) && !TextUtils.isEmpty(this.f2128b)) {
            throw new IllegalStateException("Invalid parameters. Cannot set both login and directedId.");
        }
        if (!TextUtils.isEmpty(this.f2127a)) {
            jSONObject3.put("user_id", this.f2127a);
            jSONObject2.put("user_id_password", jSONObject3);
        } else if (!TextUtils.isEmpty(this.f2128b)) {
            jSONObject3.put("directedId", this.f2128b);
            jSONObject2.put("directedId_password", jSONObject3);
        } else {
            if (TextUtils.isEmpty(this.f2137k)) {
                throw new IllegalStateException("Invalid parameters.");
            }
            jSONObject3.put("access_token", this.f2137k);
            jSONObject2.put("access_token_password", jSONObject3);
        }
        if (!TextUtils.isEmpty(this.f2130d)) {
            jSONObject2.put("trusted_device_token", this.f2130d);
        }
        JSONObject jSONObject4 = new JSONObject();
        jSONObject.put("signin_data", jSONObject4);
        jSONObject4.put("device_serial", this.f2131e);
        jSONObject4.put(CentralAccountManagerCommunication.RegisterChildApplication.KEY_DEVICE_TYPE, this.f2132f);
        jSONObject4.put("domain", "Device");
        String str = this.f2134h;
        if (str == null) {
            str = "defaultAppName";
        }
        jSONObject4.put("app_name", str);
        String str2 = this.f2135i;
        if (str2 == null) {
            str2 = "defaultAppVersion";
        }
        jSONObject4.put("app_version", str2);
        jSONObject4.put("device_model", Build.MODEL);
        jSONObject4.put("os_version", Build.FINGERPRINT);
        bc bcVar = this.f2133g;
        jSONObject4.put("software_version", bcVar != null ? bcVar.a() : "defaultSoftwareVersion");
        String str3 = this.f2136j;
        if (!TextUtils.isEmpty(str3)) {
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put("frc", str3);
            jSONObject.put("user_context_map", jSONObject5);
        }
        AgeSignal ageSignal = this.f2138l;
        jSONObject.putOpt("age_info", ageSignal == null ? null : ageSignal.getAgeSignalJson());
        if (this.f2133g == null) {
            o7.a("PandaAuthenticateAccountRequest", " software_version was undefined.");
        }
        return jSONObject;
    }

    public final void a(AgeSignal ageSignal) {
        this.f2138l = ageSignal;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0043  */
    /* JADX WARN: Code duplicated, block: B:17:0x0049  */
    /* JADX WARN: Code duplicated, block: B:25:0x0071  */
    /* JADX WARN: Code duplicated, block: B:27:0x0077  */
    public final void a(ob obVar) {
        String strF;
        bc bcVar;
        String strD = obVar.d();
        if (lb.a(strD)) {
            o7.b("RequestValidationHelper", "isValidDeviceSerialNumber: returning false because a null or empty device serial number was given.");
        } else {
            if (strD != null && strD.matches("[a-zA-Z0-9]*")) {
                if (strD.length() > 51) {
                    o7.d("RequestValidationHelper", "isValidDeviceSerialNumber: returning false because a serial number that is too long (more than 51 characters) was given.");
                } else {
                    this.f2131e = strD;
                }
                strF = obVar.f();
                if (!lb.a(strF)) {
                    if (strF == null && strF.matches("[a-zA-Z0-9]*")) {
                        this.f2132f = strF;
                    } else {
                        o7.b("RequestValidationHelper", "isValidDeviceType: returning false because a non alpha numeric device type was given.");
                    }
                    bcVar = new bc(Long.toString(obVar.b()));
                    if (bcVar.b()) {
                        this.f2133g = bcVar;
                    } else {
                        o7.a("PandaAuthenticateAccountRequest", " setDeviceSoftwareVersion: device software version is invalid. Cannot be set.");
                    }
                }
                o7.b("RequestValidationHelper", "isValidDeviceType: returning false because a null or empty device type was given.");
                o7.a("PandaAuthenticateAccountRequest", " setDeviceType: deviceType was invalid. Cannot be set.");
                bcVar = new bc(Long.toString(obVar.b()));
                if (bcVar.b()) {
                    o7.a("PandaAuthenticateAccountRequest", " setDeviceSoftwareVersion: device software version is invalid. Cannot be set.");
                } else {
                    this.f2133g = bcVar;
                }
            }
            o7.b("RequestValidationHelper", "isValidDeviceSerialNumber: returning false because a non alpha numeric serial number was given.");
        }
        o7.a("PandaAuthenticateAccountRequest", " setDeviceSerialNumber: device serial number was invalid. Cannot be set.");
        strF = obVar.f();
        if (!lb.a(strF)) {
            o7.b("RequestValidationHelper", "isValidDeviceType: returning false because a null or empty device type was given.");
        } else {
            if (strF == null) {
            }
            o7.b("RequestValidationHelper", "isValidDeviceType: returning false because a non alpha numeric device type was given.");
        }
        o7.a("PandaAuthenticateAccountRequest", " setDeviceType: deviceType was invalid. Cannot be set.");
        bcVar = new bc(Long.toString(obVar.b()));
        if (bcVar.b()) {
            o7.a("PandaAuthenticateAccountRequest", " setDeviceSoftwareVersion: device software version is invalid. Cannot be set.");
        } else {
            this.f2133g = bcVar;
        }
    }

    public final void a(String str) {
        if (TextUtils.isEmpty(str)) {
            o7.a("PandaAuthenticateAccountRequest", "setAccessToken: access_token is not empty. Cannot be set.");
        } else {
            this.f2137k = str;
        }
    }

    public final void a(boolean z2) {
        this.f2139m = z2;
    }

    public final void b(String str) {
        if (!lb.a(str)) {
            this.f2128b = str;
        } else {
            o7.b("PandaAuthenticateAccountRequest", " isValidDirectedId: returning false because a null or empty directedId was given.");
            o7.a("PandaAuthenticateAccountRequest", " setDirectedId: directedId was invalid. Cannot be set.");
        }
    }

    public final void c(String str) {
        if (!TextUtils.isEmpty(str)) {
            o7.b("PandaAuthenticateAccountRequest");
        }
        this.f2136j = str;
    }

    public final void d(String str) {
        this.f2134h = str;
    }

    public final void e(String str) {
        this.f2135i = str;
    }

    public final void f(String str) {
        if (!lb.a(str)) {
            this.f2129c = str;
        } else {
            o7.b("PandaAuthenticateAccountRequest", " isValidPassword: returning false because a null or empty password was given.");
            o7.a("PandaAuthenticateAccountRequest", " setPassword: password was invalid. Cannot be set.");
        }
    }

    public final void g(String str) {
        this.f2130d = str;
    }

    public final void h(String str) {
        if (!lb.a(str)) {
            this.f2127a = str;
        } else {
            o7.b("PandaAuthenticateAccountRequest", " isValidUserID: returning false because a null or empty user ID was given.");
            o7.a("PandaAuthenticateAccountRequest", " setUserID: userID was invalid. Cannot be set.");
        }
    }
}
