package com.amazon.identity.auth.device;

import android.net.Uri;
import com.amazon.identity.auth.accounts.CentralAccountManagerCommunication;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class y4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Uri f3019a = Uri.parse("content://com.amazon.device.information.provider");

    /* JADX INFO: compiled from: DCP */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Uri f3020a = Uri.withAppendedPath(y4.f3019a, "device_info");

        static {
            ArrayList arrayList = new ArrayList();
            arrayList.add(CentralAccountManagerCommunication.RegisterChildApplication.KEY_DEVICE_TYPE);
            arrayList.add("dsn");
            Collections.unmodifiableList(arrayList);
        }
    }
}
