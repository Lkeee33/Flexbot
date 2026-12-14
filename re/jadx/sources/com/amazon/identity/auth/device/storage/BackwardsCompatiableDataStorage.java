package com.amazon.identity.auth.device.storage;

import android.accounts.Account;
import android.text.TextUtils;
import android.util.Base64;
import com.amazon.identity.auth.device.api.MAPAccountManager;
import com.amazon.identity.auth.device.d4;
import com.amazon.identity.auth.device.da;
import com.amazon.identity.auth.device.framework.crypto.AESCipher;
import com.amazon.identity.auth.device.hc;
import com.amazon.identity.auth.device.o2;
import com.amazon.identity.auth.device.o7;
import com.amazon.identity.auth.device.t7;
import com.amazon.identity.auth.device.ub;
import com.amazon.identity.auth.device.utils.AccountConstants;
import com.amazon.identity.auth.device.v;
import com.amazon.identity.auth.device.y;
import com.amazon.identity.auth.device.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import javax.crypto.BadPaddingException;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class BackwardsCompatiableDataStorage extends f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static AtomicInteger f2409e = new AtomicInteger(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f2410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final da f2411b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.amazon.identity.auth.device.storage.a f2412c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f2413d;

    /* JADX INFO: compiled from: DCP */
    public static class BackwardsCompatibleDataStorageException extends Exception implements v.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final int f2414a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final String f2415b;
        private v mAccountRecoverContext;

        static {
            MAPAccountManager.RegistrationError registrationError = MAPAccountManager.RegistrationError.INTERNAL_ERROR;
            f2414a = registrationError.value();
            f2415b = registrationError.getName();
        }

        public BackwardsCompatibleDataStorageException(v vVar) {
            super(f2415b);
            this.mAccountRecoverContext = vVar;
        }

        @Override // com.amazon.identity.auth.device.v.a
        public final v a() {
            return this.mAccountRecoverContext;
        }

        public final int b() {
            return f2414a;
        }

        public final String c() {
            return super.getMessage();
        }
    }

    /* JADX INFO: compiled from: DCP */
    public class a extends com.amazon.identity.auth.device.storage.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f2416a;

        public a(String str) {
            this.f2416a = str;
        }

        @Override // com.amazon.identity.auth.device.storage.a
        public final byte[] b() {
            return Base64.decode(this.f2416a, 0);
        }
    }

    public BackwardsCompatiableDataStorage(f fVar, da daVar, d4 d4Var) {
        this.f2410a = fVar;
        this.f2411b = daVar;
        this.f2412c = d4Var;
        this.f2413d = g();
    }

    public BackwardsCompatiableDataStorage(ub ubVar) {
        this(ubVar, ubVar.a());
    }

    public BackwardsCompatiableDataStorage(ub ubVar, f fVar) {
        this(fVar, (da) ubVar.getSystemService("sso_platform"), new d4(ubVar));
    }

    private z a(z zVar, com.amazon.identity.auth.device.storage.a aVar) {
        HashMap map = new HashMap(zVar.c());
        HashMap map2 = new HashMap();
        for (Map.Entry<String, String> entry : zVar.b().entrySet()) {
            String key = entry.getKey();
            if (o2.a(key) || o2.b(key)) {
                map.put(entry.getKey(), entry.getValue());
            } else {
                map2.put(entry.getKey(), entry.getValue());
            }
        }
        if (aVar != null) {
            for (Map.Entry entry2 : map.entrySet()) {
                String str = (String) entry2.getKey();
                String strB = (String) entry2.getValue();
                if (o2.b(str)) {
                    strB = aVar.b(strB);
                } else if (o2.a(str)) {
                    strB = this.f2412c.b(strB);
                }
                entry2.setValue(strB);
            }
        }
        return new z(zVar.a(), map, map2, null);
    }

    private String f(String str, String str2, String str3) throws BadPaddingException {
        if (o2.a(str2)) {
            o7.b("BackwardsCompatiableDataStorage");
            String strA = (this.f2411b.n() ? new y(this.f2410a, str) : this.f2412c).a(str3);
            if (strA == null) {
                o7.d("BackwardsCompatiableDataStorage", "Could not decrypt tokens using expected methods.");
            }
            return strA;
        }
        if (o2.b(str2)) {
            o7.b("BackwardsCompatiableDataStorage");
            return new y(this.f2410a, str).a(str3);
        }
        o7.b("BackwardsCompatiableDataStorage");
        return str3;
    }

    public static byte[] f(String str) {
        return Base64.decode(str, 0);
    }

    private boolean g() {
        f fVar = this.f2410a;
        return (fVar instanceof e) || (fVar instanceof k);
    }

    private String h(String str, String str2) throws BackwardsCompatibleDataStorageException {
        o7.b("BackwardsCompatiableDataStorage");
        String strE = this.f2410a.e(str, str2);
        if (TextUtils.isEmpty(strE)) {
            Locale locale = Locale.ENGLISH;
            o7.b("BackwardsCompatiableDataStorage");
            return strE;
        }
        if (this.f2413d) {
            return strE;
        }
        try {
            return f(str, str2, strE);
        } catch (BadPaddingException unused) {
            o7.a("BackwardsCompatiableDataStorage", "BadPaddingException occurs.");
            if (f2409e.getAndIncrement() < 5) {
                f fVar = this.f2410a;
                String str3 = null;
                if (!(fVar instanceof i)) {
                    o7.a("BackwardsCompatiableDataStorage", "DataStorage is not DistributedDataStorage. That db should never be corrupted");
                } else if (o2.a(str2)) {
                    o7.b("BackwardsCompatiableDataStorage", "Trying to recover corrupted key locally for key: " + str2);
                    i iVar = (i) fVar;
                    HashSet hashSetH = iVar.h();
                    ArrayList<com.amazon.identity.auth.device.storage.a> arrayList = new ArrayList();
                    Iterator it = hashSetH.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new c((String) it.next()));
                    }
                    for (com.amazon.identity.auth.device.storage.a aVar : arrayList) {
                        String strEncodeToString = Base64.encodeToString(aVar.b(), 2);
                        try {
                            String strA = aVar.a(strE);
                            if (!TextUtils.isEmpty(strA)) {
                                iVar.c("dcp.only.protected.store", "dcp.only.encrypt.key", strEncodeToString);
                                o7.b("BackwardsCompatiableDataStorage", "Successfully recovered locally!");
                                str3 = strA;
                                break;
                            }
                            continue;
                        } catch (BadPaddingException unused2) {
                            o7.a("BackwardsCompatiableDataStorage", "This key didn't match, retry!");
                        }
                    }
                } else {
                    o7.a("BackwardsCompatiableDataStorage", "Token other than DMS token corrupted. This should never happen.");
                }
                if (!TextUtils.isEmpty(str3)) {
                    o7.b("BackwardsCompatiableDataStorage");
                    synchronized (BackwardsCompatiableDataStorage.class) {
                        f2409e = new AtomicInteger(0);
                        t7.a("map_badpadding_locally_recover_success");
                        return str3;
                    }
                }
                o7.b("BackwardsCompatiableDataStorage", "Failed to recover account in device", "map_badpadding_locally_recover_failure");
            } else {
                o7.a("BackwardsCompatiableDataStorage", "Exceed local recovery retry upper-bound. Going to return account recovery bundle.");
            }
            throw new BackwardsCompatibleDataStorageException(v.a().a(str).b("BackwardsCompatiableDataStorage:BadPaddingException"));
        }
    }

    @Override // com.amazon.identity.auth.device.storage.f
    public final Set<String> a() {
        return this.f2410a.a();
    }

    @Override // com.amazon.identity.auth.device.storage.f
    public final void a(z zVar) {
        this.f2410a.a(a(zVar, this.f2413d ? null : new y(this.f2410a, zVar.a())));
    }

    @Override // com.amazon.identity.auth.device.storage.f
    public final void a(String str, String str2) {
        if (o2.a(str2) || o2.b(str2)) {
            e(str, str2, null);
        } else {
            this.f2410a.a(str, str2);
        }
    }

    @Override // com.amazon.identity.auth.device.storage.f
    public final boolean a(String str, z zVar, f.a aVar) {
        String strB;
        a aVar2;
        if (this.f2413d) {
            strB = null;
            aVar2 = null;
        } else {
            strB = hc.b(AESCipher.a());
            aVar2 = new a(strB);
        }
        z zVarA = a(zVar, aVar2);
        if (strB != null) {
            zVarA.b(AccountConstants.KEY_TOKEN_ENCRYPT_KEY, strB);
        }
        return this.f2410a.a(str, zVarA, aVar);
    }

    @Override // com.amazon.identity.auth.device.storage.f
    public final boolean a(String str, z zVar, f.a aVar, ArrayList arrayList) {
        return this.f2410a.a(str, zVar, aVar, arrayList);
    }

    @Override // com.amazon.identity.auth.device.storage.f
    public final Account b(String str) {
        return this.f2410a.b(str);
    }

    @Override // com.amazon.identity.auth.device.storage.f
    public final Set<String> b() {
        return this.f2410a.b();
    }

    @Override // com.amazon.identity.auth.device.storage.f
    public final String c() {
        return this.f2410a.c();
    }

    @Override // com.amazon.identity.auth.device.storage.f
    public final String c(String str, String str2) {
        return this.f2410a.c(str, str2);
    }

    @Override // com.amazon.identity.auth.device.storage.f
    public final Set<String> c(String str) {
        return this.f2410a.c(str);
    }

    @Override // com.amazon.identity.auth.device.storage.f
    public final void c(String str, String str2, String str3) {
        this.f2410a.c(str, str2, str3);
    }

    @Override // com.amazon.identity.auth.device.storage.f
    public final String d(String str, String str2) {
        return (o2.a(str2) || o2.b(str2)) ? e(str, str2) : this.f2410a.d(str, str2);
    }

    @Override // com.amazon.identity.auth.device.storage.f
    public final Set<String> d(String str) {
        return this.f2410a.d(str);
    }

    @Override // com.amazon.identity.auth.device.storage.f
    public final void d() {
        this.f2410a.d();
    }

    @Override // com.amazon.identity.auth.device.storage.f
    public final void d(String str, String str2, String str3) {
        if (o2.a(str2) || o2.b(str2)) {
            e(str, str2, str3);
        } else {
            this.f2410a.d(str, str2, str3);
        }
    }

    @Override // com.amazon.identity.auth.device.storage.f
    public final String e(String str, String str2) {
        try {
            return h(str, str2);
        } catch (BackwardsCompatibleDataStorageException e2) {
            o7.a("BackwardsCompatiableDataStorage", "BadPaddingException occurs. Swallow this exception here.", e2);
            return null;
        }
    }

    @Override // com.amazon.identity.auth.device.storage.f
    public final void e() {
        this.f2410a.e();
    }

    @Override // com.amazon.identity.auth.device.storage.f
    public final void e(String str) {
        this.f2410a.e(str);
    }

    @Override // com.amazon.identity.auth.device.storage.f
    public final void e(String str, String str2, String str3) {
        if (this.f2413d) {
            this.f2410a.e(str, str2, str3);
            return;
        }
        y yVar = new y(this.f2410a, str);
        if (o2.b(str2)) {
            str3 = yVar.b(str3);
        } else if (o2.a(str2)) {
            str3 = this.f2412c.b(str3);
        }
        this.f2410a.e(str, str2, str3);
    }

    public final String f(String str, String str2) throws BackwardsCompatibleDataStorageException {
        return (o2.a(str2) || o2.b(str2)) ? h(str, str2) : this.f2410a.d(str, str2);
    }

    @Override // com.amazon.identity.auth.device.storage.f
    public final void f() {
        this.f2410a.f();
    }

    public final String g(String str, String str2) {
        return this.f2410a.e(str, str2);
    }
}
