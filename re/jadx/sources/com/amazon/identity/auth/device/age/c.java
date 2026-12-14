package com.amazon.identity.auth.device.age;

import android.content.Context;
import android.text.TextUtils;
import androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticOutline0;
import androidx.annotation.NonNull;
import com.amazon.identity.auth.device.api.MAPAgeClassificationManager;
import com.amazon.identity.auth.device.o7;
import com.amazon.identity.auth.device.y6;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ConcurrentHashMap f1121b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f1122c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y6 f1123a;

    public c(Context context) {
        this.f1123a = y6.b(context, "age_classification_storage");
    }

    public final MAPAgeClassificationManager.AgeClassification a(@NonNull String str) throws AgeClassificationExceptions$AgeClassificationStorageIllegalArgumentException {
        MAPAgeClassificationManager.AgeClassification ageClassificationValueOf;
        if (TextUtils.isEmpty(str)) {
            o7.a("AgeClassificationStorage", "KeyId is empty");
            throw new AgeClassificationExceptions$AgeClassificationStorageIllegalArgumentException();
        }
        String strB = b(str);
        if (TextUtils.isEmpty(strB)) {
            return null;
        }
        try {
            ageClassificationValueOf = MAPAgeClassificationManager.AgeClassification.valueOf(strB);
        } catch (RuntimeException e2) {
            StringBuilder sbM = ActivityResultRegistry$$ExternalSyntheticOutline0.m("Unknown age classification value: ", strB, ", error: ");
            sbM.append(e2.getMessage());
            o7.b("AgeClassificationStorage", sbM.toString(), "UnknownAgeClassification");
            ageClassificationValueOf = null;
        }
        if (ageClassificationValueOf != null) {
            return ageClassificationValueOf;
        }
        return null;
    }

    public final void a(String str, String str2) {
        o7.b("AgeClassificationStorage");
        synchronized (f1122c) {
            try {
                if (!TextUtils.isEmpty(str2)) {
                    f1121b.put(str, str2);
                    this.f1123a.a(str, str2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String b(String str) {
        synchronized (f1122c) {
            try {
                ConcurrentHashMap concurrentHashMap = f1121b;
                Object obj = concurrentHashMap.get(str);
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strD = this.f1123a.d(str);
                if (TextUtils.isEmpty(strD)) {
                    return null;
                }
                concurrentHashMap.put(str, strD);
                return strD;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(String str) {
        synchronized (f1122c) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    for (String str2 : this.f1123a.b().keySet()) {
                        if (str2.startsWith(str)) {
                            d(str2);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d(String str) {
        synchronized (f1122c) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    f1121b.remove(str);
                    this.f1123a.e(str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
