package com.amazon.identity.auth.device;

import android.os.Bundle;
import coil3.util.UtilsKt;
import com.amazon.identity.auth.device.api.MAPAccountManager;
import com.amazon.identity.auth.device.env.EnvironmentUtils;
import com.amazon.identity.kcpsdk.common.HttpVerb;
import com.amazon.identity.kcpsdk.common.WebProtocol;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class l4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f2060a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f2061b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Bundle f2062c;

    public final id a() {
        id idVar = new id();
        idVar.a(WebProtocol.WebProtocolHttps);
        idVar.c(EnvironmentUtils.getInstance().getFIRSHost());
        idVar.d("/FirsProxy/disownFiona");
        idVar.a(HttpVerb.HttpVerbGet);
        if (this.f2060a) {
            idVar.a("contentDeleted", "true");
        } else {
            idVar.a("contentDeleted", "false");
        }
        if (this.f2061b) {
            idVar.a("deregisterExisting", "true");
        } else {
            idVar.a("deregisterExisting", "false");
        }
        Bundle bundle = this.f2062c;
        if (bundle != null) {
            Bundle bundle2 = bundle.getBundle(MAPAccountManager.KEY_DEREGISTRATION_METADATA);
            if (bundle2 != null) {
                for (String str : bundle2.keySet()) {
                    String string = bundle2.getString(str);
                    if (string != null) {
                        idVar.a(str, string);
                    } else {
                        o7.a("DeregisterDeviceRequest", "Not setting the value of key " + str + " to the deregistration request as the type is unsupported.");
                    }
                }
            } else {
                o7.b("DeregisterDeviceRequest");
            }
        }
        idVar.b("Content-Type", UtilsKt.MIME_TYPE_XML);
        idVar.a(true);
        o7.b("DeregisterDeviceRequest", "DeregisterDeviceRequest: getWebRequest: constructed a web request with:\nContent Deleted: %s", this.f2060a ? "Yes" : "No");
        return idVar;
    }

    public final void a(Bundle bundle) {
        this.f2062c = bundle;
    }

    public final void a(boolean z2) {
        this.f2061b = z2;
    }

    public final void b() {
        this.f2060a = false;
    }
}
