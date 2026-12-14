package com.amazon.dcp.sso;

import android.net.Uri;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.Map;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes23.dex */
public interface IAmazonAccountAuthenticator extends IInterface {
    public static final String DESCRIPTOR = "com.amazon.dcp.sso.IAmazonAccountAuthenticator";

    /* JADX INFO: compiled from: DCP */
    public static abstract class Stub extends Binder implements IAmazonAccountAuthenticator {
        static final int TRANSACTION_callGetCredentialsWebservice = 1;
        static final int TRANSACTION_invalidateAuthToken = 4;
        static final int TRANSACTION_invalidateAuthTokenByTokenType = 5;
        static final int TRANSACTION_peekAuthToken = 3;
        static final int TRANSACTION_storeToken = 2;

        /* JADX INFO: compiled from: DCP */
        public static class Proxy implements IAmazonAccountAuthenticator {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.amazon.dcp.sso.IAmazonAccountAuthenticator
            public void callGetCredentialsWebservice(Uri uri, String str, Map map, byte[] bArr, IWebserviceCallback iWebserviceCallback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IAmazonAccountAuthenticator.DESCRIPTOR);
                    if (uri != null) {
                        parcelObtain.writeInt(1);
                        uri.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeString(str);
                    parcelObtain.writeMap(map);
                    parcelObtain.writeByteArray(bArr);
                    parcelObtain.writeStrongInterface(iWebserviceCallback);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return IAmazonAccountAuthenticator.DESCRIPTOR;
            }

            @Override // com.amazon.dcp.sso.IAmazonAccountAuthenticator
            public void invalidateAuthToken(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IAmazonAccountAuthenticator.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.amazon.dcp.sso.IAmazonAccountAuthenticator
            public void invalidateAuthTokenByTokenType(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IAmazonAccountAuthenticator.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.amazon.dcp.sso.IAmazonAccountAuthenticator
            public String peekAuthToken(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IAmazonAccountAuthenticator.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.amazon.dcp.sso.IAmazonAccountAuthenticator
            public void storeToken(String str, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IAmazonAccountAuthenticator.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IAmazonAccountAuthenticator.DESCRIPTOR);
        }

        public static IAmazonAccountAuthenticator asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IAmazonAccountAuthenticator.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IAmazonAccountAuthenticator)) ? new Proxy(iBinder) : (IAmazonAccountAuthenticator) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
            if (i2 >= 1 && i2 <= 16777215) {
                parcel.enforceInterface(IAmazonAccountAuthenticator.DESCRIPTOR);
            }
            if (i2 == 1598968902) {
                parcel2.writeString(IAmazonAccountAuthenticator.DESCRIPTOR);
                return true;
            }
            if (i2 == 1) {
                callGetCredentialsWebservice((Uri) (parcel.readInt() != 0 ? Uri.CREATOR.createFromParcel(parcel) : null), parcel.readString(), parcel.readHashMap(getClass().getClassLoader()), parcel.createByteArray(), IWebserviceCallback.Stub.asInterface(parcel.readStrongBinder()));
                parcel2.writeNoException();
            } else if (i2 == 2) {
                storeToken(parcel.readString(), parcel.readString());
                parcel2.writeNoException();
            } else if (i2 == 3) {
                String strPeekAuthToken = peekAuthToken(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeString(strPeekAuthToken);
            } else if (i2 == 4) {
                invalidateAuthToken(parcel.readString());
                parcel2.writeNoException();
            } else {
                if (i2 != 5) {
                    return super.onTransact(i2, parcel, parcel2, i3);
                }
                invalidateAuthTokenByTokenType(parcel.readString());
                parcel2.writeNoException();
            }
            return true;
        }
    }

    void callGetCredentialsWebservice(Uri uri, String str, Map map, byte[] bArr, IWebserviceCallback iWebserviceCallback) throws RemoteException;

    void invalidateAuthToken(String str) throws RemoteException;

    void invalidateAuthTokenByTokenType(String str) throws RemoteException;

    String peekAuthToken(String str) throws RemoteException;

    void storeToken(String str, String str2) throws RemoteException;
}
