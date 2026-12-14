package com.amazon.identity.auth.device.bootstrapSSO;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public interface IBootstrapSSOService extends IInterface {
    public static final String DESCRIPTOR = "com.amazon.identity.auth.device.bootstrapSSO.IBootstrapSSOService";

    /* JADX INFO: compiled from: DCP */
    public static abstract class Stub extends Binder implements IBootstrapSSOService {
        static final int TRANSACTION_bootstrapForPackage = 1;

        /* JADX INFO: compiled from: DCP */
        public static class Proxy implements IBootstrapSSOService {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.amazon.identity.auth.device.bootstrapSSO.IBootstrapSSOService
            public Bundle bootstrapForPackage(Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBootstrapSSOService.DESCRIPTOR);
                    if (bundle != null) {
                        parcelObtain.writeInt(1);
                        bundle.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (Bundle) (parcelObtain2.readInt() != 0 ? Bundle.CREATOR.createFromParcel(parcelObtain2) : null);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return IBootstrapSSOService.DESCRIPTOR;
            }
        }

        public Stub() {
            attachInterface(this, IBootstrapSSOService.DESCRIPTOR);
        }

        public static IBootstrapSSOService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IBootstrapSSOService.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IBootstrapSSOService)) ? new Proxy(iBinder) : (IBootstrapSSOService) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
            if (i2 >= 1 && i2 <= 16777215) {
                parcel.enforceInterface(IBootstrapSSOService.DESCRIPTOR);
            }
            if (i2 == 1598968902) {
                parcel2.writeString(IBootstrapSSOService.DESCRIPTOR);
                return true;
            }
            if (i2 != 1) {
                return super.onTransact(i2, parcel, parcel2, i3);
            }
            Bundle bundleBootstrapForPackage = bootstrapForPackage((Bundle) (parcel.readInt() != 0 ? Bundle.CREATOR.createFromParcel(parcel) : null));
            parcel2.writeNoException();
            if (bundleBootstrapForPackage != null) {
                parcel2.writeInt(1);
                bundleBootstrapForPackage.writeToParcel(parcel2, 1);
            } else {
                parcel2.writeInt(0);
            }
            return true;
        }
    }

    Bundle bootstrapForPackage(Bundle bundle) throws RemoteException;
}
