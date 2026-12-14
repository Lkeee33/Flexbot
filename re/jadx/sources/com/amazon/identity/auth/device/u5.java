package com.amazon.identity.auth.device;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import androidx.camera.camera2.internal.Camera2CameraImpl$$ExternalSyntheticOutline1;
import androidx.camera.core.impl.utils.Exif$$ExternalSyntheticOutline0;
import com.amazon.identity.auth.device.api.CookieKeys;
import com.amazon.identity.auth.device.token.MAPCookie;
import com.amazonaws.services.s3.model.InstructionFileId;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class u5 extends s3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.amazon.identity.auth.device.storage.f f2825a;

    public u5(com.amazon.identity.auth.device.storage.f fVar) {
        this.f2825a = fVar;
    }

    @Override // com.amazon.identity.auth.device.s3
    public final List<MAPCookie> a(String str, String str2, String str3, String str4) {
        String string;
        com.amazon.identity.auth.device.storage.f fVar = this.f2825a;
        if (TextUtils.isEmpty(str4)) {
            string = Camera2CameraImpl$$ExternalSyntheticOutline1.m("com.amazon.dcp.sso.token.amazon.actor.cookies.json.", str3, InstructionFileId.DOT, str2);
        } else {
            StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("com.amazon.dcp.sso.token.amazon.actor.cookies.json.", str3, InstructionFileId.DOT, str2, "#");
            sbM.append(str4);
            string = sbM.toString();
        }
        return w3.a(fVar.d(str, string), str);
    }

    @Override // com.amazon.identity.auth.device.s3
    public final Map a(String str, String str2, ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            o7.b("GenericCookieDataStore");
            return Collections.EMPTY_MAP;
        }
        HashMap map = new HashMap();
        String strM = TextUtils.isEmpty(null) ? TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("com.amazon.dcp.sso.token.amazon.cookies.", str2) : GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("com.amazon.dcp.sso.token.amazon.cookies.", str2, "#null");
        Bundle bundle = new Bundle();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((MAPCookie) it.next()).b());
        }
        bundle.putStringArray(CookieKeys.KEY_COOKIES, (String[]) arrayList2.toArray(new String[arrayList2.size()]));
        map.put(strM, l9.a(bundle));
        map.put(TextUtils.isEmpty(null) ? TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("com.amazon.dcp.sso.token.amazon.cookies.json.", str2) : GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("com.amazon.dcp.sso.token.amazon.cookies.json.", str2, "#null"), w3.a(arrayList));
        return map;
    }

    @Override // com.amazon.identity.auth.device.s3
    public final void a(String str, String str2, String str3, String str4, List<MAPCookie> list) {
        String string;
        com.amazon.identity.auth.device.storage.f fVar = this.f2825a;
        HashMap map = new HashMap();
        if (TextUtils.isEmpty(str4)) {
            string = Camera2CameraImpl$$ExternalSyntheticOutline1.m("com.amazon.dcp.sso.token.amazon.actor.cookies.json.", str3, InstructionFileId.DOT, str2);
        } else {
            StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("com.amazon.dcp.sso.token.amazon.actor.cookies.json.", str3, InstructionFileId.DOT, str2, "#");
            sbM.append(str4);
            string = sbM.toString();
        }
        map.put(string, w3.a(list));
        fVar.b(str, map);
    }

    @Override // com.amazon.identity.auth.device.s3
    public final boolean a(ub ubVar, String str) {
        throw new IllegalStateException("Clear cookies is not supported");
    }

    @Override // com.amazon.identity.auth.device.s3
    public final ArrayList b(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            ArrayList arrayListB = w3.b(this.f2825a.c("com.amazon.identity.auth.device.cookiekeys.namespace.nonAuth", TextUtils.isEmpty(str3) ? str2 : Exif$$ExternalSyntheticOutline0.m(str2, "#", str3)), null);
            if (n3.a(arrayListB)) {
                arrayListB = w3.a(this.f2825a.c("com.amazon.identity.auth.device.cookiekeys.namespace.nonAuth", TextUtils.isEmpty(str3) ? TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("json.", str2) : Camera2CameraImpl$$ExternalSyntheticOutline1.m("json.", str2, "#", str3)), null);
                if (!n3.a(arrayListB)) {
                    pc.c(new t5(this, str, str2, str3, new ArrayList(arrayListB)));
                }
            }
            return arrayListB;
        }
        ArrayList arrayListB2 = w3.b(this.f2825a.d(str, TextUtils.isEmpty(str3) ? TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("com.amazon.dcp.sso.token.amazon.cookies.", str2) : Camera2CameraImpl$$ExternalSyntheticOutline1.m("com.amazon.dcp.sso.token.amazon.cookies.", str2, "#", str3)), str);
        if (n3.a(arrayListB2)) {
            arrayListB2 = w3.a(this.f2825a.d(str, TextUtils.isEmpty(str3) ? TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("com.amazon.dcp.sso.token.amazon.cookies.json.", str2) : Camera2CameraImpl$$ExternalSyntheticOutline1.m("com.amazon.dcp.sso.token.amazon.cookies.json.", str2, "#", str3)), str);
            if (!n3.a(arrayListB2)) {
                pc.c(new t5(this, str, str2, str3, new ArrayList(arrayListB2)));
            }
        }
        return arrayListB2;
    }

    @Override // com.amazon.identity.auth.device.s3
    public final void b(String str, String str2, String str3, List<MAPCookie> list) {
        String[] strArr;
        String[] strArr2;
        if (TextUtils.isEmpty(str)) {
            HashMap map = new HashMap();
            String strM = TextUtils.isEmpty(str3) ? str2 : Exif$$ExternalSyntheticOutline0.m(str2, "#", str3);
            Bundle bundle = new Bundle();
            if (list != null) {
                ArrayList arrayList = new ArrayList();
                Iterator<MAPCookie> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().b());
                }
                strArr2 = (String[]) arrayList.toArray(new String[arrayList.size()]);
            } else {
                strArr2 = new String[0];
            }
            bundle.putStringArray(CookieKeys.KEY_COOKIES, strArr2);
            map.put(strM, l9.a(bundle));
            map.put(TextUtils.isEmpty(str3) ? TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("json.", str2) : Camera2CameraImpl$$ExternalSyntheticOutline1.m("json.", str2, "#", str3), w3.a(list));
            this.f2825a.a("com.amazon.identity.auth.device.cookiekeys.namespace.nonAuth", map);
            return;
        }
        com.amazon.identity.auth.device.storage.f fVar = this.f2825a;
        HashMap map2 = new HashMap();
        String strM2 = TextUtils.isEmpty(str3) ? TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("com.amazon.dcp.sso.token.amazon.cookies.", str2) : Camera2CameraImpl$$ExternalSyntheticOutline1.m("com.amazon.dcp.sso.token.amazon.cookies.", str2, "#", str3);
        Bundle bundle2 = new Bundle();
        if (list != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator<MAPCookie> it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList2.add(it2.next().b());
            }
            strArr = (String[]) arrayList2.toArray(new String[arrayList2.size()]);
        } else {
            strArr = new String[0];
        }
        bundle2.putStringArray(CookieKeys.KEY_COOKIES, strArr);
        map2.put(strM2, l9.a(bundle2));
        map2.put(TextUtils.isEmpty(str3) ? TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("com.amazon.dcp.sso.token.amazon.cookies.json.", str2) : Camera2CameraImpl$$ExternalSyntheticOutline1.m("com.amazon.dcp.sso.token.amazon.cookies.json.", str2, "#", str3), w3.a(list));
        fVar.b(str, map2);
    }
}
