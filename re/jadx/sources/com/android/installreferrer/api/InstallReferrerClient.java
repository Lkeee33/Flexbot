package com.android.installreferrer.api;

import android.content.Context;
import android.os.RemoteException;
import com.amazon.rabbit.android.presentation.fullfunnel.FullFunnelTask;

/* JADX INFO: loaded from: classes26.dex */
public abstract class InstallReferrerClient {

    public static final class Builder {
        public final Context mContext;

        public Builder(Context context) {
            this.mContext = context;
        }
    }

    public static Builder newBuilder(Context context) {
        return new Builder(context);
    }

    public abstract void endConnection();

    public abstract ReferrerDetails getInstallReferrer() throws RemoteException;

    public abstract void startConnection(FullFunnelTask.AnonymousClass1 anonymousClass1);
}
