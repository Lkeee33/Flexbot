package com.amazon.identity.auth.device.storage;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.sqlite.SQLiteQueryBuilder;
import android.os.Build;
import android.text.TextUtils;
import androidx.collection.DoubleList$$ExternalSyntheticOutline1;
import com.amazon.identity.auth.device.c1;
import com.amazon.identity.auth.device.c4;
import com.amazon.identity.auth.device.da;
import com.amazon.identity.auth.device.framework.crypto.AESCipher;
import com.amazon.identity.auth.device.hc;
import com.amazon.identity.auth.device.l5;
import com.amazon.identity.auth.device.nb;
import com.amazon.identity.auth.device.o7;
import com.amazon.identity.auth.device.u6;
import com.amazon.identity.auth.device.ub;
import com.amazon.identity.auth.device.w6;
import com.amazon.identity.auth.device.x6;
import com.amazon.identity.auth.device.y6;
import com.amazon.rabbit.flexOnboardingRabbitAndroid.singpass.SingpassFlowHandler;
import com.amazonaws.services.s3.model.InstructionFileId;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.crypto.BadPaddingException;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class n implements c1 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static n f2545g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f2546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f2547b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private HashMap f2548c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private HashMap f2549d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AESCipher f2550e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private l5 f2551f;

    /* JADX INFO: compiled from: DCP */
    public static class a extends SQLiteOpenHelper {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final y6 f2552a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Context f2553b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final l5 f2554c;

        public a(Context context, y6 y6Var, l5 l5Var) {
            super(a(context), "map_data_storage_v2.db", (SQLiteDatabase.CursorFactory) null, 3);
            o7.b("LocalDataStorageV2", "Constructing LocalDataStorageDBHelper");
            boolean zB = b(context);
            o7.b("LocalDataStorageV2", "Database map_data_storage_v2.db exists: " + zB);
            this.f2552a = y6Var;
            this.f2553b = context;
            this.f2554c = l5Var;
            if (zB) {
                a(getReadableDatabase());
            }
        }

        private static Context a(Context context) {
            return new da(context).g() ? m.a(context) : context;
        }

        private static void b(SQLiteDatabase sQLiteDatabase) {
            o7.b("LocalDataStorageV2", "Creating Accounts table in LocalDataStorageV2 database");
            sQLiteDatabase.execSQL(new nb("accounts").a("_id", "INTEGER PRIMARY KEY AUTOINCREMENT").a("directed_id", "TEXT UNIQUE NOT NULL").a("display_name", "TEXT NOT NULL").toString());
            o7.b("LocalDataStorageV2", "Creating AccountData table in LocalDataStorageV2 database");
            sQLiteDatabase.execSQL(new nb("account_data").a("_id", "INTEGER PRIMARY KEY AUTOINCREMENT").a("account_data_directed_id", "TEXT NOT NULL").a("account_data_key", "TEXT NOT NULL").a("account_data_value", "BLOB").a("UNIQUE(account_data_directed_id,account_data_key)").toString());
            o7.b("LocalDataStorageV2", "Creating DeviceData table in LocalDataStorageV2 database");
            sQLiteDatabase.execSQL(new nb("device_data").a("_id", "INTEGER PRIMARY KEY AUTOINCREMENT").a("device_data_namespace", "TEXT NOT NULL").a("device_data_key", "TEXT NOT NULL").a("device_data_value", "BLOB").a("UNIQUE(device_data_namespace,device_data_key)").toString());
            o7.b("LocalDataStorageV2", "Creating EncryptionSecret table in LocalDataStorageV2 database");
            sQLiteDatabase.execSQL(new nb("encryption_data").a("_id", "INTEGER PRIMARY KEY AUTOINCREMENT").a("encryption_data_key", "TEXT NOT NULL").a("encryption_data_value", "TEXT NOT NULL").a("UNIQUE(encryption_data_key)").toString());
        }

        public static boolean b(Context context) {
            File databasePath = new da(context).g() ? m.a(context).getDatabasePath("map_data_storage_v2.db") : context.getDatabasePath("map_data_storage_v2.db");
            return databasePath != null && databasePath.exists();
        }

        public final void a(SQLiteDatabase sQLiteDatabase) {
            try {
                if (x6.b().a(n.b(sQLiteDatabase))) {
                    o7.c("LocalDataStorageV2", "Backup use case detected, reinitializing DB", "LocalDataStorageV2DBV3:BackupUseCaseDetected");
                    o7.b("LocalDataStorageV2", "Reinitializing db");
                    sQLiteDatabase.execSQL("DROP TABLE IF EXISTS accounts");
                    sQLiteDatabase.execSQL("DROP TABLE IF EXISTS account_data");
                    sQLiteDatabase.execSQL("DROP TABLE IF EXISTS device_data");
                    sQLiteDatabase.execSQL("DROP TABLE IF EXISTS encryption_data");
                    b(sQLiteDatabase);
                    byte[] bArrA = AESCipher.a();
                    try {
                        n.b(sQLiteDatabase, this.f2554c.b(bArrA));
                    } catch (Exception unused) {
                        o7.a("LocalDataStorageV2", "Unable to encrypt the encryption key. This shouldn't happen!", String.format("%s:%s:%d", "LocalDataStorageV2DBV3", "UnableToEncryptEncryptionKey", Integer.valueOf(Build.VERSION.SDK_INT)));
                        n.b(sQLiteDatabase, hc.a(bArrA));
                    }
                }
            } catch (Exception e2) {
                o7.a("LocalDataStorageV2", "Failed to get RSA Key Pair manager instance and detect backup use case", e2);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onCreate(SQLiteDatabase sQLiteDatabase) {
            o7.b("LocalDataStorageV2", "Creating LocalDataStorageV2 Database");
            b(sQLiteDatabase);
            byte[] bArrA = AESCipher.a();
            try {
                n.b(sQLiteDatabase, this.f2554c.b(bArrA));
            } catch (Exception unused) {
                o7.a("LocalDataStorageV2", "Unable to encrypt the encryption key. This shouldn't happen!", String.format("%s:%s:%d", "LocalDataStorageV2DBV3", "UnableToEncryptEncryptionKey", Integer.valueOf(Build.VERSION.SDK_INT)));
                n.b(sQLiteDatabase, hc.a(bArrA));
            }
            this.f2552a.a("DBInitCompletionStatus", Boolean.TRUE);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
            q qVar;
            o7.b("LocalDataStorageV2", "MAP database downgrade from version %d to %d", Integer.valueOf(i2), Integer.valueOf(i3));
            for (int i4 = i2; i4 > i3; i4--) {
                if (i4 != 3) {
                    o7.a("LocalDataStorageV2", "Cannot get downgrade helper for version %d. This should not happen!", Integer.valueOf(i4));
                    qVar = null;
                } else {
                    qVar = new q(this.f2553b, this.f2552a, this.f2554c);
                }
                if (qVar == null) {
                    break;
                }
                try {
                    qVar.a(sQLiteDatabase);
                    o7.b("LocalDataStorageV2", "Successfully downgraded DB from version %d to %d", Integer.valueOf(i4), Integer.valueOf(i4 - 1));
                } catch (RuntimeException e2) {
                    int i5 = i4 - 1;
                    o7.a("LocalDataStorageV2", String.format("There was some unexpected %s during DB downgrade from version %d to %d", e2.getClass().getSimpleName(), Integer.valueOf(i4), Integer.valueOf(i5)), e2, String.format("LocalDataStorageV2OnDowngrade:%s:FromV%dToV%d", e2.getClass().getSimpleName(), Integer.valueOf(i4), Integer.valueOf(i5)));
                    o7.b("LocalDataStorageV2", "Reinitializing db");
                    sQLiteDatabase.execSQL("DROP TABLE IF EXISTS accounts");
                    sQLiteDatabase.execSQL("DROP TABLE IF EXISTS account_data");
                    sQLiteDatabase.execSQL("DROP TABLE IF EXISTS device_data");
                    sQLiteDatabase.execSQL("DROP TABLE IF EXISTS encryption_data");
                    b(sQLiteDatabase);
                    byte[] bArrA = AESCipher.a();
                    try {
                        n.b(sQLiteDatabase, this.f2554c.b(bArrA));
                    } catch (Exception unused) {
                        o7.a("LocalDataStorageV2", "Unable to encrypt the encryption key. This shouldn't happen!", String.format("%s:%s:%d", "LocalDataStorageV2DBV3", "UnableToEncryptEncryptionKey", Integer.valueOf(Build.VERSION.SDK_INT)));
                        n.b(sQLiteDatabase, hc.a(bArrA));
                    }
                }
            }
            this.f2552a.a("DBInitCompletionStatus", Boolean.TRUE);
            o7.b("LocalDataStorageV2", "Completed DB downgrade from version %d to %d", Integer.valueOf(i2), Integer.valueOf(i3));
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onOpen(SQLiteDatabase sQLiteDatabase) {
            super.onOpen(sQLiteDatabase);
            if (!sQLiteDatabase.isReadOnly()) {
                sQLiteDatabase.execSQL("PRAGMA foreign_keys=ON;");
            }
            o7.b("LocalDataStorageV2", "MAP database version: " + sQLiteDatabase.getVersion());
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
            o7.b("LocalDataStorageV2", "MAP database upgrade from version %d to %d", Integer.valueOf(i2), Integer.valueOf(i3));
            int i4 = i2;
            while (i4 < i3) {
                u6 oVar = null;
                if (i4 != 1) {
                    if (i4 != 2) {
                        o7.a("LocalDataStorageV2", "Cannot get upgrade helper for version %d. This should not happen!", Integer.valueOf(i4));
                    } else {
                        oVar = new p(this.f2552a, this.f2554c);
                    }
                } else if (new da(this.f2553b).g()) {
                    o7.c("LocalDataStorageV2", "Cannot get upgrade helper for version %d on device above Android O.", Integer.valueOf(i4));
                } else {
                    oVar = new o(this.f2552a);
                }
                if (oVar == null) {
                    break;
                }
                try {
                    oVar.a(sQLiteDatabase);
                    int i5 = i4 + 1;
                    o7.b("LocalDataStorageV2", "Successfully upgraded DB from version %d to %d", Integer.valueOf(i4), Integer.valueOf(i5));
                    i4 = i5;
                } catch (RuntimeException e2) {
                    int i6 = i4 + 1;
                    o7.a("LocalDataStorageV2", String.format("There was some unexpected %s during DB upgrade from version %d to %d", e2.getClass().getSimpleName(), Integer.valueOf(i4), Integer.valueOf(i6)), e2, String.format("LocalDataStorageV2OnUpgrade:%s:FromV%dToV%d", e2.getClass().getSimpleName(), Integer.valueOf(i4), Integer.valueOf(i6)));
                    o7.b("LocalDataStorageV2", "Reinitializing db");
                    sQLiteDatabase.execSQL("DROP TABLE IF EXISTS accounts");
                    sQLiteDatabase.execSQL("DROP TABLE IF EXISTS account_data");
                    sQLiteDatabase.execSQL("DROP TABLE IF EXISTS device_data");
                    sQLiteDatabase.execSQL("DROP TABLE IF EXISTS encryption_data");
                    b(sQLiteDatabase);
                    byte[] bArrA = AESCipher.a();
                    try {
                        n.b(sQLiteDatabase, this.f2554c.b(bArrA));
                    } catch (Exception unused) {
                        o7.a("LocalDataStorageV2", "Unable to encrypt the encryption key. This shouldn't happen!", String.format("%s:%s:%d", "LocalDataStorageV2DBV3", "UnableToEncryptEncryptionKey", Integer.valueOf(Build.VERSION.SDK_INT)));
                        n.b(sQLiteDatabase, hc.a(bArrA));
                    }
                }
            }
            this.f2552a.a("DBInitCompletionStatus", Boolean.TRUE);
            o7.b("LocalDataStorageV2", "Completed DB upgrade from version %d to %d", Integer.valueOf(i2), Integer.valueOf(i3));
        }
    }

    public n(Context context) {
        o7.b("LocalDataStorageV2", "Constructing LocalDataStorageV2");
        da daVar = new da(context);
        if (daVar.g()) {
            this.f2546a = m.a(context);
        } else {
            this.f2546a = context;
        }
        y6 y6VarB = y6.b(context, "com.amazon.identity.auth.device.storage.LocalOnlySQLDB.encryption.namespace");
        if (daVar.g()) {
            this.f2551f = w6.a(context);
        } else {
            this.f2551f = w6.a(this.f2546a);
        }
        this.f2547b = new a(context, y6VarB, this.f2551f);
        this.f2550e = null;
    }

    private synchronized AESCipher a(boolean z2) {
        String strA;
        if (this.f2550e == null) {
            SQLiteDatabase sQLiteDatabaseA = m.a(this.f2547b);
            String strB = b(sQLiteDatabaseA);
            AESCipher aESCipher = null;
            if (strB == null) {
                if (z2) {
                    o7.a("LocalDataStorageV2", "Cannot get the encryption key from DB during data decryption. This should not happen!", "LocalDataStorageV2DBV3:NullEncryptionKeyDuringDataDecryption");
                    a(this.f2546a);
                    throw new IllegalStateException("The encryption key is null!");
                }
                o7.a("LocalDataStorageV2", "Cannot get the encryption key from DB during data encryption. Going to create a new key. This should not happen!", "LocalDataStorageV2DBV3:NullEncryptionKeyDuringDataEncryption");
                byte[] bArrA = AESCipher.a();
                try {
                    strA = this.f2551f.b(bArrA);
                } catch (Exception unused) {
                    o7.a("LocalDataStorageV2", "Unable to encrypt encryption key during data encryption", String.format("%s:%s:%d", "LocalDataStorageV2DBV3", "UnableToEncryptEncryptionKeyDuringDataEncryption", Integer.valueOf(Build.VERSION.SDK_INT)));
                    strA = hc.a(bArrA);
                }
                if (b(sQLiteDatabaseA, strA)) {
                    o7.b("LocalDataStorageV2", "Successfully regenerated encryption key and saved it into the DB", "LocalDataStorageV2DBV3:EncryptionKeyRegenerationSuccess");
                    strB = hc.a(bArrA);
                } else {
                    o7.a("LocalDataStorageV2", "Failed to regenerate the encryption key and save it into the DB!", "LocalDataStorageV2DBV3:FailedToSetRegeneratedEncryptionKeyIntoDB");
                    strB = null;
                }
            }
            if (strB != null) {
                try {
                    aESCipher = new AESCipher(this.f2551f.a(strB));
                } catch (Exception e2) {
                    o7.a("LocalDataStorageV2", "Cannot decrypt the encrypted encryption key! This shouldn't happen!", e2, String.format("%s:%s:%d", "LocalDataStorageV2DBV3", "CannotDecryptEncryptionKey", Integer.valueOf(Build.VERSION.SDK_INT)));
                    w6.a(this.f2546a, "FailureToDecryptEncryptionKey");
                    a(this.f2546a);
                    throw new IllegalStateException("Cannot decrypt the encrypted encryption key!");
                }
            }
            this.f2550e = aESCipher;
        }
        return this.f2550e;
    }

    public static synchronized n a(ub ubVar) {
        try {
            if (f2545g == null) {
                f2545g = new n(ubVar.getApplicationContext());
            }
        } catch (Throwable th) {
            throw th;
        }
        return f2545g;
    }

    public static void a(Context context) {
        if (context == null) {
            return;
        }
        o7.b("LocalDataStorageV2", "cleanDb ".concat(context.deleteDatabase("map_data_storage_v2.db") ? "successful" : SingpassFlowHandler.STATUS_FAILED));
    }

    private void a(SQLiteDatabase sQLiteDatabase) {
        try {
            if (sQLiteDatabase != null) {
                if (sQLiteDatabase.inTransaction()) {
                    sQLiteDatabase.endTransaction();
                }
            }
        } catch (SQLiteException e2) {
            o7.a("LocalDataStorageV2", "Database exception, it shouldn't happen, might be a bug in OS", e2);
        } finally {
            this.f2547b.close();
        }
    }

    private static void a(String str, String str2, String str3, HashMap map) {
        map.put(str3, DoubleList$$ExternalSyntheticOutline1.m(str, InstructionFileId.DOT, str2, " as ", str3));
    }

    private static boolean a(SQLiteDatabase sQLiteDatabase, String str) {
        boolean z2 = sQLiteDatabase.delete("accounts", "directed_id = ?", new String[]{str}) > 0;
        sQLiteDatabase.delete("account_data", "account_data_directed_id = ?", new String[]{str});
        return z2;
    }

    private boolean a(SQLiteDatabase sQLiteDatabase, String str, String str2) {
        if (str != null && str2 != null) {
            if (this.f2549d == null) {
                this.f2549d = c(sQLiteDatabase);
            }
            if (((b) this.f2549d.get(str)) != null && sQLiteDatabase.delete("account_data", "account_data_directed_id = ? and account_data_key = ?", new String[]{str, str2}) > 0) {
                HashMap map = this.f2549d;
                b bVar = map == null ? null : (b) map.get(str);
                if (bVar == null) {
                    return true;
                }
                bVar.f2452b.remove(str2);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x008f */
    /* JADX WARN: Code duplicated, block: B:50:0x010c A[LOOP:0: B:33:0x00ac->B:50:0x010c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:56:0x012c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:58:0x012f  */
    /* JADX WARN: Code duplicated, block: B:60:0x0133  */
    /* JADX WARN: Code duplicated, block: B:76:0x0105 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean a(android.database.sqlite.SQLiteDatabase r20, java.lang.String r21, java.lang.String r22, java.util.HashMap r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazon.identity.auth.device.storage.n.a(android.database.sqlite.SQLiteDatabase, java.lang.String, java.lang.String, java.util.HashMap):boolean");
    }

    private byte[] a(byte[] bArr) {
        AESCipher aESCipherA = a(true);
        byte[] bArrA = null;
        if (aESCipherA == null || bArr == null) {
            return null;
        }
        try {
            bArrA = aESCipherA.a(bArr);
        } catch (BadPaddingException unused) {
            o7.a("LocalDataStorageV2", "The decrypt throw BadPaddingException. This should not happen in LocalDataStorageV2!");
        }
        if (bArrA != null) {
            return bArrA;
        }
        o7.a("LocalDataStorageV2", "The decrypt result is null. This should not happen!", "DecryptionFailure:decryptCBCModeReturnNull");
        a(this.f2546a);
        throw new IllegalStateException("decryptCBCMode returns null. Something wrong with the decryption");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v2 */
    public static String b(SQLiteDatabase sQLiteDatabase) {
        Cursor cursorQuery;
        ?? r1 = 0;
        try {
            try {
                cursorQuery = sQLiteDatabase.query("encryption_data", new String[]{"encryption_data_key", "encryption_data_value"}, "encryption_data_key = ?", new String[]{"key_encryption_secret"}, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("encryption_data_value"));
                            c4.a(cursorQuery);
                            return string;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        o7.a("LocalDataStorageV2", "Failed to get encryption key from db", e, "MAPFailedGetEncryptionKeyFromDB");
                        c4.a(cursorQuery);
                        return null;
                    }
                }
                c4.a(cursorQuery);
                return null;
            } catch (Throwable th) {
                th = th;
                r1 = sQLiteDatabase;
                c4.a(r1);
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
            c4.a(r1);
            throw th;
        }
    }

    public static boolean b(SQLiteDatabase sQLiteDatabase, String str) {
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("encryption_data_key", "key_encryption_secret");
            contentValues.put("encryption_data_value", str);
            boolean zA = c4.a(sQLiteDatabase, "encryption_data", contentValues, "encryption_data_key = ?", new String[]{"key_encryption_secret"});
            if (zA) {
                o7.b("LocalDataStorageV2", "Encryption key prepared.");
                return zA;
            }
            o7.a("LocalDataStorageV2", "Failed to set encryption key. This should never happen!");
            return zA;
        } catch (Exception e2) {
            o7.a("LocalDataStorageV2", "Failed to set encryption key in db", e2, "MAPFailedSetEncryptionKeyToDB");
            return false;
        }
    }

    private static String c() {
        SQLiteQueryBuilder sQLiteQueryBuilder = new SQLiteQueryBuilder();
        sQLiteQueryBuilder.setTables("accounts LEFT OUTER JOIN account_data ON (accounts.directed_id = account_data.account_data_directed_id)");
        HashMap map = new HashMap();
        a("accounts", "_id", "_id", map);
        a("accounts", "directed_id", "directed_id", map);
        a("accounts", "display_name", "display_name", map);
        a("account_data", "account_data_key", "account_data_key", map);
        a("account_data", "account_data_value", "account_data_value", map);
        sQLiteQueryBuilder.setProjectionMap(map);
        return sQLiteQueryBuilder.buildQuery((String[]) map.keySet().toArray(new String[0]), null, null, null, null, null, null);
    }

    private HashMap c(SQLiteDatabase sQLiteDatabase) throws Throwable {
        String str;
        HashMap map = new HashMap();
        Cursor cursor = null;
        try {
            Cursor cursorRawQuery = sQLiteDatabase.rawQuery(c(), null);
            if (cursorRawQuery != null) {
                try {
                    if (cursorRawQuery.moveToFirst()) {
                        int columnIndexOrThrow = cursorRawQuery.getColumnIndexOrThrow("directed_id");
                        int columnIndexOrThrow2 = cursorRawQuery.getColumnIndexOrThrow("display_name");
                        int columnIndexOrThrow3 = cursorRawQuery.getColumnIndexOrThrow("account_data_key");
                        int columnIndexOrThrow4 = cursorRawQuery.getColumnIndexOrThrow("account_data_value");
                        do {
                            String string = cursorRawQuery.getString(columnIndexOrThrow);
                            b bVar = (b) map.get(string);
                            if (bVar == null) {
                                b bVar2 = new b(cursorRawQuery.getString(columnIndexOrThrow2));
                                map.put(string, bVar2);
                                bVar = bVar2;
                            }
                            String string2 = cursorRawQuery.getString(columnIndexOrThrow3);
                            if (string2 != null) {
                                Map<String, String> map2 = bVar.f2452b;
                                byte[] blob = cursorRawQuery.getBlob(columnIndexOrThrow4);
                                if (blob == null) {
                                    str = null;
                                } else {
                                    try {
                                        str = new String(a(blob), "UTF-8");
                                    } catch (UnsupportedEncodingException e2) {
                                        throw new RuntimeException(e2);
                                    }
                                }
                                map2.put(string2, str);
                            }
                        } while (cursorRawQuery.moveToNext());
                        c4.a(cursorRawQuery);
                        return map;
                    }
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorRawQuery;
                    c4.a(cursor);
                    throw th;
                }
            }
            c4.a(cursorRawQuery);
            return map;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // com.amazon.identity.auth.device.c1
    public final synchronized HashMap a(String str, List list) {
        HashMap map = new HashMap();
        if (list != null && !list.isEmpty()) {
            Map map2 = (Map) ((HashMap) e()).get(str);
            if (map2 == null) {
                return map;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                map.put(str2, (String) map2.get(str2));
            }
            return map;
        }
        return map;
    }

    @Override // com.amazon.identity.auth.device.c1
    public final synchronized HashSet a(String str) {
        HashSet hashSet = new HashSet();
        if (str == null) {
            return hashSet;
        }
        b bVar = (b) ((HashMap) d()).get(str);
        if (bVar == null) {
            return hashSet;
        }
        for (Map.Entry<String, String> entry : bVar.f2452b.entrySet()) {
            if (entry.getKey().startsWith("actor/")) {
                hashSet.add(entry.getValue());
            }
        }
        return hashSet;
    }

    @Override // com.amazon.identity.auth.device.c1
    public final synchronized Set<String> a() {
        HashSet hashSet;
        try {
            Map<String, b> mapD = d();
            hashSet = new HashSet();
            Iterator it = ((HashMap) mapD).entrySet().iterator();
            while (it.hasNext()) {
                hashSet.add((String) ((Map.Entry) it.next()).getKey());
            }
        } catch (Throwable th) {
            throw th;
        }
        return Collections.unmodifiableSet(hashSet);
    }

    @Override // com.amazon.identity.auth.device.c1
    public final synchronized boolean a(String str, String str2) {
        boolean zA;
        SQLiteDatabase sQLiteDatabaseA = null;
        try {
            sQLiteDatabaseA = m.a(this.f2547b);
            sQLiteDatabaseA.beginTransaction();
            zA = a(sQLiteDatabaseA, str, str2);
            if (zA) {
                sQLiteDatabaseA.setTransactionSuccessful();
            }
            a(sQLiteDatabaseA);
        } catch (Throwable th) {
            a(sQLiteDatabaseA);
            throw th;
        }
        return zA;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0078 A[Catch: all -> 0x0040, SQLiteConstraintException -> 0x0088, TRY_LEAVE, TryCatch #6 {SQLiteConstraintException -> 0x0088, all -> 0x0040, blocks: (B:5:0x0009, B:35:0x0078, B:8:0x000f, B:11:0x0021, B:15:0x0030, B:17:0x0036, B:23:0x0045, B:26:0x005a, B:29:0x0060, B:31:0x0068, B:32:0x0072, B:41:0x0082, B:42:0x0087), top: B:60:0x0009, inners: #2 }] */
    @Override // com.amazon.identity.auth.device.c1
    public final synchronized boolean a(String str, String str2, String str3) {
        boolean z2;
        SQLiteDatabase sQLiteDatabase = null;
        bArrD = null;
        bArrD = null;
        byte[] bArrD = null;
        sQLiteDatabase = null;
        try {
            try {
                try {
                    SQLiteDatabase sQLiteDatabaseA = m.a(this.f2547b);
                    try {
                        sQLiteDatabaseA.beginTransaction();
                        if (str2 != null) {
                            ContentValues contentValues = new ContentValues();
                            contentValues.put("device_data_namespace", str);
                            contentValues.put("device_data_key", str2);
                            if (str3 != null) {
                                try {
                                    byte[] bytes = str3.getBytes("UTF-8");
                                    AESCipher aESCipherA = a(false);
                                    if (aESCipherA != null && bytes != null && (bArrD = aESCipherA.d(bytes)) == null) {
                                        o7.a("LocalDataStorageV2", "The encrypt result is null. This should not happen!", "EncryptionFailure:encryptCBCModeReturnNull");
                                    }
                                } catch (UnsupportedEncodingException e2) {
                                    throw new RuntimeException(e2);
                                }
                            }
                            contentValues.put("device_data_value", bArrD);
                            if (c4.a(sQLiteDatabaseA, "device_data", contentValues, "device_data_namespace = ? and device_data_key = ?", new String[]{str, str2})) {
                                HashMap map = this.f2548c;
                                if (map != null && str3 != null) {
                                    Map map2 = (Map) map.get(str);
                                    if (map2 == null) {
                                        map2 = new HashMap();
                                        this.f2548c.put(str, map2);
                                    }
                                    map2.put(str2, str3);
                                }
                                z2 = true;
                            }
                            if (z2) {
                                sQLiteDatabaseA.setTransactionSuccessful();
                            }
                            a(sQLiteDatabaseA);
                            return z2;
                        }
                        z2 = false;
                        if (z2) {
                            sQLiteDatabaseA.setTransactionSuccessful();
                        }
                        a(sQLiteDatabaseA);
                        return z2;
                    } catch (SQLiteConstraintException unused) {
                        sQLiteDatabase = sQLiteDatabaseA;
                        o7.a("LocalDataStorageV2", "Cannot set device data since it violated a uniqueness constraint");
                        a(sQLiteDatabase);
                        return false;
                    } catch (Throwable th) {
                        th = th;
                        sQLiteDatabase = sQLiteDatabaseA;
                        a(sQLiteDatabase);
                        throw th;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (SQLiteConstraintException unused2) {
        }
    }

    @Override // com.amazon.identity.auth.device.c1
    public final synchronized boolean a(String str, String str2, HashMap map) {
        boolean zA;
        SQLiteDatabase sQLiteDatabaseA = null;
        try {
            try {
                sQLiteDatabaseA = m.a(this.f2547b);
                sQLiteDatabaseA.beginTransaction();
                zA = a(sQLiteDatabaseA, str, str2, map);
                if (zA) {
                    sQLiteDatabaseA.setTransactionSuccessful();
                }
                a(sQLiteDatabaseA);
            } catch (SQLiteConstraintException e2) {
                o7.a("LocalDataStorageV2", "Cannot add account due to ", e2);
                a(sQLiteDatabaseA);
                return false;
            }
        } catch (Throwable th) {
            a(sQLiteDatabaseA);
            throw th;
        }
        return zA;
    }

    @Override // com.amazon.identity.auth.device.c1
    public final synchronized boolean a(String str, String str2, HashMap map, ArrayList arrayList) {
        SQLiteDatabase sQLiteDatabaseA = null;
        try {
            try {
                sQLiteDatabaseA = m.a(this.f2547b);
                sQLiteDatabaseA.beginTransaction();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    String str3 = (String) it.next();
                    if (str3 != null && a(sQLiteDatabaseA, str3)) {
                        HashMap map2 = this.f2549d;
                        if (map2 != null) {
                            map2.remove(str3);
                        }
                    }
                    a(sQLiteDatabaseA);
                    return false;
                }
                boolean zA = a(sQLiteDatabaseA, str, str2, map);
                if (zA) {
                    sQLiteDatabaseA.setTransactionSuccessful();
                }
                a(sQLiteDatabaseA);
                return zA;
            } catch (SQLiteConstraintException e2) {
                o7.a("LocalDataStorageV2", "Cannot replace accounts due to ", e2);
                a(sQLiteDatabaseA);
                return false;
            }
        } catch (Throwable th) {
            a(sQLiteDatabaseA);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0082  */
    @Override // com.amazon.identity.auth.device.c1
    public final synchronized boolean a(String str, HashMap map) {
        boolean z2;
        byte[] bArrD;
        SQLiteDatabase sQLiteDatabase = null;
        try {
            try {
                try {
                    SQLiteDatabase sQLiteDatabaseA = m.a(this.f2547b);
                    try {
                        sQLiteDatabaseA.beginTransaction();
                        Iterator it = map.entrySet().iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z2 = true;
                                break;
                            }
                            Map.Entry entry = (Map.Entry) it.next();
                            String str2 = (String) entry.getKey();
                            String str3 = (String) entry.getValue();
                            if (str != null && str2 != null) {
                                if (this.f2549d == null) {
                                    this.f2549d = c(sQLiteDatabaseA);
                                }
                                if (((b) this.f2549d.get(str)) != null) {
                                    ContentValues contentValues = new ContentValues();
                                    contentValues.put("account_data_directed_id", str);
                                    contentValues.put("account_data_key", str2);
                                    if (str3 == null) {
                                        bArrD = null;
                                    } else {
                                        try {
                                            byte[] bytes = str3.getBytes("UTF-8");
                                            AESCipher aESCipherA = a(false);
                                            if (aESCipherA == null || bytes == null) {
                                                bArrD = null;
                                            } else {
                                                bArrD = aESCipherA.d(bytes);
                                                if (bArrD == null) {
                                                    o7.a("LocalDataStorageV2", "The encrypt result is null. This should not happen!", "EncryptionFailure:encryptCBCModeReturnNull");
                                                }
                                            }
                                        } catch (UnsupportedEncodingException e2) {
                                            throw new RuntimeException(e2);
                                        }
                                    }
                                    contentValues.put("account_data_value", bArrD);
                                    if (c4.a(sQLiteDatabaseA, "account_data", contentValues, "account_data_directed_id = ? and account_data_key = ?", new String[]{str, str2})) {
                                        HashMap map2 = this.f2549d;
                                        b bVar = map2 == null ? null : (b) map2.get(str);
                                        if (bVar != null) {
                                            bVar.f2452b.put(str2, str3);
                                        }
                                    }
                                }
                            }
                            z2 = false;
                            break;
                        }
                        if (z2) {
                            sQLiteDatabaseA.setTransactionSuccessful();
                        }
                        a(sQLiteDatabaseA);
                        return z2;
                    } catch (SQLiteConstraintException e3) {
                        e = e3;
                        sQLiteDatabase = sQLiteDatabaseA;
                        o7.a("LocalDataStorageV2", "Cannot set data due to: ", e);
                        a(sQLiteDatabase);
                        return false;
                    } catch (Throwable th) {
                        th = th;
                        sQLiteDatabase = sQLiteDatabaseA;
                        a(sQLiteDatabase);
                        throw th;
                    }
                } catch (SQLiteConstraintException e4) {
                    e = e4;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0075  */
    @Override // com.amazon.identity.auth.device.c1
    public final synchronized boolean a(String str, Map<String, String> map) {
        byte[] bArrD;
        if (TextUtils.isEmpty(str) || map.isEmpty()) {
            return false;
        }
        SQLiteDatabase sQLiteDatabase = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseA = m.a(this.f2547b);
                try {
                    sQLiteDatabaseA.beginTransaction();
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        String key = entry.getKey();
                        String value = entry.getValue();
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("device_data_namespace", str);
                        contentValues.put("device_data_key", key);
                        if (value == null) {
                            bArrD = null;
                        } else {
                            try {
                                byte[] bytes = value.getBytes("UTF-8");
                                AESCipher aESCipherA = a(false);
                                if (aESCipherA == null || bytes == null) {
                                    bArrD = null;
                                } else {
                                    bArrD = aESCipherA.d(bytes);
                                    if (bArrD == null) {
                                        o7.a("LocalDataStorageV2", "The encrypt result is null. This should not happen!", "EncryptionFailure:encryptCBCModeReturnNull");
                                    }
                                }
                            } catch (UnsupportedEncodingException e2) {
                                throw new RuntimeException(e2);
                            }
                        }
                        contentValues.put("device_data_value", bArrD);
                        if (!c4.a(sQLiteDatabaseA, "device_data", contentValues, "device_data_namespace = ? and device_data_key = ?", new String[]{str, key})) {
                            throw new SQLiteException("Failed to update db!");
                        }
                    }
                    sQLiteDatabaseA.setTransactionSuccessful();
                    for (Map.Entry<String, String> entry2 : map.entrySet()) {
                        String key2 = entry2.getKey();
                        String value2 = entry2.getValue();
                        HashMap map2 = this.f2548c;
                        if (map2 != null && key2 != null && value2 != null) {
                            Map map3 = (Map) map2.get(str);
                            if (map3 == null) {
                                map3 = new HashMap();
                                this.f2548c.put(str, map3);
                            }
                            map3.put(key2, value2);
                        }
                    }
                    a(sQLiteDatabaseA);
                    return true;
                } catch (SQLiteException e3) {
                    e = e3;
                    sQLiteDatabase = sQLiteDatabaseA;
                    o7.a("LocalDataStorageV2", "Cannot set device data!", e);
                    a(sQLiteDatabase);
                    return false;
                } catch (Throwable th) {
                    th = th;
                    sQLiteDatabase = sQLiteDatabaseA;
                    a(sQLiteDatabase);
                    throw th;
                }
            } catch (SQLiteException e4) {
                e = e4;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // com.amazon.identity.auth.device.c1
    public final synchronized String b(String str, String str2) {
        if (str == null || str2 == null) {
            return null;
        }
        b bVar = (b) ((HashMap) d()).get(str);
        if (bVar == null) {
            return null;
        }
        return bVar.f2452b.get(str2);
    }

    @Override // com.amazon.identity.auth.device.c1
    public final synchronized HashSet b() {
        HashSet hashSet;
        Map<String, b> mapD = d();
        hashSet = new HashSet();
        Iterator it = ((HashMap) mapD).values().iterator();
        while (it.hasNext()) {
            hashSet.add(((b) it.next()).f2451a);
        }
        return hashSet;
    }

    @Override // com.amazon.identity.auth.device.c1
    public final synchronized boolean b(String str) {
        boolean z2;
        SQLiteDatabase sQLiteDatabaseA = null;
        try {
            sQLiteDatabaseA = m.a(this.f2547b);
            sQLiteDatabaseA.beginTransaction();
            if (str != null && a(sQLiteDatabaseA, str)) {
                HashMap map = this.f2549d;
                if (map != null) {
                    map.remove(str);
                }
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                sQLiteDatabaseA.setTransactionSuccessful();
            }
            a(sQLiteDatabaseA);
        } catch (Throwable th) {
            a(sQLiteDatabaseA);
            throw th;
        }
        return z2;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0062  */
    /* JADX WARN: Code duplicated, block: B:44:0x0092  */
    @Override // com.amazon.identity.auth.device.c1
    public final synchronized boolean b(String str, String str2, String str3) {
        boolean z2;
        byte[] bArrD;
        SQLiteDatabase sQLiteDatabase = null;
        b bVar = null;
        sQLiteDatabase = null;
        try {
            try {
                try {
                    SQLiteDatabase sQLiteDatabaseA = m.a(this.f2547b);
                    try {
                        sQLiteDatabaseA.beginTransaction();
                        if (str == null || str2 == null) {
                            z2 = false;
                        } else {
                            if (this.f2549d == null) {
                                this.f2549d = c(sQLiteDatabaseA);
                            }
                            if (((b) this.f2549d.get(str)) != null) {
                                ContentValues contentValues = new ContentValues();
                                contentValues.put("account_data_directed_id", str);
                                contentValues.put("account_data_key", str2);
                                if (str3 == null) {
                                    bArrD = null;
                                } else {
                                    try {
                                        byte[] bytes = str3.getBytes("UTF-8");
                                        AESCipher aESCipherA = a(false);
                                        if (aESCipherA == null || bytes == null) {
                                            bArrD = null;
                                        } else {
                                            bArrD = aESCipherA.d(bytes);
                                            if (bArrD == null) {
                                                o7.a("LocalDataStorageV2", "The encrypt result is null. This should not happen!", "EncryptionFailure:encryptCBCModeReturnNull");
                                            }
                                        }
                                    } catch (UnsupportedEncodingException e2) {
                                        throw new RuntimeException(e2);
                                    }
                                }
                                contentValues.put("account_data_value", bArrD);
                                if (c4.a(sQLiteDatabaseA, "account_data", contentValues, "account_data_directed_id = ? and account_data_key = ?", new String[]{str, str2})) {
                                    HashMap map = this.f2549d;
                                    if (map != null) {
                                        bVar = (b) map.get(str);
                                    }
                                    if (bVar != null) {
                                        bVar.f2452b.put(str2, str3);
                                    }
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                            } else {
                                z2 = false;
                            }
                        }
                        if (z2) {
                            sQLiteDatabaseA.setTransactionSuccessful();
                        }
                        a(sQLiteDatabaseA);
                        return z2;
                    } catch (SQLiteConstraintException e3) {
                        e = e3;
                        sQLiteDatabase = sQLiteDatabaseA;
                        o7.a("LocalDataStorageV2", "Cannot set data due to: ", e);
                        a(sQLiteDatabase);
                        return false;
                    } catch (Throwable th) {
                        th = th;
                        sQLiteDatabase = sQLiteDatabaseA;
                        a(sQLiteDatabase);
                        throw th;
                    }
                } catch (SQLiteConstraintException e4) {
                    e = e4;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }

    @Override // com.amazon.identity.auth.device.c1
    public final synchronized String c(String str, String str2) {
        if (str2 == null) {
            return null;
        }
        Map map = (Map) ((HashMap) e()).get(str);
        if (map == null) {
            return null;
        }
        return (String) map.get(str2);
    }

    @Override // com.amazon.identity.auth.device.c1
    public final synchronized HashSet c(String str) {
        try {
            HashSet hashSet = new HashSet();
            if (TextUtils.isEmpty(str)) {
                return hashSet;
            }
            b bVar = (b) ((HashMap) d()).get(str);
            if (bVar == null) {
                return hashSet;
            }
            for (String str2 : bVar.f2452b.keySet()) {
                if (str2.contains("token") || str2.contains("cookie")) {
                    hashSet.add(str2);
                }
            }
            return hashSet;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final Map<String, b> d() {
        if (this.f2549d == null) {
            try {
                HashMap mapC = c(this.f2547b.getReadableDatabase());
                this.f2547b.close();
                this.f2549d = mapC;
            } catch (Throwable th) {
                this.f2547b.close();
                throw th;
            }
        }
        return this.f2549d;
    }

    public final Map<String, Map<String, String>> e() throws Throwable {
        String str;
        if (this.f2548c == null) {
            HashMap map = new HashMap();
            Cursor cursor = null;
            try {
                Cursor cursorQuery = this.f2547b.getReadableDatabase().query("device_data", new String[]{"device_data_namespace", "device_data_key", "device_data_value"}, null, null, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow("device_data_namespace");
                            int columnIndexOrThrow2 = cursorQuery.getColumnIndexOrThrow("device_data_key");
                            int columnIndexOrThrow3 = cursorQuery.getColumnIndexOrThrow("device_data_value");
                            do {
                                String string = cursorQuery.getString(columnIndexOrThrow);
                                Map map2 = (Map) map.get(string);
                                if (map2 == null) {
                                    map2 = new HashMap();
                                    map.put(string, map2);
                                }
                                String string2 = cursorQuery.getString(columnIndexOrThrow2);
                                if (string2 != null) {
                                    byte[] blob = cursorQuery.getBlob(columnIndexOrThrow3);
                                    if (blob == null) {
                                        str = null;
                                    } else {
                                        try {
                                            str = new String(a(blob), "UTF-8");
                                        } catch (UnsupportedEncodingException e2) {
                                            throw new RuntimeException(e2);
                                        }
                                    }
                                    map2.put(string2, str);
                                }
                            } while (cursorQuery.moveToNext());
                        }
                    } catch (Throwable th) {
                        th = th;
                        cursor = cursorQuery;
                        c4.a(cursor);
                        this.f2547b.close();
                        throw th;
                    }
                }
                c4.a(cursorQuery);
                this.f2547b.close();
                this.f2548c = map;
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return this.f2548c;
    }
}
