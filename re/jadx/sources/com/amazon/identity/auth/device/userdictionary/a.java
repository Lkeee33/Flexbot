package com.amazon.identity.auth.device.userdictionary;

import android.text.TextUtils;
import android.util.Base64;
import com.amazon.identity.auth.device.o7;
import com.amazon.identity.auth.device.p3;
import com.amazon.identity.auth.device.storage.f;
import com.amazon.identity.auth.device.ub;
import java.util.Collection;
import java.util.LinkedList;
import javax.crypto.BadPaddingException;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f2854c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f2855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.amazon.identity.auth.device.storage.a f2856b;

    /* JADX INFO: renamed from: com.amazon.identity.auth.device.userdictionary.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DCP */
    public class C0215a extends com.amazon.identity.auth.device.storage.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ub f2857a;

        public C0215a(ub ubVar) {
            this.f2857a = ubVar;
        }

        @Override // com.amazon.identity.auth.device.storage.a
        public final byte[] b() {
            String strB = p3.b(this.f2857a).b();
            if (strB != null) {
                return Base64.decode(strB, 0);
            }
            o7.a("UserDictionaryContents", "Could not generate a MAP only encryption key. Aborting.");
            return null;
        }
    }

    /* JADX INFO: compiled from: DCP */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private LinkedList<String> f2858a = new LinkedList<>();

        public b() {
        }

        public b(JSONArray jSONArray) throws JSONException {
            int length = 5 >= jSONArray.length() ? jSONArray.length() : 5;
            for (int i2 = 0; i2 < length; i2++) {
                this.f2858a.add(jSONArray.getString(i2));
            }
        }

        public final LinkedList a() {
            return this.f2858a;
        }

        public final void a(String str) {
            this.f2858a.remove(str);
            if (this.f2858a.size() >= 5) {
                this.f2858a.removeLast();
            }
            this.f2858a.addFirst(str);
        }
    }

    public a(ub ubVar) {
        this.f2855a = ubVar.a();
        this.f2856b = new C0215a(ubVar);
    }

    private JSONArray a(String str) throws JSONException {
        String strA;
        try {
            strA = this.f2856b.a(str);
        } catch (BadPaddingException unused) {
            o7.a("UserDictionaryContents", "Cannot get encrypted data due to BadPaddingException");
            strA = null;
        }
        if (TextUtils.isEmpty(strA)) {
            return new JSONArray();
        }
        o7.b("UserDictionaryContents");
        return new JSONArray(strA);
    }

    public final void a() {
        o7.b("UserDictionaryContents");
        synchronized (f2854c) {
            this.f2855a.c("user_dictionary", "user_dictionary_content", null);
        }
    }

    public final b b() {
        b bVar;
        String strC = this.f2855a.c("user_dictionary", "user_dictionary_content");
        try {
            synchronized (f2854c) {
                bVar = new b(a(strC));
            }
            return bVar;
        } catch (Exception unused) {
            a();
            return new b();
        }
    }

    public final void b(String str) throws UserDictionaryHelper.UserDictionaryInvalidUserLoginException {
        if (TextUtils.isEmpty(str)) {
            o7.a("UserDictionaryContents", "Empty username");
            throw new UserDictionaryHelper.UserDictionaryInvalidUserLoginException("Try to write an empty username");
        }
        if (str.length() > 64) {
            o7.a("UserDictionaryContents", "username exceeds the size limit 64");
            throw new UserDictionaryHelper.UserDictionaryInvalidUserLoginException("Username exceeds size limit 64");
        }
        synchronized (f2854c) {
            b bVarB = b();
            bVarB.a(str);
            this.f2855a.c("user_dictionary", "user_dictionary_content", this.f2856b.b(new JSONArray((Collection<?>) bVarB.a()).toString()));
        }
    }
}
