package com.amazon.dcp.sso;

import android.net.Uri;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import java.util.Map;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes23.dex */
public interface IRequestAuthenticationMethod extends IInterface {
    public static final String DESCRIPTOR = "com.amazon.dcp.sso.IRequestAuthenticationMethod";

    /* JADX INFO: compiled from: DCP */
    public static abstract class Stub extends Binder implements IRequestAuthenticationMethod {
        static final int TRANSACTION_getAdpToken = 3;
        static final int TRANSACTION_getAdpTokenByDirectedId = 6;
        static final int TRANSACTION_getAuthenticationParametersForRequest = 1;
        static final int TRANSACTION_getAuthenticationParametersForRequestByDirectedId = 4;
        static final int TRANSACTION_signCorpus = 2;
        static final int TRANSACTION_signCorpusByDirectedId = 5;

        /* JADX INFO: compiled from: DCP */
        public static class Proxy implements IRequestAuthenticationMethod {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.amazon.dcp.sso.IRequestAuthenticationMethod
            public String getAdpToken(String str, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IRequestAuthenticationMethod.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.amazon.dcp.sso.IRequestAuthenticationMethod
            public String getAdpTokenByDirectedId(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IRequestAuthenticationMethod.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.amazon.dcp.sso.IRequestAuthenticationMethod
            public ReturnValueOrError getAuthenticationParametersForRequest(String str, String str2, String str3, Uri uri, String str4, Map map, byte[] bArr) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IRequestAuthenticationMethod.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    a.a(parcelObtain, uri, 0);
                    parcelObtain.writeString(str4);
                    parcelObtain.writeMap(map);
                    parcelObtain.writeByteArray(bArr);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? ReturnValueOrError.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.amazon.dcp.sso.IRequestAuthenticationMethod
            public ReturnValueOrError getAuthenticationParametersForRequestByDirectedId(String str, String str2, Uri uri, String str3, Map map, byte[] bArr) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IRequestAuthenticationMethod.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    a.a(parcelObtain, uri, 0);
                    parcelObtain.writeString(str3);
                    parcelObtain.writeMap(map);
                    parcelObtain.writeByteArray(bArr);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? ReturnValueOrError.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return IRequestAuthenticationMethod.DESCRIPTOR;
            }

            @Override // com.amazon.dcp.sso.IRequestAuthenticationMethod
            public ReturnValueOrError signCorpus(String str, String str2, String str3, byte[] bArr) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IRequestAuthenticationMethod.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    parcelObtain.writeByteArray(bArr);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? ReturnValueOrError.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.amazon.dcp.sso.IRequestAuthenticationMethod
            public ReturnValueOrError signCorpusByDirectedId(String str, String str2, byte[] bArr) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IRequestAuthenticationMethod.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeByteArray(bArr);
                    this.mRemote.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? ReturnValueOrError.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IRequestAuthenticationMethod.DESCRIPTOR);
        }

        public static IRequestAuthenticationMethod asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IRequestAuthenticationMethod.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IRequestAuthenticationMethod)) ? new Proxy(iBinder) : (IRequestAuthenticationMethod) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
            if (i2 >= 1 && i2 <= 16777215) {
                parcel.enforceInterface(IRequestAuthenticationMethod.DESCRIPTOR);
            }
            if (i2 == 1598968902) {
                parcel2.writeString(IRequestAuthenticationMethod.DESCRIPTOR);
                return true;
            }
            switch (i2) {
                case 1:
                    ReturnValueOrError authenticationParametersForRequest = getAuthenticationParametersForRequest(parcel.readString(), parcel.readString(), parcel.readString(), (Uri) (parcel.readInt() != 0 ? Uri.CREATOR.createFromParcel(parcel) : null), parcel.readString(), parcel.readHashMap(getClass().getClassLoader()), parcel.createByteArray());
                    parcel2.writeNoException();
                    a.a(parcel2, authenticationParametersForRequest, 1);
                    return true;
                case 2:
                    ReturnValueOrError returnValueOrErrorSignCorpus = signCorpus(parcel.readString(), parcel.readString(), parcel.readString(), parcel.createByteArray());
                    parcel2.writeNoException();
                    a.a(parcel2, returnValueOrErrorSignCorpus, 1);
                    return true;
                case 3:
                    String adpToken = getAdpToken(parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeString(adpToken);
                    return true;
                case 4:
                    ReturnValueOrError authenticationParametersForRequestByDirectedId = getAuthenticationParametersForRequestByDirectedId(parcel.readString(), parcel.readString(), (Uri) (parcel.readInt() != 0 ? Uri.CREATOR.createFromParcel(parcel) : null), parcel.readString(), parcel.readHashMap(getClass().getClassLoader()), parcel.createByteArray());
                    parcel2.writeNoException();
                    a.a(parcel2, authenticationParametersForRequestByDirectedId, 1);
                    return true;
                case 5:
                    ReturnValueOrError returnValueOrErrorSignCorpusByDirectedId = signCorpusByDirectedId(parcel.readString(), parcel.readString(), parcel.createByteArray());
                    parcel2.writeNoException();
                    a.a(parcel2, returnValueOrErrorSignCorpusByDirectedId, 1);
                    return true;
                case 6:
                    String adpTokenByDirectedId = getAdpTokenByDirectedId(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeString(adpTokenByDirectedId);
                    return true;
                default:
                    return super.onTransact(i2, parcel, parcel2, i3);
            }
        }
    }

    /* JADX INFO: compiled from: DCP */
    public static class a {
        public static void a(Parcel parcel, Parcelable parcelable, int i2) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcelable.writeToParcel(parcel, i2);
            }
        }
    }

    String getAdpToken(String str, String str2) throws RemoteException;

    String getAdpTokenByDirectedId(String str) throws RemoteException;

    ReturnValueOrError getAuthenticationParametersForRequest(String str, String str2, String str3, Uri uri, String str4, Map map, byte[] bArr) throws RemoteException;

    ReturnValueOrError getAuthenticationParametersForRequestByDirectedId(String str, String str2, Uri uri, String str3, Map map, byte[] bArr) throws RemoteException;

    ReturnValueOrError signCorpus(String str, String str2, String str3, byte[] bArr) throws RemoteException;

    ReturnValueOrError signCorpusByDirectedId(String str, String str2, byte[] bArr) throws RemoteException;
}
