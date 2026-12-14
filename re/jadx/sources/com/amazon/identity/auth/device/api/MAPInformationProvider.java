package com.amazon.identity.auth.device.api;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.amazon.fireos.sdk.annotations.FireOsSdk;
import com.amazon.identity.auth.device.a5;
import com.amazon.identity.auth.device.a7;
import com.amazon.identity.auth.device.c4;
import com.amazon.identity.auth.device.framework.IsolatedModeSwitcher;
import com.amazon.identity.auth.device.framework.p;
import com.amazon.identity.auth.device.g3;
import com.amazon.identity.auth.device.gc;
import com.amazon.identity.auth.device.j6;
import com.amazon.identity.auth.device.l9;
import com.amazon.identity.auth.device.o3;
import com.amazon.identity.auth.device.o7;
import com.amazon.identity.auth.device.s2;
import com.amazon.identity.auth.device.sb;
import com.amazon.identity.auth.device.storage.LambortishClock;
import com.amazon.identity.auth.device.storage.LocalDataStorage;
import com.amazon.identity.auth.device.t2;
import com.amazon.identity.auth.device.ub;
import com.amazon.identity.auth.device.y6;
import com.amazon.identity.auth.device.z;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.IllegalFormatException;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public abstract class MAPInformationProvider extends ContentProvider {

    @FireOsSdk
    public static final String TOKEN_PROVIDER_AUTHORITY_PREFIX = "com.amazon.identity.auth.device.MapInfoProvider.";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    volatile s2 f1255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f1256b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LocalDataStorage f1257c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private p f1258d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private LambortishClock f1259e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f1260f = false;

    /* JADX INFO: compiled from: DCP */
    public static class SelectionInfo {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final SelectionInfo f1261a = new SelectionInfo(null, null, null, null, null, null, null, null);
        public final Collection<Map<String, String>> bulkData;
        public final String directedId;
        public final String displayName;
        public final String key;
        public final String namespace;
        public final Date timestamp;
        public final Bundle userdata;
        public final String value;

        public SelectionInfo(String str, String str2, String str3, String str4, String str5, String str6, Date date, String str7) {
            this.directedId = str;
            this.key = str2;
            this.value = str3;
            this.namespace = str4;
            this.displayName = str5;
            this.userdata = l9.b(str6);
            this.timestamp = date;
            this.bulkData = l9.c(str7);
        }

        public static SelectionInfo parseSelection(ContentValues contentValues) {
            String asString = contentValues.getAsString("directedId");
            String asString2 = contentValues.getAsString("key");
            String asString3 = contentValues.getAsString("value");
            String asString4 = contentValues.getAsString("namespace");
            String asString5 = contentValues.getAsString("display_name");
            String asString6 = contentValues.getAsString("userdata_bundle_key");
            Long asLong = contentValues.getAsLong("timestamp_key");
            return new SelectionInfo(asString, asString2, asString3, asString4, asString5, asString6, asLong == null ? null : new Date(asLong.longValue()), contentValues.getAsString("bulk_data"));
        }

        public static SelectionInfo parseSelection(String str, String[] strArr) {
            String[] strArr2;
            try {
                if (str == null) {
                    return f1261a;
                }
                if (strArr == null) {
                    strArr2 = new String[0];
                } else {
                    String[] strArr3 = new String[strArr.length];
                    for (int i2 = 0; i2 < strArr.length; i2++) {
                        strArr3[i2] = JSONObject.quote(strArr[i2]);
                    }
                    strArr2 = strArr3;
                }
                JSONObject jSONObject = new JSONObject(String.format(str.replace("\"?\"", "%s"), strArr2));
                String strA = j6.a("directedId", null, jSONObject);
                String strA2 = j6.a("key", null, jSONObject);
                String strA3 = j6.a("value", null, jSONObject);
                String strA4 = j6.a("namespace", null, jSONObject);
                String strA5 = j6.a("display_name", null, jSONObject);
                String strA6 = j6.a("userdata_bundle_key", null, jSONObject);
                Long lB = gc.b(j6.a("timestamp_key", null, jSONObject));
                return new SelectionInfo(strA, strA2, strA3, strA4, strA5, strA6, lB == null ? null : new Date(lB.longValue()), j6.a("bulk_data", null, jSONObject));
            } catch (IllegalFormatException e2) {
                o7.a("MAPInformationProvider", "Format not valid. Error: " + e2.getMessage());
                return null;
            } catch (JSONException unused) {
                o7.a("MAPInformationProvider", "Format was not valid JSON");
                return null;
            }
        }
    }

    @FireOsSdk
    public MAPInformationProvider() {
    }

    private static MatrixCursor a(String[] strArr, String... strArr2) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr2) {
            HashMap map = new HashMap();
            map.put("value", str);
            arrayList.add(map);
        }
        return c4.a(strArr, arrayList);
    }

    private synchronized void a() {
        if (this.f1260f) {
            return;
        }
        MAPInit.getInstance(this.f1256b).initialize();
        ub ubVarA = ub.a(this.f1256b);
        this.f1256b = ubVarA;
        this.f1257c = (LocalDataStorage) ubVarA.getSystemService("sso_local_datastorage");
        this.f1259e = LambortishClock.a(this.f1256b);
        this.f1260f = true;
    }

    private boolean a(Uri uri, ContentValues contentValues) {
        Collection<Map<String, String>> collection;
        Date date;
        Date date2;
        Date date3;
        Date date4;
        sb.a(this.f1256b);
        if (!uri.getAuthority().startsWith(TOKEN_PROVIDER_AUTHORITY_PREFIX)) {
            throw new IllegalArgumentException("Unknown supported authority " + uri.getAuthority());
        }
        SelectionInfo selection = SelectionInfo.parseSelection(contentValues);
        if (selection == null) {
            throw new IllegalArgumentException("Invalid selection");
        }
        String path = uri.getPath();
        if ("/accounts".equals(path)) {
            if (selection.displayName == null || selection.directedId == null || (date4 = selection.timestamp) == null) {
                return false;
            }
            this.f1259e.a(date4);
            return this.f1257c.a(selection.displayName, new z(selection.directedId, t2.d(selection.userdata), null, null), selection.timestamp, true);
        }
        if ("/userdata".equals(path)) {
            if (selection.directedId == null || selection.key == null || (date3 = selection.timestamp) == null) {
                return false;
            }
            this.f1259e.a(date3);
            return this.f1257c.c(selection.directedId, selection.key, selection.value, selection.timestamp, true);
        }
        if ("/tokens".equals(path)) {
            if (selection.directedId == null || selection.key == null || (date2 = selection.timestamp) == null) {
                return false;
            }
            this.f1259e.a(date2);
            return this.f1257c.b(selection.directedId, selection.key, selection.value, selection.timestamp, true);
        }
        if ("/device_data".equals(path)) {
            if (selection.namespace == null || selection.key == null || (date = selection.timestamp) == null) {
                return false;
            }
            this.f1259e.a(date);
            return this.f1257c.a(selection.namespace, selection.key, selection.value, selection.timestamp, true);
        }
        if (!"/bulk_data".equals(path) || (collection = selection.bulkData) == null) {
            return false;
        }
        Iterator<Map<String, String>> it = collection.iterator();
        while (it.hasNext()) {
            Long lB = gc.b(it.next().get("timestamp_key"));
            this.f1259e.a(lB == null ? null : new Date(lB.longValue()));
        }
        return this.f1257c.b(selection.bulkData);
    }

    private boolean a(String str) {
        if (!IsolatedModeSwitcher.isAppInSealedIsolatedMode(this.f1256b) || TextUtils.equals(this.f1258d.a(), this.f1256b.getPackageName())) {
            return false;
        }
        this.f1256b.getPackageName();
        this.f1258d.a();
        o7.b("MAPInformationProvider");
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    @Override // android.content.ContentProvider
    @FireOsSdk
    public final int delete(Uri uri, String str, String[] strArr) {
        Collection<Map<String, String>> collection;
        Date date;
        Date date2;
        sb.a(this.f1256b);
        ?? A = 0;
        A = 0;
        A = 0;
        A = 0;
        A = 0;
        A = 0;
        A = 0;
        if (a("DELETE")) {
            return 0;
        }
        a();
        sb.a(this.f1256b);
        if (!uri.getAuthority().startsWith(TOKEN_PROVIDER_AUTHORITY_PREFIX)) {
            throw new IllegalArgumentException("Unknown supported authority " + uri.getAuthority());
        }
        SelectionInfo selection = SelectionInfo.parseSelection(str, strArr);
        if (selection == null) {
            throw new IllegalArgumentException("Invalid selection");
        }
        String path = uri.getPath();
        if ("/accounts".equals(path)) {
            if (selection.directedId != null && (date2 = selection.timestamp) != null) {
                this.f1259e.a(date2);
                A = this.f1257c.a(selection.directedId, selection.timestamp, true);
            }
        } else if ("/tokens".equals(path)) {
            if (selection.directedId != null && selection.key != null && (date = selection.timestamp) != null) {
                this.f1259e.a(date);
                A = this.f1257c.a(selection.directedId, selection.key, selection.timestamp, true);
            }
        } else if ("/bulk_data".equals(path) && (collection = selection.bulkData) != null) {
            Iterator<Map<String, String>> it = collection.iterator();
            while (it.hasNext()) {
                Long lB = gc.b(it.next().get("timestamp_key"));
                this.f1259e.a(lB == null ? null : new Date(lB.longValue()));
            }
            A = this.f1257c.a(selection.bulkData);
        }
        a7.a(this.f1256b, new MAPAccountManager(this.f1256b).getAccount());
        return A;
    }

    @FireOsSdk
    public String getDsnOverrideForChildDeviceType() {
        o7.b("MAPInformationProvider");
        return null;
    }

    @FireOsSdk
    public String getOverrideChildDeviceType() {
        o7.b("MAPInformationProvider");
        return null;
    }

    @Override // android.content.ContentProvider
    @FireOsSdk
    public final String getType(Uri uri) {
        throw new UnsupportedOperationException("getType currently not supported");
    }

    @Override // android.content.ContentProvider
    @FireOsSdk
    public final Uri insert(Uri uri, ContentValues contentValues) {
        sb.a(this.f1256b);
        if (a("INSERT")) {
            return null;
        }
        a();
        boolean zA = a(uri, contentValues);
        a7.a(this.f1256b, new MAPAccountManager(this.f1256b).getAccount());
        if (zA) {
            return uri;
        }
        return null;
    }

    @Override // android.content.ContentProvider
    @FireOsSdk
    public boolean onCreate() {
        if (this.f1256b != null) {
            return true;
        }
        Context context = getContext();
        this.f1256b = context;
        this.f1258d = new p(context, false);
        return true;
    }

    @Override // android.content.ContentProvider
    @FireOsSdk
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        String str3;
        String str4;
        String strA;
        sb.a(this.f1256b);
        MatrixCursor matrixCursorA = null;
        if (a("QUERY")) {
            return null;
        }
        sb.a(this.f1256b);
        if (!uri.getAuthority().startsWith(TOKEN_PROVIDER_AUTHORITY_PREFIX)) {
            throw new IllegalArgumentException("Unknown supported authority " + uri.getAuthority());
        }
        SelectionInfo selection = SelectionInfo.parseSelection(str, strArr2);
        if (selection == null) {
            throw new IllegalArgumentException("Invalid selection");
        }
        String path = uri.getPath();
        if ("/map_info".equals(path)) {
            MAPInit.getInstance(this.f1256b).initialize();
            s2 s2VarA = this.f1255a;
            if (s2VarA == null) {
                s2VarA = s2.a();
                this.f1255a = s2VarA;
            }
            HashMap map = new HashMap();
            map.put("map_major_version", Integer.toString(13));
            map.put("map_minor_version", Integer.toString(50002));
            Context context = this.f1256b;
            if (g3.a(context, context.getPackageName())) {
                o7.b("MAPInformationProvider");
                strA = getOverrideChildDeviceType();
            } else {
                o7.b("MAPInformationProvider");
                strA = null;
            }
            if (TextUtils.isEmpty(strA)) {
                Context context2 = this.f1256b;
                strA = a5.a(context2, context2.getPackageName());
            }
            map.put("current_device_type", strA);
            Context context3 = this.f1256b;
            map.put("dsn_override", g3.a(context3, context3.getPackageName()) ? getDsnOverrideForChildDeviceType() : null);
            map.put("map_sw_version", Integer.toString(s2VarA.f2356a));
            map.put("map_brazil_version", "MAPAndroidLib-1.3.49836.0");
            map.put("map_init_version", Integer.toString(y6.a(this.f1256b, "SSOInfo.config").b("SSOInfo.config")));
            if (strArr != null) {
                return c4.a(strArr, Collections.singletonList(map));
            }
            return null;
        }
        a();
        if ("/accounts".equals(path)) {
            Set<String> setD = this.f1257c.d();
            matrixCursorA = a(strArr, (String[]) setD.toArray(new String[setD.size()]));
        } else if ("/userdata".equals(path)) {
            String str5 = selection.directedId;
            if (str5 != null && (str4 = selection.key) != null) {
                matrixCursorA = a(strArr, this.f1257c.c(str5, str4));
            }
        } else if ("/tokens".equals(path)) {
            String str6 = selection.directedId;
            if (str6 != null && (str3 = selection.key) != null) {
                matrixCursorA = a(strArr, this.f1257c.b(str6, str3));
            }
        } else if ("/device_data".equals(path)) {
            if (selection.namespace != null && selection.key != null) {
                o3 o3VarB = o3.b(this.f1256b);
                if (TextUtils.isEmpty(this.f1257c.a(selection.namespace, selection.key))) {
                    Locale locale = Locale.ENGLISH;
                    o7.b("MAPInformationProvider", "Device data for " + selection.key + " is empty, generate or fetch it.");
                    o3VarB.a();
                }
                matrixCursorA = a(strArr, this.f1257c.a(selection.namespace, selection.key));
            }
        } else if ("/all_data".equals(path)) {
            matrixCursorA = c4.a(strArr, this.f1257c.h());
        } else if ("/all_deleted_data".equals(path)) {
            matrixCursorA = c4.a(strArr, this.f1257c.e());
        } else if ("/generate_common_info".equals(path)) {
            o3.b(this.f1256b).a();
            matrixCursorA = a(strArr, Integer.toString(1));
        }
        a7.a(this.f1256b, new MAPAccountManager(this.f1256b).getAccount());
        return matrixCursorA;
    }

    @Override // android.content.ContentProvider
    @FireOsSdk
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        sb.a(this.f1256b);
        if (a("UPDATE")) {
            return 0;
        }
        a();
        boolean zA = a(uri, contentValues);
        a7.a(this.f1256b, new MAPAccountManager(this.f1256b).getAccount());
        return zA ? 1 : 0;
    }
}
