package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.collection.ArrayMap;
import androidx.collection.ArraySet;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.signin.SignInOptions;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.1.0 */
/* JADX INFO: loaded from: classes8.dex */
@VisibleForTesting
public final class ClientSettings {
    public final Account zaa;
    public final Set zab;
    public final Set zac;
    public final Map zad;
    public final String zag;
    public final String zah;
    public final SignInOptions zai;
    public Integer zaj;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.1.0 */
    public static final class Builder {
        public Account zaa;
        public ArraySet zab;
        public String zac;
        public String zad;
        public final SignInOptions zae = SignInOptions.zaa;
    }

    public ClientSettings(Account account, @NonNull Set set, @NonNull ArrayMap arrayMap, @NonNull String str, @NonNull String str2, SignInOptions signInOptions) {
        this.zaa = account;
        Set setUnmodifiableSet = set == null ? Collections.EMPTY_SET : Collections.unmodifiableSet(set);
        this.zab = setUnmodifiableSet;
        Map map = arrayMap == null ? Collections.EMPTY_MAP : arrayMap;
        this.zad = map;
        this.zag = str;
        this.zah = str2;
        this.zai = signInOptions == null ? SignInOptions.zaa : signInOptions;
        HashSet hashSet = new HashSet(setUnmodifiableSet);
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((zab) it.next()).getClass();
            hashSet.addAll(null);
        }
        this.zac = Collections.unmodifiableSet(hashSet);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    public static ClientSettings createDefault(@NonNull Context context) {
        HashSet hashSet = new HashSet();
        new HashSet();
        ArrayMap arrayMap = new ArrayMap();
        ArrayMap arrayMap2 = new ArrayMap();
        GoogleApiAvailability.getInstance();
        Api.ClientKey clientKey = com.google.android.gms.signin.zad.zaa;
        new ArrayList();
        new ArrayList();
        context.getMainLooper();
        String packageName = context.getPackageName();
        String name = context.getClass().getName();
        SignInOptions signInOptions = SignInOptions.zaa;
        Api api = com.google.android.gms.signin.zad.zag;
        if (arrayMap2.containsKey(api)) {
            signInOptions = (SignInOptions) arrayMap2.get(api);
        }
        return new ClientSettings(null, hashSet, arrayMap, packageName, name, signInOptions);
    }
}
