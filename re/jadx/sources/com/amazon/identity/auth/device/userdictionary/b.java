package com.amazon.identity.auth.device.userdictionary;

import android.content.Context;
import com.amazon.identity.auth.device.cd;
import com.amazon.identity.auth.device.ub;
import java.util.LinkedList;
import org.json.JSONException;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class b implements cd {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static b f2859b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f2860a;

    private b(Context context) {
        this.f2860a = new a(ub.a(context));
    }

    public static synchronized b a(Context context) {
        try {
            if (f2859b == null) {
                f2859b = new b(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f2859b;
    }

    public final LinkedList a() throws JSONException {
        return this.f2860a.b().a();
    }

    public final void a(String str) throws UserDictionaryHelper.UserDictionaryInvalidUserLoginException {
        this.f2860a.b(str);
    }
}
