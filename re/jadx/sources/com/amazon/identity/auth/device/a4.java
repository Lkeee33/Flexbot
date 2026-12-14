package com.amazon.identity.auth.device;

import com.amazon.identity.auth.device.api.CustomerAttributeKeys;
import com.amazon.identity.auth.device.utils.AccountConstants;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class a4 {
    public static boolean a(n6 n6Var) {
        return "com.amazon.dcp.sso.property.deviceemail".equals(n6Var.a()) || "com.amazon.dcp.sso.property.devicename".equals(n6Var.a()) || "com.amazon.dcp.sso.property.username".equals(n6Var.a()) || "com.amazon.dcp.sso.property.firstname".equals(n6Var.a()) || "com.amazon.dcp.sso.token.devicedevicetype".equals(n6Var.a()) || "com.amazon.dcp.sso.token.device.deviceserialname".equals(n6Var.a()) || "com.amazon.dcp.sso.token.device.accountpool".equals(n6Var.a()) || "com.amazon.dcp.sso.property.account.delegateeaccount".equals(n6Var.a()) || CustomerAttributeKeys.KEY_IS_ANONYMOUS.equals(n6Var.a()) || AccountConstants.KEY_ACCOUNT_UUID.equals(n6Var.a()) || AccountConstants.KEY_SECONDARY_AMAZON_ACCOUNT.equals(n6Var.a()) || AccountConstants.KEY_DEVICE_ACCOUNT_ROLE.equals(n6Var.a()) || n6Var.a().startsWith("com.amazon.dcp.sso.property.account.extratokens");
    }
}
