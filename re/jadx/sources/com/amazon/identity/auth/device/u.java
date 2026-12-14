package com.amazon.identity.auth.device;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.amazon.identity.auth.device.api.AccountMigrationCallback;
import com.amazon.identity.auth.device.api.MAPAccountManager;
import com.amazon.identity.auth.device.api.MAPError;
import com.amazon.identity.auth.device.api.MAPErrorCallbackHelper;
import com.amazon.identity.auth.device.attribute.DeviceAttribute;
import com.amazon.identity.auth.device.callback.RemoteCallbackWrapper;
import com.amazon.identity.auth.device.endpoint.OpenIdRequest;
import com.amazon.identity.auth.device.fragment.MAPGenericFragmentActivity;
import com.amazon.identity.auth.device.utils.AccountConstants;
import com.amazon.rabbit.android.shared.deeplinking.DeeplinkManagerKt;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f2789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Bundle f2790b = new Bundle();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicBoolean f2791c = new AtomicBoolean(false);

    public u(ub ubVar) {
        this.f2789a = ubVar;
    }

    public final void a(wc wcVar, String str, String str2, String str3, String str4, String str5, AccountMigrationCallback accountMigrationCallback) {
        String strA = OpenIdRequest.a(ca.c(this.f2789a), z9.a(this.f2789a, DeviceAttribute.CentralDeviceType));
        m3 m3VarE = m3.e();
        m3VarE.a();
        String strD = m3VarE.d();
        String strC = m3VarE.c();
        String strB = m3VarE.b();
        this.f2790b.putString("keyFragmentType", "AuthFragment");
        this.f2790b.putString("keyFragmentContainerIdName", "fragmentwebview");
        this.f2790b.putString(AccountConstants.KEY_CODE_VERIFIER, strD);
        this.f2790b.putString(AccountConstants.KEY_CODE_CHALLENGE_METHOD, strC);
        this.f2790b.putString(AccountConstants.KEY_CLIENT_ID, strA);
        this.f2790b.putString(AccountConstants.KEY_ACCOUNT_MIGRATION_DOMAIN, str3);
        this.f2790b.putString(MAPAccountManager.AuthPortalActivityUIOptions.KEY_PROGRESSBAR_STATE, MAPAccountManager.AuthPortalActivityUIOptions.ProgressBarState.PROGRESS_BAR.getValue());
        this.f2790b.putString(MAPAccountManager.AuthPortalActivityUIOptions.KEY_PROGRESSBAR_POSITION, MAPAccountManager.AuthPortalActivityUIOptions.ScreenPosition.BOTTOM_CENTER.getValue());
        Bundle bundle = new Bundle();
        bundle.putString(AccountConstants.KEY_CODE_CHALLENGE, strB);
        bundle.putString(AccountConstants.KEY_CODE_CHALLENGE_METHOD, "S256");
        bundle.putBoolean("use_code_response_type", true);
        OpenIdRequest openIdRequest = new OpenIdRequest(strA, OpenIdRequest.REQUEST_TYPE.SIGN_IN, bundle);
        openIdRequest.a(true);
        Bundle bundleD = openIdRequest.d();
        m8.a aVarC = new p8(this.f2789a, str, str2, str3, str4, str5, OpenIdRequest.b(str3), OpenIdRequest.a(str3), bundleD).c(wcVar);
        JSONObject jSONObject = aVarC.f2093a;
        if (jSONObject == null) {
            accountMigrationCallback.onError(MAPErrorCallbackHelper.getErrorBundle(MAPError.CommonError.INTERNAL_ERROR, "Empty response from Panda Service"));
        } else {
            String strOptString = jSONObject.optString(AccountConstants.KEY_PANDA_ACCOUNT_MIGRATION_RESPONSE_PRE_AUTH_URL);
            String strOptString2 = aVarC.f2093a.optString(AccountConstants.KEY_PANDA_ACCOUNT_MIGRATION_RESPONSE_POST_AUTH_URL);
            this.f2791c.set(TextUtils.isEmpty(strOptString2));
            if (TextUtils.isEmpty(strOptString)) {
                accountMigrationCallback.onError(MAPErrorCallbackHelper.getErrorBundle(MAPError.CommonError.INTERNAL_ERROR, aVarC.f2093a.toString()));
            } else {
                this.f2790b.putString(AccountConstants.KEY_ACCOUNT_MIGRATION_PRE_AUTH_URL, strOptString);
                this.f2790b.putString(AccountConstants.KEY_ACCOUNT_MIGRATION_POST_AUTH_URL, strOptString2);
            }
        }
        t tVar = new t(this, accountMigrationCallback);
        if (TextUtils.isEmpty(this.f2790b.getString(AccountConstants.KEY_ACCOUNT_MIGRATION_PRE_AUTH_URL))) {
            o7.d("AccountMigrationLogic", "Pre-auth URL is null or empty, cannot proceed with account migration");
            return;
        }
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(this.f2789a.getPackageName(), MAPGenericFragmentActivity.class.getName()));
        this.f2790b.putParcelable(DeeplinkManagerKt.QUERY_PARAM_CALLBACK, new RemoteCallbackWrapper(tVar));
        intent.putExtras(this.f2790b);
        intent.addFlags(268435456);
        this.f2789a.startActivity(intent);
    }
}
