package com.amazon.identity.auth.device;

import coil3.util.UtilsKt;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfiguration;
import com.amazon.identity.auth.device.env.EnvironmentUtils;
import com.amazon.identity.kcpsdk.common.HttpVerb;
import java.util.HashMap;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class yc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f3033a = a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f3034b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f3035c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private bc f3036d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private HashMap f3037e;

    public static String a() {
        return "https://" + EnvironmentUtils.getInstance().getFIRSHost() + "/FirsProxy/getDeviceCredentials";
    }

    public final void a(bc bcVar) {
        this.f3036d = bcVar;
    }

    public final void a(String str) {
        if (!lb.a(str)) {
            this.f3034b = str;
        } else {
            o7.b("UpdateDeviceCredentialsRequest", "isValidReason: returning false because a null or empty reason was given.");
            o7.a("UpdateDeviceCredentialsRequest", "setReason: reason was invalid. Cannot be set.");
        }
    }

    public final void a(HashMap map) {
        this.f3037e = new HashMap(map);
    }

    public final id b() {
        if (lb.a(this.f3033a)) {
            o7.d("UpdateDeviceCredentialsRequest", "isValid: returning false because a valid url has not been set.");
            o7.a("UpdateDeviceCredentialsRequest", "getWebRequest: Cannot construct a WebRequest because the UpdateDeviceCredentialsRequest is invalid. (See previous warnings from UpdateDeviceCredentialsRequest::isValid for details.)");
            return null;
        }
        id idVar = new id();
        idVar.e(this.f3033a);
        idVar.a(HttpVerb.HttpVerbGet);
        String str = this.f3034b;
        if (str != null) {
            idVar.a("reason", str);
        }
        bc bcVar = this.f3036d;
        if (bcVar != null) {
            idVar.a(MetricsConfiguration.SOFTWARE_VERSION, bcVar.a());
        }
        String str2 = this.f3035c;
        if (str2 != null) {
            idVar.a("softwareComponentId", str2);
        }
        idVar.b("Content-Type", UtilsKt.MIME_TYPE_XML);
        HashMap map = this.f3037e;
        if (map != null && map.size() > 0) {
            xd xdVar = new xd("request", new yd[0]);
            xdVar.a(new wd(this.f3037e));
            idVar.b(xdVar.a());
            idVar.a(HttpVerb.HttpVerbPost);
        }
        idVar.a(true);
        o7.b("UpdateDeviceCredentialsRequest", "getWebRequest: constructed a web request with:\nReason: %s", this.f3034b);
        return idVar;
    }

    public final void b(String str) {
        this.f3035c = str;
    }

    public final void c(String str) {
        if (id.a(str)) {
            this.f3033a = str;
        } else {
            o7.a("UpdateDeviceCredentialsRequest", "setURL: url is invalid. Cannot be set. Invalidating default URL to prevent it from being used.");
            this.f3033a = null;
        }
    }
}
