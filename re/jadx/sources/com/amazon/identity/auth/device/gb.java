package com.amazon.identity.auth.device;

import android.text.TextUtils;
import coil3.util.UtilsKt;
import com.amazon.identity.auth.device.env.EnvironmentUtils;
import com.amazon.identity.kcpsdk.common.HttpVerb;
import com.amazon.identity.kcpsdk.common.WebProtocol;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class gb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f1842a;

    public final id a() {
        if (this.f1842a == null) {
            o7.a("RenameDeviceRequest", "getWebRequest: Cannot construct a WebRequest because the RenameDeviceRequest is invalid. (See previous warnings from RenameDeviceRequest::isValidDeviceName for details.)");
            return null;
        }
        id idVar = new id();
        idVar.a(WebProtocol.WebProtocolHttps);
        idVar.c(EnvironmentUtils.getInstance().getFIRSHost());
        idVar.d("/FirsProxy/renameFiona");
        idVar.a(HttpVerb.HttpVerbGet);
        idVar.a("nickname", this.f1842a);
        idVar.b("Content-Type", UtilsKt.MIME_TYPE_XML);
        idVar.a(true);
        o7.b("RenameDeviceRequest", "getWebRequest: getWebRequest: constructed a web request.");
        h4.d();
        return idVar;
    }

    public final boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            o7.a("RenameDeviceRequest", "setDeviceName: device name was invalid. Cannot be set.");
            return false;
        }
        this.f1842a = str;
        return true;
    }
}
