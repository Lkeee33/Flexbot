package com.amazon.identity.auth.device.callback;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.amazon.identity.auth.device.api.Callback;
import com.amazon.identity.auth.device.o7;
import com.amazon.identity.auth.device.pc;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public class RemoteCallbackWrapper implements Callback, Parcelable {
    public static final Parcelable.Creator<RemoteCallbackWrapper> CREATOR = new a();
    private static final int MAX_RETRIES = 1;
    private static final String TAG = "RemoteCallbackWrapper";
    private final IRemoteCallback mCallback;

    /* JADX INFO: compiled from: DCP */
    public class a implements Parcelable.Creator<RemoteCallbackWrapper> {
        @Override // android.os.Parcelable.Creator
        public final RemoteCallbackWrapper createFromParcel(Parcel parcel) {
            return new RemoteCallbackWrapper(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final RemoteCallbackWrapper[] newArray(int i2) {
            return new RemoteCallbackWrapper[i2];
        }
    }

    /* JADX INFO: compiled from: DCP */
    public static class b extends IRemoteCallback.Stub {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Callback f1412a;

        /* JADX INFO: compiled from: DCP */
        public class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Bundle f1413a;

            public a(Bundle bundle) {
                this.f1413a = bundle;
            }

            @Override // java.lang.Runnable
            public final void run() {
                b.this.f1412a.onSuccess(this.f1413a);
            }
        }

        /* JADX INFO: renamed from: com.amazon.identity.auth.device.callback.RemoteCallbackWrapper$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DCP */
        public class RunnableC0205b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Bundle f1415a;

            public RunnableC0205b(Bundle bundle) {
                this.f1415a = bundle;
            }

            @Override // java.lang.Runnable
            public final void run() {
                b.this.f1412a.onError(this.f1415a);
            }
        }

        public b(Callback callback) {
            this.f1412a = callback;
        }

        @Override // com.amazon.identity.auth.device.callback.IRemoteCallback
        public final void onError(Bundle bundle) throws RemoteException {
            if (this.f1412a != null) {
                pc.a(new RunnableC0205b(bundle));
            }
        }

        @Override // com.amazon.identity.auth.device.callback.IRemoteCallback
        public final void onSuccess(Bundle bundle) throws RemoteException {
            if (this.f1412a != null) {
                pc.a(new a(bundle));
            }
        }
    }

    public RemoteCallbackWrapper(Parcel parcel) {
        this(IRemoteCallback.Stub.asInterface(parcel.readStrongBinder()));
    }

    public RemoteCallbackWrapper(Callback callback) {
        this(new b(callback));
    }

    public RemoteCallbackWrapper(IRemoteCallback iRemoteCallback) {
        this.mCallback = iRemoteCallback;
    }

    public static IRemoteCallback toRemoteCallback(Callback callback) {
        return new b(callback);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.amazon.identity.auth.device.api.Callback
    public void onError(Bundle bundle) {
        boolean z2 = false;
        int i2 = 0;
        while (!z2 && i2 <= 1) {
            i2++;
            try {
                IRemoteCallback iRemoteCallback = this.mCallback;
                if (iRemoteCallback != null) {
                    iRemoteCallback.onError(bundle);
                } else {
                    o7.a(TAG, "Not calling onError because mCallback is null");
                }
                z2 = true;
            } catch (RemoteException e2) {
                o7.a(TAG, "onError callback failed", e2);
            } catch (Exception e3) {
                o7.a(TAG, "Exception onError", e3);
            }
        }
    }

    @Override // com.amazon.identity.auth.device.api.Callback
    public void onSuccess(Bundle bundle) {
        boolean z2 = false;
        int i2 = 0;
        while (!z2 && i2 <= 1) {
            i2++;
            try {
                IRemoteCallback iRemoteCallback = this.mCallback;
                if (iRemoteCallback != null) {
                    iRemoteCallback.onSuccess(bundle);
                } else {
                    o7.a(TAG, "Not calling onSuccess because mCallback is null");
                }
                z2 = true;
            } catch (RemoteException e2) {
                o7.a(TAG, "onSuccess callback failed", e2);
            } catch (Exception e3) {
                o7.a(TAG, "Exception onSuccess", e3);
            }
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        IRemoteCallback iRemoteCallback = this.mCallback;
        if (iRemoteCallback != null) {
            parcel.writeStrongBinder(iRemoteCallback.asBinder());
        } else {
            parcel.writeStrongBinder(null);
        }
    }
}
