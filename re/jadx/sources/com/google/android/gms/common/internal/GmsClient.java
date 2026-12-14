package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.content.Context;
import android.os.IInterface;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.internal.ConnectionCallbacks;
import com.google.android.gms.common.api.internal.OnConnectionFailedListener;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.1.0 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class GmsClient<T extends IInterface> extends BaseGmsClient<T> implements Api.Client {

    @Nullable
    private static volatile Executor zaa;
    public final Set zac;

    @Nullable
    public final Account zad;

    /* JADX WARN: Illegal instructions before constructor call */
    public GmsClient(@NonNull Context context, @NonNull Looper looper, int i2, @NonNull ClientSettings clientSettings, @NonNull ConnectionCallbacks connectionCallbacks, @NonNull OnConnectionFailedListener onConnectionFailedListener) {
        GmsClientSupervisor gmsClientSupervisor = GmsClientSupervisor.getInstance(context);
        GoogleApiAvailability googleApiAvailability = GoogleApiAvailability.getInstance();
        ConnectionCallbacks connectionCallbacks2 = (ConnectionCallbacks) Preconditions.checkNotNull(connectionCallbacks);
        OnConnectionFailedListener onConnectionFailedListener2 = (OnConnectionFailedListener) Preconditions.checkNotNull(onConnectionFailedListener);
        super(context, looper, gmsClientSupervisor, googleApiAvailability, i2, connectionCallbacks2 == null ? null : new zah(connectionCallbacks2), onConnectionFailedListener2 != null ? new zai(onConnectionFailedListener2) : null, clientSettings.zah);
        this.zad = clientSettings.zaa;
        Set set = clientSettings.zac;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                throw new IllegalStateException("Expanding scopes is not permitted, use implied scopes instead");
            }
        }
        this.zac = set;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    @Nullable
    public final Account getAccount() {
        return this.zad;
    }

    @Override // com.google.android.gms.common.api.Api.Client
    @NonNull
    public final Set<Scope> getScopesForConnectionlessNonSignIn() {
        return requiresSignIn() ? this.zac : Collections.EMPTY_SET;
    }
}
