package com.amazon.dcp.sso;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes23.dex */
public interface ISessionUserChanger extends IInterface {
    public static final String DESCRIPTOR = "com.amazon.dcp.sso.ISessionUserChanger";

    /* JADX INFO: compiled from: DCP */
    public static abstract class Stub extends Binder implements ISessionUserChanger {
        static final int TRANSACTION_addSessionUserDirectedIds = 4;
        static final int TRANSACTION_addSessionUsers = 1;
        static final int TRANSACTION_changeSessionUserDirectedIds = 6;
        static final int TRANSACTION_changeSessionUsers = 3;
        static final int TRANSACTION_removeSessionUserDirectedIds = 5;
        static final int TRANSACTION_removeSessionUsers = 2;

        /* JADX INFO: compiled from: DCP */
        public static class Proxy implements ISessionUserChanger {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // com.amazon.dcp.sso.ISessionUserChanger
            public String[] addSessionUserDirectedIds(String[] strArr) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISessionUserChanger.DESCRIPTOR);
                    parcelObtain.writeStringArray(strArr);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.createStringArray();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.amazon.dcp.sso.ISessionUserChanger
            public ParcelableAccount[] addSessionUsers(ParcelableAccount[] parcelableAccountArr) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISessionUserChanger.DESCRIPTOR);
                    parcelObtain.writeTypedArray(parcelableAccountArr, 0);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (ParcelableAccount[]) parcelObtain2.createTypedArray(ParcelableAccount.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.amazon.dcp.sso.ISessionUserChanger
            public String[] changeSessionUserDirectedIds(String[] strArr) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISessionUserChanger.DESCRIPTOR);
                    parcelObtain.writeStringArray(strArr);
                    this.mRemote.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.createStringArray();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.amazon.dcp.sso.ISessionUserChanger
            public ParcelableAccount[] changeSessionUsers(ParcelableAccount[] parcelableAccountArr) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISessionUserChanger.DESCRIPTOR);
                    parcelObtain.writeTypedArray(parcelableAccountArr, 0);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (ParcelableAccount[]) parcelObtain2.createTypedArray(ParcelableAccount.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return ISessionUserChanger.DESCRIPTOR;
            }

            @Override // com.amazon.dcp.sso.ISessionUserChanger
            public String[] removeSessionUserDirectedIds(String[] strArr) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISessionUserChanger.DESCRIPTOR);
                    parcelObtain.writeStringArray(strArr);
                    this.mRemote.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.createStringArray();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.amazon.dcp.sso.ISessionUserChanger
            public ParcelableAccount[] removeSessionUsers(ParcelableAccount[] parcelableAccountArr) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISessionUserChanger.DESCRIPTOR);
                    parcelObtain.writeTypedArray(parcelableAccountArr, 0);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (ParcelableAccount[]) parcelObtain2.createTypedArray(ParcelableAccount.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, ISessionUserChanger.DESCRIPTOR);
        }

        public static ISessionUserChanger asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(ISessionUserChanger.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ISessionUserChanger)) ? new Proxy(iBinder) : (ISessionUserChanger) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
            if (i2 >= 1 && i2 <= 16777215) {
                parcel.enforceInterface(ISessionUserChanger.DESCRIPTOR);
            }
            if (i2 == 1598968902) {
                parcel2.writeString(ISessionUserChanger.DESCRIPTOR);
                return true;
            }
            switch (i2) {
                case 1:
                    ParcelableAccount[] parcelableAccountArrAddSessionUsers = addSessionUsers((ParcelableAccount[]) parcel.createTypedArray(ParcelableAccount.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeTypedArray(parcelableAccountArrAddSessionUsers, 1);
                    return true;
                case 2:
                    ParcelableAccount[] parcelableAccountArrRemoveSessionUsers = removeSessionUsers((ParcelableAccount[]) parcel.createTypedArray(ParcelableAccount.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeTypedArray(parcelableAccountArrRemoveSessionUsers, 1);
                    return true;
                case 3:
                    ParcelableAccount[] parcelableAccountArrChangeSessionUsers = changeSessionUsers((ParcelableAccount[]) parcel.createTypedArray(ParcelableAccount.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeTypedArray(parcelableAccountArrChangeSessionUsers, 1);
                    return true;
                case 4:
                    String[] strArrAddSessionUserDirectedIds = addSessionUserDirectedIds(parcel.createStringArray());
                    parcel2.writeNoException();
                    parcel2.writeStringArray(strArrAddSessionUserDirectedIds);
                    return true;
                case 5:
                    String[] strArrRemoveSessionUserDirectedIds = removeSessionUserDirectedIds(parcel.createStringArray());
                    parcel2.writeNoException();
                    parcel2.writeStringArray(strArrRemoveSessionUserDirectedIds);
                    return true;
                case 6:
                    String[] strArrChangeSessionUserDirectedIds = changeSessionUserDirectedIds(parcel.createStringArray());
                    parcel2.writeNoException();
                    parcel2.writeStringArray(strArrChangeSessionUserDirectedIds);
                    return true;
                default:
                    return super.onTransact(i2, parcel, parcel2, i3);
            }
        }
    }

    String[] addSessionUserDirectedIds(String[] strArr) throws RemoteException;

    ParcelableAccount[] addSessionUsers(ParcelableAccount[] parcelableAccountArr) throws RemoteException;

    String[] changeSessionUserDirectedIds(String[] strArr) throws RemoteException;

    ParcelableAccount[] changeSessionUsers(ParcelableAccount[] parcelableAccountArr) throws RemoteException;

    String[] removeSessionUserDirectedIds(String[] strArr) throws RemoteException;

    ParcelableAccount[] removeSessionUsers(ParcelableAccount[] parcelableAccountArr) throws RemoteException;
}
