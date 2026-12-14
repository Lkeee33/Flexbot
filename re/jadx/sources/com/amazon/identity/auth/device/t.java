package com.amazon.identity.auth.device;

import android.os.Bundle;
import com.amazon.identity.auth.device.api.AccountMigrationCallback;
import com.amazon.identity.auth.device.api.Callback;
import com.amazon.identity.auth.device.utils.AccountConstants;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
final class t implements Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ AccountMigrationCallback f2581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ u f2582b;

    public t(u uVar, AccountMigrationCallback accountMigrationCallback) {
        this.f2582b = uVar;
        this.f2581a = accountMigrationCallback;
    }

    @Override // com.amazon.identity.auth.device.api.Callback
    public final void onError(Bundle bundle) {
        o7.b("AccountMigrationLogic");
        this.f2581a.onError(bundle);
    }

    @Override // com.amazon.identity.auth.device.api.Callback
    public final void onSuccess(Bundle bundle) {
        o7.b("AccountMigrationLogic");
        if (!bundle.getBoolean(AccountConstants.KEY_ACCOUNT_MIGRATION_ON_POST_AUTH_FLOW_FINISHED) && bundle.getBoolean(AccountConstants.KEY_ACCOUNT_MIGRATION_ON_ACCOUNT_ADDED_CALLBACK)) {
            o7.b("AccountMigrationLogic");
            this.f2581a.onAccountAdded(bundle.getString(AccountConstants.KEY_ACCOUNT_MIGRATION_ON_ACCOUNT_ADDED_DIRECTED_ID), bundle);
        }
        if (this.f2582b.f2791c.get() || bundle.getBoolean(AccountConstants.KEY_ACCOUNT_MIGRATION_ON_POST_AUTH_FLOW_FINISHED)) {
            o7.b("AccountMigrationLogic");
            this.f2581a.onPostAuthFlowFinished(bundle);
        }
    }
}
