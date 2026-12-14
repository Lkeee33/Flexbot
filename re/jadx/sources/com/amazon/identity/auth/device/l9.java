package com.amazon.identity.auth.device;

import android.os.Bundle;
import android.os.Parcel;
import android.util.Base64;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
@Deprecated
public final class l9 {
    public static Serializable a(String str) {
        Parcel parcelObtain = null;
        if (str == null) {
            return null;
        }
        byte[] bArrDecode = Base64.decode(str, 0);
        if (bArrDecode != null) {
            parcelObtain = Parcel.obtain();
            parcelObtain.unmarshall(bArrDecode, 0, bArrDecode.length);
            parcelObtain.setDataPosition(0);
        }
        try {
            return parcelObtain.readSerializable();
        } finally {
            parcelObtain.recycle();
        }
    }

    public static String a(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeBundle(bundle);
            return Base64.encodeToString(parcelObtain.marshall(), 0);
        } finally {
            parcelObtain.recycle();
        }
    }

    public static String a(Collection<Map<String, String>> collection) {
        if (collection == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            ArrayList arrayList = new ArrayList();
            Iterator<Map<String, String>> it = collection.iterator();
            while (it.hasNext()) {
                arrayList.add(new HashMap(it.next()));
            }
            parcelObtain.writeSerializable(arrayList);
            return Base64.encodeToString(parcelObtain.marshall(), 0);
        } finally {
            parcelObtain.recycle();
        }
    }

    public static Bundle b(String str) {
        Parcel parcelObtain;
        if (str == null) {
            return null;
        }
        try {
            byte[] bArrDecode = Base64.decode(str, 0);
            if (bArrDecode == null) {
                parcelObtain = null;
            } else {
                parcelObtain = Parcel.obtain();
                parcelObtain.unmarshall(bArrDecode, 0, bArrDecode.length);
                parcelObtain.setDataPosition(0);
            }
            if (parcelObtain == null) {
                return null;
            }
            try {
                return parcelObtain.readBundle();
            } finally {
                parcelObtain.recycle();
            }
        } catch (Exception e2) {
            o7.b("ParcelUtils", "Failed to deserialize parcel", e2);
            return null;
        }
    }

    public static Collection<Map<String, String>> c(String str) {
        Parcel parcelObtain;
        if (str == null) {
            return null;
        }
        byte[] bArrDecode = Base64.decode(str, 0);
        if (bArrDecode == null) {
            parcelObtain = null;
        } else {
            parcelObtain = Parcel.obtain();
            parcelObtain.unmarshall(bArrDecode, 0, bArrDecode.length);
            parcelObtain.setDataPosition(0);
        }
        if (parcelObtain == null) {
            return null;
        }
        try {
            return (Collection) parcelObtain.readSerializable();
        } finally {
            parcelObtain.recycle();
        }
    }
}
