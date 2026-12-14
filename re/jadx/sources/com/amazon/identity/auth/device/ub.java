package com.amazon.identity.auth.device;

import android.content.Context;
import android.content.ContextWrapper;
import com.amazon.identity.auth.accounts.AmazonAccountManager;
import com.amazon.identity.auth.accounts.CentralAccountManagerCommunication;
import com.amazon.identity.auth.device.api.MAPAccountManager;
import com.amazon.identity.auth.device.api.TokenManagement;
import com.amazon.identity.auth.device.storage.LocalDataStorage;
import com.amazon.identity.mobi.common.utils.SystemWrapper;
import java.io.File;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class ub extends ContextWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, Object> f2849a;

    private ub(Context context) {
        super(context);
        this.f2849a = Collections.synchronizedMap(new HashMap());
    }

    public static ub a(Context context) {
        return context instanceof ub ? (ub) context : new ub(context);
    }

    public final com.amazon.identity.auth.device.storage.f a() {
        return ((f4) getSystemService("dcp_data_storage_factory")).a();
    }

    public final synchronized com.amazon.identity.auth.device.features.a b() {
        return com.amazon.identity.auth.device.features.a.a(new com.amazon.identity.auth.device.features.b(this));
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final File getFilesDir() {
        return super.getFilesDir();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        Object systemService = getBaseContext().getSystemService(str);
        if (systemService != null) {
            return systemService;
        }
        Object tdVar = this.f2849a.get(str);
        if (tdVar == null) {
            if ("dcp_system".equals(str)) {
                tdVar = new SystemWrapper();
            } else if ("dcp_device_info".equals(str)) {
                tdVar = x4.b(this);
            } else if ("dcp_account_manager".equals(str)) {
                tdVar = s.a(this);
            } else if ("dcp_single_threaded_executor".equals(str)) {
                tdVar = Executors.newSingleThreadExecutor(pc.a("MAP-ServiceWrappingContextThread"));
            } else if ("dcp_amazon_account_man".equals(str)) {
                tdVar = new AmazonAccountManager(this);
            } else if ("dcp_authenticated_url_connection_factory".equals(str)) {
                tdVar = new h2();
            } else if ("dcp_token_cache_holder".equals(str)) {
                tdVar = sc.a(this);
            } else if ("dcp_data_storage_factory".equals(str)) {
                tdVar = com.amazon.identity.auth.device.storage.g.b(this);
            } else if ("sso_map_account_manager_communicator".equals(str)) {
                tdVar = new CentralAccountManagerCommunication(this, new w5(this, "com.amazon.dcp.sso.ErrorCode", "com.amazon.dcp.sso.ErrorMessage", Integer.valueOf(MAPAccountManager.RegistrationError.REGISTER_FAILED.value())));
            } else if ("dcp_token_mangement".equals(str)) {
                tdVar = new TokenManagement(this);
            } else if ("sso_local_datastorage".equals(str)) {
                tdVar = LocalDataStorage.a(this);
            } else if ("sso_alarm_maanger".equals(str)) {
                tdVar = new v0(this);
            } else if ("sso_platform".equals(str)) {
                tdVar = new da(this);
            } else if ("sso_webservice_caller_creator".equals(str)) {
                tdVar = new g1(this);
            } else if ("sso_telephony_service".equals(str)) {
                tdVar = new oc(this);
            } else {
                tdVar = "sso_window_manager".equals(str) ? new td(this) : null;
            }
            this.f2849a.put(str, tdVar);
        }
        return tdVar;
    }
}
