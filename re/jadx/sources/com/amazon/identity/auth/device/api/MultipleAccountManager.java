package com.amazon.identity.auth.device.api;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.amazon.fireos.sdk.annotations.FireOsSdk;
import com.amazon.identity.auth.device.da;
import com.amazon.identity.auth.device.m1;
import com.amazon.identity.auth.device.n3;
import com.amazon.identity.auth.device.o7;
import com.amazon.identity.auth.device.ub;
import com.amazon.identity.auth.device.utils.AccountConstants;
import com.amazon.identity.auth.device.wc;
import com.amazon.identity.auth.device.y7;
import com.amazon.identity.auth.device.z7;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class MultipleAccountManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y7 f1274a;

    /* JADX INFO: compiled from: DCP */
    public static abstract class AccountMappingType {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f1275a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f1276b;

        public AccountMappingType(String str, String str2) {
            this.f1275a = str;
            this.f1276b = str2;
        }

        @FireOsSdk
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && getClass() == obj.getClass()) {
                AccountMappingType accountMappingType = (AccountMappingType) obj;
                if (TextUtils.equals(this.f1275a, accountMappingType.f1275a) && TextUtils.equals(this.f1276b, accountMappingType.f1276b)) {
                    return true;
                }
            }
            return false;
        }

        public String getAccountMappingType() {
            return this.f1275a;
        }

        public String getAccountMappingValue() {
            return this.f1276b;
        }

        @FireOsSdk
        public int hashCode() {
            String str = this.f1275a;
            int iHashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
            String str2 = this.f1276b;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }
    }

    /* JADX INFO: compiled from: DCP */
    public static class CustomKeyMappingType extends AccountMappingType {
        @FireOsSdk
        public CustomKeyMappingType(String str) {
            super("com.amazon.dcp.sso.property.account.extratokens.custom_keys", str);
        }

        public static boolean isSupportedOnThisPlatform(Context context) {
            return ((da) ub.a(context).getSystemService("sso_platform")).h();
        }
    }

    /* JADX INFO: compiled from: DCP */
    public static class PackageMappingType extends AccountMappingType {
        @FireOsSdk
        public PackageMappingType(String str) {
            super("com.amazon.dcp.sso.property.account.extratokens.account_packages", str);
        }

        @FireOsSdk
        public static PackageMappingType createCurrentPackageMapping(Context context) {
            return new PackageMappingType(context.getPackageName());
        }

        public static boolean isSupportedOnThisPlatform(Context context) {
            return ((da) ub.a(context).getSystemService("sso_platform")).h();
        }
    }

    /* JADX INFO: compiled from: DCP */
    public static class PrimaryUserMappingType extends AccountMappingType {
        @FireOsSdk
        public PrimaryUserMappingType() {
            this(m1.a());
        }

        private PrimaryUserMappingType(int i2) {
            super("com.amazon.dcp.sso.property.account.extratokens.account_profiles", Integer.toString(i2));
        }

        public /* synthetic */ PrimaryUserMappingType(int i2, int i3) {
            this(i2);
        }

        @FireOsSdk
        public static PrimaryUserMappingType createPrimaryMappingForProfile(int i2) {
            return new PrimaryUserMappingType(i2);
        }

        public static boolean isSupportedOnThisPlatform(Context context) {
            return true;
        }
    }

    /* JADX INFO: compiled from: DCP */
    @Deprecated
    public static class ProfileMappingType extends PrimaryUserMappingType {
        public ProfileMappingType(int i2) {
            super(i2, 0);
        }

        public static ProfileMappingType createCurrentProfile(Context context) {
            return new ProfileMappingType(0);
        }

        public static ProfileMappingType createCurrentViewableProfile(Context context) {
            return new ProfileMappingType(0);
        }

        public static boolean isSupportedOnThisPlatform(Context context) {
            o7.a("MultipleAccountManager", "ProfileMappingType is deprecated. Please use PrimaryUserMappingType instead");
            return false;
        }
    }

    /* JADX INFO: compiled from: DCP */
    public static class SessionPackageMappingAlreadySetException extends RuntimeException {
        private final String mOwner;

        @FireOsSdk
        public SessionPackageMappingAlreadySetException(String str) {
            this.mOwner = str;
        }

        @FireOsSdk
        public String getOwner() {
            return this.mOwner;
        }
    }

    /* JADX INFO: compiled from: DCP */
    public static final class SessionPackageMappingType extends AccountMappingType {
        public static final String JSON_KEY_SESSION_PACKAGE_MAPPING_OWNER = "owner";
        public static final String JSON_KEY_SESSION_PACKAGE_MAPPING_PACKAGES = "packages";
        public static final String JSON_KEY_SESSION_PACKAGE_MAPPING_REMOVE_ACTIVITY_CLASS_NAME = "activity";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f1277c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Set<String> f1278d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final String f1279e;

        public SessionPackageMappingType(Context context, Set<String> set, String str) {
            super("com.amazon.dcp.sso.property.account.extratokens.account_session_packages", a(context, set, str));
            this.f1278d = set;
            this.f1277c = context.getPackageName();
            this.f1279e = str;
        }

        private SessionPackageMappingType(String str) {
            super("com.amazon.dcp.sso.property.account.extratokens.account_session_packages", null);
            this.f1278d = null;
            this.f1277c = str;
            this.f1279e = null;
        }

        private static String a(Context context, Set<String> set, String str) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(JSON_KEY_SESSION_PACKAGE_MAPPING_OWNER, context.getPackageName());
                jSONObject.put("activity", str);
                JSONArray jSONArray = new JSONArray();
                Iterator<String> it = set.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next());
                }
                jSONObject.put(JSON_KEY_SESSION_PACKAGE_MAPPING_PACKAGES, jSONArray);
            } catch (JSONException e2) {
                o7.a("MultipleAccountManager", "Unable to create session package mapping json.", e2);
            }
            return jSONObject.toString();
        }

        @FireOsSdk
        public static SessionPackageMappingType createNewSessionPackageMapping(Context context, Set<String> set, String str) {
            if (context == null || n3.a(set) || TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("You cannot pass empty or null parameters when construct a new session package mapping.");
            }
            return new SessionPackageMappingType(context, set, str);
        }

        @FireOsSdk
        public static SessionPackageMappingType createSessionPackageMappingInstance(Context context) {
            if (context != null) {
                return new SessionPackageMappingType(context.getPackageName());
            }
            throw new IllegalArgumentException("You cannot pass null context when construct session package mapping.");
        }

        @FireOsSdk
        public static boolean isSupportedOnThisPlatform(Context context) {
            return ((da) ub.a(context).getSystemService("sso_platform")).r();
        }

        @FireOsSdk
        public String getCallingPackage() {
            return this.f1277c;
        }

        @FireOsSdk
        public String getRemoveActivityClassName() {
            return this.f1279e;
        }

        @FireOsSdk
        public Set<String> getSessionPackages() {
            return this.f1278d;
        }
    }

    /* JADX INFO: compiled from: DCP */
    public static class SessionUserMappingType extends AccountMappingType {
        @FireOsSdk
        public SessionUserMappingType() {
            super(AccountConstants.KEY_SESSION_USER_AMAZON_ACCOUNT, "true");
        }

        public static boolean isSupportedOnThisPlatform(Context context) {
            da daVar = (da) ub.a(context).getSystemService("sso_platform");
            return daVar.h() || daVar.v();
        }
    }

    @FireOsSdk
    public MultipleAccountManager(Context context) {
        MAPInit.getInstance(context).initialize();
        this.f1274a = z7.a(ub.a(context));
    }

    @FireOsSdk
    public boolean doesAccountHaveMapping(String str, AccountMappingType accountMappingType) {
        wc wcVarA = wc.a("MultipleAccountManager:doesAccountHaveMapping");
        try {
            return this.f1274a.a(str, accountMappingType);
        } finally {
            wcVarA.a();
        }
    }

    @FireOsSdk
    public String getAccountForMapping(AccountMappingType... accountMappingTypeArr) {
        return this.f1274a.a(accountMappingTypeArr);
    }

    @FireOsSdk
    public String getAccountMappingOwner(AccountMappingType accountMappingType) {
        wc wcVarA = wc.a("MultipleAccountManager:getAccountMappingOwner");
        try {
            return this.f1274a.a(accountMappingType);
        } finally {
            wcVarA.a();
        }
    }

    @FireOsSdk
    public Intent getIntentToRemoveAccountMapping(AccountMappingType accountMappingType) {
        wc wcVarA = wc.a("MultipleAccountManager:getIntentToRemoveAccountMapping");
        try {
            return this.f1274a.b(accountMappingType);
        } finally {
            wcVarA.a();
        }
    }

    @FireOsSdk
    public boolean removeAccountMappings(String str, AccountMappingType... accountMappingTypeArr) {
        wc wcVarA = wc.a("MultipleAccountManager:removeAccountMappings");
        try {
            return this.f1274a.a(str, accountMappingTypeArr);
        } finally {
            wcVarA.a();
        }
    }

    @FireOsSdk
    public boolean setAccountMappings(String str, AccountMappingType... accountMappingTypeArr) {
        wc wcVarA = wc.a("MultipleAccountManager:setAccountMappings");
        try {
            return this.f1274a.b(str, accountMappingTypeArr);
        } finally {
            wcVarA.a();
        }
    }
}
