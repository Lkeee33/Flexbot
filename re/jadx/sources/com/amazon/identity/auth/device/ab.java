package com.amazon.identity.auth.device;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.amazon.identity.auth.device.age.AgeClassificationLogic;
import com.amazon.identity.auth.device.api.Callback;
import com.amazon.identity.auth.device.api.MAPAgeClassificationManager;
import com.amazon.identity.auth.device.api.MAPError;
import com.amazon.identity.auth.device.api.MAPErrorCallbackHelper;
import com.amazon.identity.auth.device.api.MAPFuture;
import com.amazon.identity.auth.device.api.MAPRegulationConfig;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class ab implements bb {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static ab f1021c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f1022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final cb f1023b;

    private ab(Context context) {
        this.f1022a = context;
        this.f1023b = cb.a(context);
    }

    public static Bundle a(@NonNull JSONObject jSONObject) throws JSONException {
        Bundle bundle = new Bundle();
        bundle.putBoolean(MAPRegulationConfig.KEY_IS_AGE_VERIFICATION_REQUIRED, jSONObject.getBoolean("isAgeVerificationRequired"));
        JSONArray jSONArray = jSONObject.getJSONArray("ageGates");
        ArrayList<Integer> arrayList = new ArrayList<>();
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            arrayList.add(Integer.valueOf(jSONArray.getInt(i2)));
        }
        bundle.putIntegerArrayList(MAPRegulationConfig.KEY_AGE_GATES, arrayList);
        JSONArray jSONArray2 = jSONObject.getJSONArray("ageClassification");
        ArrayList<String> arrayList2 = new ArrayList<>();
        for (int i3 = 0; i3 < jSONArray2.length(); i3++) {
            arrayList2.add(jSONArray2.getString(i3));
        }
        bundle.putStringArrayList(MAPRegulationConfig.KEY_AGE_CLASSIFICATIONS, arrayList2);
        JSONArray jSONArray3 = jSONObject.getJSONArray("obligations");
        ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>();
        for (int i4 = 0; i4 < jSONArray3.length(); i4++) {
            JSONObject jSONObject2 = jSONArray3.getJSONObject(i4);
            arrayList3.add(new MAPRegulationConfig.PrivacyObligation(jSONObject2.getBoolean("applicable"), jSONObject2.getString("privacyScope")));
        }
        bundle.putParcelableArrayList(MAPRegulationConfig.KEY_OBLIGATIONS, arrayList3);
        return bundle;
    }

    public static synchronized void a(Context context) {
        f1021c = new ab(context);
    }

    public static synchronized ab b(Context context) {
        try {
            if (f1021c == null) {
                f1021c = new ab(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f1021c;
    }

    @Override // com.amazon.identity.auth.device.bb
    public final Bundle a() {
        JSONObject jSONObjectA = this.f1023b.a();
        if (jSONObjectA == null) {
            return null;
        }
        try {
            return a(jSONObjectA);
        } catch (JSONException e2) {
            o7.a("RegulaionLogic", "Encountered JSON parsing exception getting privacy regulations from cache", e2);
            return null;
        }
    }

    @Override // com.amazon.identity.auth.device.bb
    public final MAPFuture<Bundle> a(Callback callback) {
        String str;
        Bundle bundleA;
        x2 x2Var = new x2(callback);
        try {
            Context context = this.f1022a;
            int i2 = ca.f1411o;
            try {
                str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            } catch (PackageManager.NameNotFoundException e2) {
                o7.a("PlatformUtils", "Impossible to reach here", e2);
                str = null;
            }
            String strB = this.f1023b.b();
            o7.b("RegulaionLogic");
            if (this.f1023b.e().booleanValue() && TextUtils.equals(str, strB) && (bundleA = a()) != null) {
                x2Var.onSuccess(bundleA);
            } else {
                pc.a(new za(this, x2Var, str));
            }
            return x2Var;
        } catch (Exception e3) {
            o7.a("RegulaionLogic", "Unexpected error when getting privacy regulations", e3);
            x2Var.onError(MAPErrorCallbackHelper.getErrorBundle(MAPError.CommonError.INTERNAL_ERROR, "Unexpected error when getting privacy regulations"));
            return x2Var;
        }
    }

    public final void a(Bundle bundle) {
        ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList(MAPRegulationConfig.KEY_AGE_GATES);
        ArrayList<String> stringArrayList = bundle.getStringArrayList(MAPRegulationConfig.KEY_AGE_CLASSIFICATIONS);
        ArrayList arrayList = new ArrayList();
        if (integerArrayList == null || stringArrayList == null) {
            return;
        }
        for (int i2 = 0; i2 < stringArrayList.size(); i2++) {
            arrayList.add(MAPAgeClassificationManager.AgeClassification.valueOf(stringArrayList.get(i2)));
        }
        AgeClassificationLogic.b(this.f1022a).a(arrayList, integerArrayList);
    }

    public final void a(x2 x2Var, String str) {
        wc wcVarA = wc.a("MAPRegulationConfig:performPandaCallOnBackgroundThread");
        try {
            try {
                m8.a aVarC = b().c(wcVarA);
                JSONObject jSONObject = aVarC.f2093a;
                if (jSONObject != null && aVarC.f2096d == null) {
                    JSONObject jSONObject2 = jSONObject.getJSONObject("PrivacyRegulations");
                    this.f1023b.a(jSONObject2);
                    Bundle bundleA = a(jSONObject2);
                    a(bundleA);
                    this.f1023b.a(str);
                    x2Var.onSuccess(bundleA);
                    return;
                }
                Bundle bundleA2 = a();
                if (bundleA2 == null) {
                    x2Var.onError(MAPErrorCallbackHelper.getErrorBundle(MAPError.CommonError.INVALID_RESPONSE, "Got error from Panda and local cache is empty."));
                } else {
                    o7.d("RegulaionLogic", "Privacy Regulations Panda call failed, but we can return a cached response");
                    x2Var.onSuccess(bundleA2);
                }
            } catch (JSONException unused) {
                x2Var.onError(MAPErrorCallbackHelper.getErrorBundle(MAPError.CommonError.PARSE_ERROR, "Error while parsing JSON object from Panda response"));
            } catch (Exception unused2) {
                x2Var.onError(MAPErrorCallbackHelper.getErrorBundle(MAPError.CommonError.INTERNAL_ERROR, "Unexpected error when calling Panda"));
            }
        } finally {
            wcVarA.a();
        }
    }

    public final w8 b() {
        com.amazon.identity.auth.accounts.e eVarB = com.amazon.identity.auth.accounts.e.b(this.f1022a);
        Context context = this.f1022a;
        return new w8(context, eVarB.b(context.getPackageName()));
    }
}
