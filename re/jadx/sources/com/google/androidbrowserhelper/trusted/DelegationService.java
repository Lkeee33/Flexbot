package com.google.androidbrowserhelper.trusted;

import android.annotation.SuppressLint;
import android.content.pm.PackageManager;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.browser.trusted.Token;
import androidx.browser.trusted.TokenStore;
import androidx.browser.trusted.TrustedWebActivityCallbackRemote;
import androidx.browser.trusted.TrustedWebActivityService;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes12.dex */
public class DelegationService extends TrustedWebActivityService {
    public final ArrayList mExtraCommandHandlers;
    public SharedPreferencesTokenStore mTokenStore;

    public DelegationService() {
        ArrayList arrayList = new ArrayList();
        this.mExtraCommandHandlers = arrayList;
        arrayList.add(new NotificationDelegationExtraCommandHandler());
    }

    @Override // androidx.browser.trusted.TrustedWebActivityService
    @NonNull
    @SuppressLint({"WrongThread"})
    public final TokenStore getTokenStore() {
        if (this.mTokenStore == null) {
            this.mTokenStore = new SharedPreferencesTokenStore(this);
            PackageManager packageManager = getPackageManager();
            if (ChromeOsSupport.isRunningOnArc(packageManager)) {
                this.mTokenStore.store(Token.create(ChromeOsSupport.ARC_PAYMENT_APP, packageManager));
            }
        }
        return this.mTokenStore;
    }

    @Override // androidx.browser.trusted.TrustedWebActivityService
    @Nullable
    public final Bundle onExtraCommand(@NonNull String str, @NonNull Bundle bundle, @Nullable TrustedWebActivityCallbackRemote trustedWebActivityCallbackRemote) {
        Iterator it = this.mExtraCommandHandlers.iterator();
        while (it.hasNext()) {
            Bundle bundleHandleExtraCommand = ((ExtraCommandHandler) it.next()).handleExtraCommand(this, str, bundle);
            if (bundleHandleExtraCommand.getBoolean("success")) {
                return bundleHandleExtraCommand;
            }
        }
        return Bundle.EMPTY;
    }
}
