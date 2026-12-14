package com.amazon.identity.auth.device;

import com.amazon.identity.auth.device.age.AgeClassificationLogic;
import com.amazon.identity.auth.device.api.MAPAccountManager;
import com.amazon.identity.auth.device.api.MAPAgeClassificationManager;
import com.amazon.identity.auth.device.diagnose.MAPCommonError;
import com.amazon.identity.auth.device.utils.AccountConstants;
import com.amazon.identity.kcpsdk.auth.PandaError;
import com.amazon.identity.kcpsdk.auth.RegisterDeviceErrorType;
import com.amazon.rabbit.android.payment.ezetap.EzetapConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public class d9 extends com.amazon.identity.kcpsdk.auth.a<sa> {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final ArrayList f1481v = new ArrayList(Arrays.asList("account_pool", MAPAccountManager.KEY_DEVICE_NAME));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f1482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f1483b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f1484c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f1485d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f1486e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f1487f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private JSONArray f1488g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f1489h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f1490i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f1491j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f1492k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f1493l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f1494m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f1495n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f1496o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f1497p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f1498q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f1499r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f1500s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private MAPAgeClassificationManager.AgeClassification f1501t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final HashSet f1502u;

    /* JADX INFO: compiled from: DCP */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f1503a;

        static {
            int[] iArr = new int[PandaError.values().length];
            f1503a = iArr;
            try {
                iArr[PandaError.PandaErrorMissingValue.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1503a[PandaError.PandaErrorCredentialError.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1503a[PandaError.PandaErrorInvalidValue.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1503a[PandaError.PandaErrorServerError.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f1503a[PandaError.PandaErrorServiceUnavailable.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f1503a[PandaError.PandaErrorForbidden.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f1503a[PandaError.PandaErrorUnknown.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public d9(List<String> list) {
        HashSet hashSet = new HashSet(f1481v);
        this.f1502u = hashSet;
        hashSet.addAll(list);
        this.f1488g = new JSONArray();
    }

    @Override // com.amazon.identity.kcpsdk.auth.a
    public final sa a(PandaError pandaError) {
        RegisterDeviceErrorType registerDeviceErrorType;
        switch (a.f1503a[pandaError.ordinal()]) {
            case 1:
                registerDeviceErrorType = RegisterDeviceErrorType.RegisterDeviceErrorTypeMissingValue;
                break;
            case 2:
                registerDeviceErrorType = RegisterDeviceErrorType.RegisterDeviceErrorTypeCustomerNotFound;
                break;
            case 3:
                registerDeviceErrorType = RegisterDeviceErrorType.RegisterDeviceErrorTypeInvalidValue;
                break;
            case 4:
                registerDeviceErrorType = RegisterDeviceErrorType.RegisterDeviceErrorTypeServerError;
                break;
            case 5:
                registerDeviceErrorType = RegisterDeviceErrorType.RegisterDeviceErrorTypeServerUnavailable;
                break;
            case 6:
                registerDeviceErrorType = RegisterDeviceErrorType.RegisterDeviceErrorTypeForbidden;
                MAPCommonError mAPCommonError = MAPCommonError.PandaForbiddenError;
                break;
            default:
                registerDeviceErrorType = RegisterDeviceErrorType.RegisterDeviceErrorTypeUnrecognizedPanda;
                break;
        }
        return new sa(null, null, null, 0, null, null, new ra(registerDeviceErrorType, pandaError.getErrorReason()));
    }

    /* JADX WARN: Code duplicated, block: B:82:? A[RETURN, SYNTHETIC] */
    @Override // com.amazon.identity.kcpsdk.auth.a
    public final sa c(JSONObject jSONObject) throws JSONException {
        int i2;
        sa saVar = null;
        if (jSONObject.has("tokens")) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("tokens");
            if (jSONObject2.has("bearer")) {
                JSONObject jSONObject3 = jSONObject2.getJSONObject("bearer");
                this.f1484c = jSONObject3.getString("refresh_token");
                this.f1485d = jSONObject3.getString("access_token");
                try {
                    i2 = Integer.parseInt(jSONObject3.getString("expires_in"));
                } catch (NumberFormatException unused) {
                    i2 = 0;
                }
                this.f1486e = i2;
            }
            if (jSONObject2.has("mac_dms")) {
                JSONObject jSONObject4 = jSONObject2.getJSONObject("mac_dms");
                this.f1482a = jSONObject4.getString("adp_token");
                this.f1483b = jSONObject4.getString("device_private_key");
            }
            if (jSONObject2.has("store_authentication_cookie")) {
                this.f1490i = jSONObject2.getJSONObject("store_authentication_cookie").optString("cookie", null);
            }
            if (jSONObject2.has("website_cookies")) {
                this.f1488g = jSONObject2.getJSONArray("website_cookies");
            }
            if (jSONObject2.has(AccountConstants.KEY_WEBSITE_COOKIES_TTL)) {
                this.f1489h = jSONObject2.getLong(AccountConstants.KEY_WEBSITE_COOKIES_TTL);
            }
        }
        if (jSONObject.has("extensions")) {
            sa saVar2 = new sa(null, null, null, 0, null, null, new ra(RegisterDeviceErrorType.RegisterDeviceErrorTypeUnrecognizedPanda, null));
            JSONObject jSONObject5 = jSONObject.getJSONObject("extensions");
            if (jSONObject5.has("customer_info")) {
                JSONObject jSONObject6 = jSONObject5.getJSONObject("customer_info");
                if (jSONObject6.has("account_pool")) {
                    this.f1491j = jSONObject6.getString("account_pool");
                } else if (this.f1502u.contains("account_pool")) {
                    o7.a("PandaRegisterDeviceResponseJsonParser", " PandaResponseJsonParser: account pool is missing");
                }
                if (jSONObject6.has("country_of_residence")) {
                    this.f1492k = jSONObject6.getString("country_of_residence");
                }
                if (jSONObject6.has("source_of_country_of_residence")) {
                    this.f1493l = jSONObject6.getString("source_of_country_of_residence");
                }
                if (jSONObject6.has("home_region")) {
                    this.f1495n = jSONObject6.getString("home_region");
                }
                if (jSONObject6.has("name")) {
                    this.f1494m = jSONObject6.getString("name");
                } else if (this.f1502u.contains("name")) {
                    o7.a("PandaRegisterDeviceResponseJsonParser", " PandaResponseJsonParser: name is missing");
                }
                if (jSONObject6.has("preferred_marketplace")) {
                    this.f1496o = jSONObject6.getString("preferred_marketplace");
                }
                if (jSONObject6.has("given_name")) {
                    this.f1497p = jSONObject6.getString("given_name");
                } else if (this.f1502u.contains("given_name")) {
                    o7.a("PandaRegisterDeviceResponseJsonParser", " PandaResponseJsonParser: given name is missing");
                }
                if (jSONObject5.has("device_info")) {
                    JSONObject jSONObject7 = jSONObject5.getJSONObject("device_info");
                    if (jSONObject7.has(MAPAccountManager.KEY_DEVICE_NAME)) {
                        this.f1498q = jSONObject7.getString(MAPAccountManager.KEY_DEVICE_NAME);
                    } else {
                        if (this.f1502u.contains(MAPAccountManager.KEY_DEVICE_NAME)) {
                            o7.a("PandaRegisterDeviceResponseJsonParser", " PandaResponseJsonParser: device name is missing");
                        }
                        if (saVar != null) {
                            return saVar;
                        }
                    }
                    if (jSONObject7.has("kindle_email_address")) {
                        this.f1499r = jSONObject7.getString("kindle_email_address");
                    }
                    JSONObject jSONObjectA = j6.a(MAPAccountManager.KEY_BUSINESS_INFO_EXTENSION, jSONObject5);
                    if (jSONObjectA != null) {
                        this.f1500s = j6.a(jSONObjectA, "is_business");
                    } else {
                        o7.b("PandaRegisterDeviceResponseJsonParser");
                    }
                    this.f1501t = AgeClassificationLogic.a(j6.a("age_classification", null, jSONObject5));
                    if (saVar != null) {
                        return saVar;
                    }
                } else {
                    o7.a("PandaRegisterDeviceResponseJsonParser", " PandaResponseJsonParser: device info is missing");
                }
            } else {
                o7.a("PandaRegisterDeviceResponseJsonParser", " PandaResponseJsonParser: customer info is missing");
            }
            saVar = saVar2;
            if (saVar != null) {
                return saVar;
            }
        }
        this.f1487f = jSONObject.getString("customer_id");
        o7.b("PandaRegisterDeviceResponseJsonParser", " PandaResponseJsonParser: success response received");
        sa saVar3 = new sa(this.f1482a, this.f1484c, this.f1485d, this.f1486e, this.f1483b, this.f1487f, null);
        saVar3.a(this.f1488g);
        saVar3.a(this.f1489h);
        saVar3.k(this.f1490i);
        saVar3.d(this.f1495n);
        saVar3.b(this.f1491j);
        saVar3.c(this.f1492k);
        saVar3.j(this.f1493l);
        saVar3.h(this.f1496o);
        saVar3.m(this.f1494m);
        saVar3.l(this.f1497p);
        saVar3.e(this.f1498q);
        saVar3.g(this.f1499r);
        saVar3.a(this.f1500s);
        saVar3.a(this.f1501t);
        return saVar3;
    }

    @Override // com.amazon.identity.kcpsdk.auth.a
    public final sa d(JSONObject jSONObject) throws JSONException {
        RegisterDeviceErrorType registerDeviceErrorType;
        o7.b("PandaRegisterDeviceResponseJsonParser", " PandaResponseJsonParser: response received a %s error.", jSONObject.toString());
        String string = jSONObject.getString(EzetapConstants.CODE);
        if (string == null) {
            registerDeviceErrorType = RegisterDeviceErrorType.RegisterDeviceErrorTypeUnrecognizedPanda;
        } else if (string.equals("ProtocolError")) {
            registerDeviceErrorType = RegisterDeviceErrorType.RegisterDeviceErrorTypeProtocolError;
        } else if (string.equals("MethodNotAllowed")) {
            registerDeviceErrorType = RegisterDeviceErrorType.RegisterDeviceErrorTypeMethodNotAllowed;
        } else if (string.equals("NotImplemented")) {
            registerDeviceErrorType = RegisterDeviceErrorType.RegisterDeviceErrorTypeNotImplemented;
        } else if (string.equals("InvalidDirectedId")) {
            registerDeviceErrorType = RegisterDeviceErrorType.RegisterDeviceErrorTypeInvalidDirectedId;
        } else if (string.equals("InvalidDevice")) {
            registerDeviceErrorType = RegisterDeviceErrorType.RegisterDeviceErrorTypeInvalidDevice;
        } else if (string.equals("DeviceAlreadyRegistered")) {
            registerDeviceErrorType = RegisterDeviceErrorType.RegisterDeviceErrorTypeDeviceAlreadyRegistered;
        } else if (string.equals("DuplicateDeviceName")) {
            registerDeviceErrorType = RegisterDeviceErrorType.RegisterDeviceErrorTypeDuplicateDeviceName;
        } else if (string.equals("InvalidToken")) {
            registerDeviceErrorType = RegisterDeviceErrorType.RegisterDeviceErrorTypeInvalidTokenPanda;
        } else if (string.equals("DeviceNotRegistered")) {
            registerDeviceErrorType = RegisterDeviceErrorType.RegisterDeviceErrorTypeDeviceNotRegisteredPanda;
        } else {
            registerDeviceErrorType = string.equals("Unauthorized") ? RegisterDeviceErrorType.RegisterDeviceErrorTypeUnauthorizedPanda : RegisterDeviceErrorType.RegisterDeviceErrorTypeUnrecognizedPanda;
        }
        return new sa(null, null, null, 0, null, null, new ra(registerDeviceErrorType, jSONObject.optString("reason")));
    }
}
