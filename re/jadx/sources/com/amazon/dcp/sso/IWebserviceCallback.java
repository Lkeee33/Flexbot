package com.amazon.dcp.sso;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.Map;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes23.dex */
public interface IWebserviceCallback extends IInterface {
    public static final String DESCRIPTOR = "com.amazon.dcp.sso.IWebserviceCallback";

    /* JADX INFO: compiled from: DCP */
    public static abstract class Stub extends Binder implements IWebserviceCallback {
        static final int TRANSACTION_onAuthenticationFailed = 3;
        static final int TRANSACTION_onBadResponse = 4;
        static final int TRANSACTION_onInvalidRequest = 5;
        static final int TRANSACTION_onNetworkError = 2;
        static final int TRANSACTION_onResponseReceived = 1;

        /* JADX INFO: compiled from: DCP */
        public static class Proxy implements IWebserviceCallback {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IWebserviceCallback.DESCRIPTOR;
            }

            @Override // com.amazon.dcp.sso.IWebserviceCallback
            public void onAuthenticationFailed() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IWebserviceCallback.DESCRIPTOR);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.amazon.dcp.sso.IWebserviceCallback
            public void onBadResponse() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IWebserviceCallback.DESCRIPTOR);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.amazon.dcp.sso.IWebserviceCallback
            public void onInvalidRequest() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IWebserviceCallback.DESCRIPTOR);
                    this.mRemote.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.amazon.dcp.sso.IWebserviceCallback
            public void onNetworkError() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IWebserviceCallback.DESCRIPTOR);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.amazon.dcp.sso.IWebserviceCallback
            public void onResponseReceived(long j2, Map map, byte[] bArr) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IWebserviceCallback.DESCRIPTOR);
                    parcelObtain.writeLong(j2);
                    parcelObtain.writeMap(map);
                    parcelObtain.writeByteArray(bArr);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IWebserviceCallback.DESCRIPTOR);
        }

        public static IWebserviceCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IWebserviceCallback.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IWebserviceCallback)) ? new Proxy(iBinder) : (IWebserviceCallback) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
            if (i2 >= 1 && i2 <= 16777215) {
                parcel.enforceInterface(IWebserviceCallback.DESCRIPTOR);
            }
            if (i2 == 1598968902) {
                parcel2.writeString(IWebserviceCallback.DESCRIPTOR);
                return true;
            }
            if (i2 == 1) {
                onResponseReceived(parcel.readLong(), parcel.readHashMap(getClass().getClassLoader()), parcel.createByteArray());
                parcel2.writeNoException();
            } else if (i2 == 2) {
                onNetworkError();
                parcel2.writeNoException();
            } else if (i2 == 3) {
                onAuthenticationFailed();
                parcel2.writeNoException();
            } else if (i2 == 4) {
                onBadResponse();
                parcel2.writeNoException();
            } else {
                if (i2 != 5) {
                    return super.onTransact(i2, parcel, parcel2, i3);
                }
                onInvalidRequest();
                parcel2.writeNoException();
            }
            return true;
        }
    }

    void onAuthenticationFailed() throws RemoteException;

    void onBadResponse() throws RemoteException;

    void onInvalidRequest() throws RemoteException;

    void onNetworkError() throws RemoteException;

    void onResponseReceived(long j2, Map map, byte[] bArr) throws RemoteException;
}
