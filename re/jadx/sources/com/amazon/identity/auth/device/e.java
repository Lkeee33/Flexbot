package com.amazon.identity.auth.device;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.amazon.dcp.sso.IAmazonAccountAuthenticator;
import com.amazon.dcp.sso.ISubAuthenticator;
import com.amazon.dcp.sso.ISubAuthenticatorResponse;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Context f1516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f1517b = new a(this, 0);

    /* JADX INFO: compiled from: DCP */
    public class a extends ISubAuthenticator.Stub {
        private a() {
        }

        public /* synthetic */ a(e eVar, int i2) {
            this();
        }

        @Override // com.amazon.dcp.sso.ISubAuthenticator
        public final void getAccountRemovalAllowed(ISubAuthenticatorResponse iSubAuthenticatorResponse, String str, String str2) throws RemoteException {
            sb.a(e.this.f1516a);
            e.this.a(iSubAuthenticatorResponse, new Account(str2, str));
        }

        @Override // com.amazon.dcp.sso.ISubAuthenticator
        public final void getAuthToken(ISubAuthenticatorResponse iSubAuthenticatorResponse, String str, String str2, String str3, Bundle bundle, IAmazonAccountAuthenticator iAmazonAccountAuthenticator) {
            sb.a(e.this.f1516a);
            if (iSubAuthenticatorResponse == null || iAmazonAccountAuthenticator == null) {
                o7.a("AbstractSubAuthenticator", "Invalid parameter passed to getAuthToken");
            } else {
                e.this.a(iSubAuthenticatorResponse, new Account(str2, str), str3, bundle, iAmazonAccountAuthenticator);
            }
        }

        @Override // com.amazon.dcp.sso.ISubAuthenticator.Stub, android.os.Binder
        public final boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
            try {
                return super.onTransact(i2, parcel, parcel2, i3);
            } catch (RuntimeException e2) {
                o7.a("AbstractSubAuthenticator", "Unexpected Runtime Exception", e2);
                throw e2;
            }
        }

        @Override // com.amazon.dcp.sso.ISubAuthenticator
        public final void updateAuthToken(ISubAuthenticatorResponse iSubAuthenticatorResponse, String str, String str2, String str3, Bundle bundle, IAmazonAccountAuthenticator iAmazonAccountAuthenticator) {
            sb.a(e.this.f1516a);
            if (iSubAuthenticatorResponse == null || iAmazonAccountAuthenticator == null) {
                o7.a("AbstractSubAuthenticator", "Invalid parameter passed to updateAuthTokens");
            } else {
                e.this.b(iSubAuthenticatorResponse, new Account(str2, str), str3, bundle, iAmazonAccountAuthenticator);
            }
        }
    }

    public e(Context context) {
        this.f1516a = context;
    }

    public final IBinder a() {
        return this.f1517b.asBinder();
    }

    public abstract void a(ISubAuthenticatorResponse iSubAuthenticatorResponse, Account account);

    public abstract void a(ISubAuthenticatorResponse iSubAuthenticatorResponse, Account account, String str, Bundle bundle, IAmazonAccountAuthenticator iAmazonAccountAuthenticator);

    public abstract void b(ISubAuthenticatorResponse iSubAuthenticatorResponse, Account account, String str, Bundle bundle, IAmazonAccountAuthenticator iAmazonAccountAuthenticator);
}
