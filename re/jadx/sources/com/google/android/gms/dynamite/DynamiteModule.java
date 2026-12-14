package com.google.android.gms.dynamite;

import android.content.ContentProviderClient;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.NonNull;
import com.amazon.rabbit.android.scanner.scannerview.ScanConstantsKt;
import com.amazonaws.services.s3.model.InstructionFileId;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.CrashUtils;
import com.google.android.gms.common.util.DynamiteApi;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import dalvik.system.DelegateLastClassLoader;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes8.dex */
public final class DynamiteModule {
    public static final int LOCAL = -1;
    public static final int NONE = 0;
    public static final int NO_SELECTION = 0;
    public static final int REMOTE = 1;
    private static Boolean zzc = null;
    private static String zzd = null;
    private static boolean zze = false;
    private static int zzf = -1;
    private static Boolean zzg;
    private static zzp zzl;
    private static zzq zzm;
    public final Context zzk;
    private static final ThreadLocal zzh = new ThreadLocal();
    private static final ThreadLocal zzi = new zze();
    private static final VersionPolicy.IVersions zzj = new zzf();

    @NonNull
    public static final VersionPolicy PREFER_REMOTE = new zzg();

    @NonNull
    public static final VersionPolicy PREFER_LOCAL = new zzh();

    @NonNull
    public static final VersionPolicy PREFER_REMOTE_VERSION_NO_FORCE_STAGING = new zzi();

    @NonNull
    public static final VersionPolicy PREFER_HIGHEST_OR_LOCAL_VERSION = new zzj();

    @NonNull
    public static final VersionPolicy PREFER_HIGHEST_OR_LOCAL_VERSION_NO_FORCE_STAGING = new zzk();

    @NonNull
    public static final VersionPolicy PREFER_HIGHEST_OR_REMOTE_VERSION = new zzl();

    @NonNull
    public static final VersionPolicy zza = new zzm();

    @NonNull
    public static final VersionPolicy zzb = new zzc();

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
    @DynamiteApi
    public static class DynamiteLoaderClassLoader {

        @NonNull
        public static ClassLoader sClassLoader;
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
    public static class LoadingException extends Exception {
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
    public interface VersionPolicy {

        /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
        public interface IVersions {
            int zza(@NonNull Context context, @NonNull String str, boolean z2) throws LoadingException;

            int zzb(@NonNull Context context, @NonNull String str);
        }

        /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
        public static class SelectionResult {
            public int localVersion = 0;
            public int remoteVersion = 0;
            public int selection = 0;
        }

        @NonNull
        SelectionResult selectModule(@NonNull Context context, @NonNull String str, @NonNull IVersions iVersions) throws LoadingException;
    }

    public DynamiteModule(Context context) {
        Preconditions.checkNotNull(context);
        this.zzk = context;
    }

    public static int getLocalVersion(@NonNull Context context, @NonNull String str) {
        try {
            ClassLoader classLoader = context.getApplicationContext().getClassLoader();
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 61);
            sb.append("com.google.android.gms.dynamite.descriptors.");
            sb.append(str);
            sb.append(".ModuleDescriptor");
            Class<?> clsLoadClass = classLoader.loadClass(sb.toString());
            Field declaredField = clsLoadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = clsLoadClass.getDeclaredField("MODULE_VERSION");
            if (Objects.equal(declaredField.get(null), str)) {
                return declaredField2.getInt(null);
            }
            String strValueOf = String.valueOf(declaredField.get(null));
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 50 + String.valueOf(str).length() + 1);
            sb2.append("Module descriptor id '");
            sb2.append(strValueOf);
            sb2.append("' didn't match expected id '");
            sb2.append(str);
            sb2.append("'");
            Log.e("DynamiteModule", sb2.toString());
            return 0;
        } catch (ClassNotFoundException unused) {
            StringBuilder sb3 = new StringBuilder(String.valueOf(str).length() + 45);
            sb3.append("Local module descriptor class for ");
            sb3.append(str);
            sb3.append(" not found.");
            Log.w("DynamiteModule", sb3.toString());
            return 0;
        } catch (Exception e2) {
            Log.e("DynamiteModule", "Failed to load module descriptor class: ".concat(String.valueOf(e2.getMessage())));
            return 0;
        }
    }

    public static int getRemoteVersion(@NonNull Context context, @NonNull String str) {
        return zza(context, str, false);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0260 A[Catch: all -> 0x0168, LoadingException -> 0x016d, RemoteException -> 0x0172, TryCatch #8 {RemoteException -> 0x0172, LoadingException -> 0x016d, all -> 0x0168, blocks: (B:33:0x00ec, B:39:0x00f8, B:41:0x00ff, B:42:0x0132, B:46:0x0138, B:48:0x0140, B:50:0x0144, B:51:0x0150, B:58:0x015b, B:66:0x018a, B:68:0x0192, B:69:0x0199, B:70:0x01a0, B:65:0x0177, B:73:0x01a3, B:74:0x01a4, B:75:0x01ab, B:76:0x01ac, B:77:0x01b3, B:80:0x01b6, B:81:0x01b7, B:83:0x01ee, B:85:0x0201, B:87:0x0209, B:93:0x0241, B:95:0x0247, B:96:0x0250, B:97:0x0257, B:88:0x0218, B:89:0x021f, B:91:0x0222, B:92:0x0232, B:98:0x0258, B:99:0x025f, B:100:0x0260, B:101:0x0267, B:107:0x0273, B:52:0x0151, B:56:0x0158, B:43:0x0133, B:44:0x0135, B:34:0x00ed, B:36:0x00f3, B:37:0x00f5, B:104:0x026a, B:105:0x0271), top: B:156:0x00ec, inners: #2, #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:104:0x026a A[Catch: all -> 0x0268, TRY_ENTER, TryCatch #6 {, blocks: (B:34:0x00ed, B:36:0x00f3, B:37:0x00f5, B:104:0x026a, B:105:0x0271), top: B:154:0x00ed, outer: #8 }] */
    /* JADX WARN: Code duplicated, block: B:124:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:125:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:128:0x02db  */
    /* JADX WARN: Code duplicated, block: B:133:0x02ec A[Catch: all -> 0x00c0, TryCatch #1 {all -> 0x00c0, blocks: (B:5:0x0042, B:9:0x00b9, B:16:0x00c5, B:19:0x00cb, B:31:0x00e8, B:108:0x0274, B:109:0x027e, B:117:0x028d, B:119:0x02b5, B:121:0x02c4, B:131:0x02e4, B:132:0x02eb, B:112:0x0281, B:113:0x0282, B:114:0x0289, B:133:0x02ec, B:134:0x030c, B:135:0x030d, B:136:0x035e), top: B:148:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:151:0x0133 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:153:0x00e8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:154:0x00ed A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:19:0x00cb A[Catch: all -> 0x00c0, TRY_LEAVE, TryCatch #1 {all -> 0x00c0, blocks: (B:5:0x0042, B:9:0x00b9, B:16:0x00c5, B:19:0x00cb, B:31:0x00e8, B:108:0x0274, B:109:0x027e, B:117:0x028d, B:119:0x02b5, B:121:0x02c4, B:131:0x02e4, B:132:0x02eb, B:112:0x0281, B:113:0x0282, B:114:0x0289, B:133:0x02ec, B:134:0x030c, B:135:0x030d, B:136:0x035e), top: B:148:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:23:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:26:0x00de  */
    /* JADX WARN: Code duplicated, block: B:29:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:36:0x00f3 A[Catch: all -> 0x0268, TryCatch #6 {, blocks: (B:34:0x00ed, B:36:0x00f3, B:37:0x00f5, B:104:0x026a, B:105:0x0271), top: B:154:0x00ed, outer: #8 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00f8 A[Catch: all -> 0x0168, LoadingException -> 0x016d, RemoteException -> 0x0172, TRY_ENTER, TryCatch #8 {RemoteException -> 0x0172, LoadingException -> 0x016d, all -> 0x0168, blocks: (B:33:0x00ec, B:39:0x00f8, B:41:0x00ff, B:42:0x0132, B:46:0x0138, B:48:0x0140, B:50:0x0144, B:51:0x0150, B:58:0x015b, B:66:0x018a, B:68:0x0192, B:69:0x0199, B:70:0x01a0, B:65:0x0177, B:73:0x01a3, B:74:0x01a4, B:75:0x01ab, B:76:0x01ac, B:77:0x01b3, B:80:0x01b6, B:81:0x01b7, B:83:0x01ee, B:85:0x0201, B:87:0x0209, B:93:0x0241, B:95:0x0247, B:96:0x0250, B:97:0x0257, B:88:0x0218, B:89:0x021f, B:91:0x0222, B:92:0x0232, B:98:0x0258, B:99:0x025f, B:100:0x0260, B:101:0x0267, B:107:0x0273, B:52:0x0151, B:56:0x0158, B:43:0x0133, B:44:0x0135, B:34:0x00ed, B:36:0x00f3, B:37:0x00f5, B:104:0x026a, B:105:0x0271), top: B:156:0x00ec, inners: #2, #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00ff A[Catch: all -> 0x0168, LoadingException -> 0x016d, RemoteException -> 0x0172, TryCatch #8 {RemoteException -> 0x0172, LoadingException -> 0x016d, all -> 0x0168, blocks: (B:33:0x00ec, B:39:0x00f8, B:41:0x00ff, B:42:0x0132, B:46:0x0138, B:48:0x0140, B:50:0x0144, B:51:0x0150, B:58:0x015b, B:66:0x018a, B:68:0x0192, B:69:0x0199, B:70:0x01a0, B:65:0x0177, B:73:0x01a3, B:74:0x01a4, B:75:0x01ab, B:76:0x01ac, B:77:0x01b3, B:80:0x01b6, B:81:0x01b7, B:83:0x01ee, B:85:0x0201, B:87:0x0209, B:93:0x0241, B:95:0x0247, B:96:0x0250, B:97:0x0257, B:88:0x0218, B:89:0x021f, B:91:0x0222, B:92:0x0232, B:98:0x0258, B:99:0x025f, B:100:0x0260, B:101:0x0267, B:107:0x0273, B:52:0x0151, B:56:0x0158, B:43:0x0133, B:44:0x0135, B:34:0x00ed, B:36:0x00f3, B:37:0x00f5, B:104:0x026a, B:105:0x0271), top: B:156:0x00ec, inners: #2, #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x0138 A[Catch: all -> 0x0168, LoadingException -> 0x016d, RemoteException -> 0x0172, TRY_ENTER, TryCatch #8 {RemoteException -> 0x0172, LoadingException -> 0x016d, all -> 0x0168, blocks: (B:33:0x00ec, B:39:0x00f8, B:41:0x00ff, B:42:0x0132, B:46:0x0138, B:48:0x0140, B:50:0x0144, B:51:0x0150, B:58:0x015b, B:66:0x018a, B:68:0x0192, B:69:0x0199, B:70:0x01a0, B:65:0x0177, B:73:0x01a3, B:74:0x01a4, B:75:0x01ab, B:76:0x01ac, B:77:0x01b3, B:80:0x01b6, B:81:0x01b7, B:83:0x01ee, B:85:0x0201, B:87:0x0209, B:93:0x0241, B:95:0x0247, B:96:0x0250, B:97:0x0257, B:88:0x0218, B:89:0x021f, B:91:0x0222, B:92:0x0232, B:98:0x0258, B:99:0x025f, B:100:0x0260, B:101:0x0267, B:107:0x0273, B:52:0x0151, B:56:0x0158, B:43:0x0133, B:44:0x0135, B:34:0x00ed, B:36:0x00f3, B:37:0x00f5, B:104:0x026a, B:105:0x0271), top: B:156:0x00ec, inners: #2, #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x01ac A[Catch: all -> 0x0168, LoadingException -> 0x016d, RemoteException -> 0x0172, TryCatch #8 {RemoteException -> 0x0172, LoadingException -> 0x016d, all -> 0x0168, blocks: (B:33:0x00ec, B:39:0x00f8, B:41:0x00ff, B:42:0x0132, B:46:0x0138, B:48:0x0140, B:50:0x0144, B:51:0x0150, B:58:0x015b, B:66:0x018a, B:68:0x0192, B:69:0x0199, B:70:0x01a0, B:65:0x0177, B:73:0x01a3, B:74:0x01a4, B:75:0x01ab, B:76:0x01ac, B:77:0x01b3, B:80:0x01b6, B:81:0x01b7, B:83:0x01ee, B:85:0x0201, B:87:0x0209, B:93:0x0241, B:95:0x0247, B:96:0x0250, B:97:0x0257, B:88:0x0218, B:89:0x021f, B:91:0x0222, B:92:0x0232, B:98:0x0258, B:99:0x025f, B:100:0x0260, B:101:0x0267, B:107:0x0273, B:52:0x0151, B:56:0x0158, B:43:0x0133, B:44:0x0135, B:34:0x00ed, B:36:0x00f3, B:37:0x00f5, B:104:0x026a, B:105:0x0271), top: B:156:0x00ec, inners: #2, #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x01b7 A[Catch: all -> 0x0168, LoadingException -> 0x016d, RemoteException -> 0x0172, TryCatch #8 {RemoteException -> 0x0172, LoadingException -> 0x016d, all -> 0x0168, blocks: (B:33:0x00ec, B:39:0x00f8, B:41:0x00ff, B:42:0x0132, B:46:0x0138, B:48:0x0140, B:50:0x0144, B:51:0x0150, B:58:0x015b, B:66:0x018a, B:68:0x0192, B:69:0x0199, B:70:0x01a0, B:65:0x0177, B:73:0x01a3, B:74:0x01a4, B:75:0x01ab, B:76:0x01ac, B:77:0x01b3, B:80:0x01b6, B:81:0x01b7, B:83:0x01ee, B:85:0x0201, B:87:0x0209, B:93:0x0241, B:95:0x0247, B:96:0x0250, B:97:0x0257, B:88:0x0218, B:89:0x021f, B:91:0x0222, B:92:0x0232, B:98:0x0258, B:99:0x025f, B:100:0x0260, B:101:0x0267, B:107:0x0273, B:52:0x0151, B:56:0x0158, B:43:0x0133, B:44:0x0135, B:34:0x00ed, B:36:0x00f3, B:37:0x00f5, B:104:0x026a, B:105:0x0271), top: B:156:0x00ec, inners: #2, #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x01ee A[Catch: all -> 0x0168, LoadingException -> 0x016d, RemoteException -> 0x0172, TryCatch #8 {RemoteException -> 0x0172, LoadingException -> 0x016d, all -> 0x0168, blocks: (B:33:0x00ec, B:39:0x00f8, B:41:0x00ff, B:42:0x0132, B:46:0x0138, B:48:0x0140, B:50:0x0144, B:51:0x0150, B:58:0x015b, B:66:0x018a, B:68:0x0192, B:69:0x0199, B:70:0x01a0, B:65:0x0177, B:73:0x01a3, B:74:0x01a4, B:75:0x01ab, B:76:0x01ac, B:77:0x01b3, B:80:0x01b6, B:81:0x01b7, B:83:0x01ee, B:85:0x0201, B:87:0x0209, B:93:0x0241, B:95:0x0247, B:96:0x0250, B:97:0x0257, B:88:0x0218, B:89:0x021f, B:91:0x0222, B:92:0x0232, B:98:0x0258, B:99:0x025f, B:100:0x0260, B:101:0x0267, B:107:0x0273, B:52:0x0151, B:56:0x0158, B:43:0x0133, B:44:0x0135, B:34:0x00ed, B:36:0x00f3, B:37:0x00f5, B:104:0x026a, B:105:0x0271), top: B:156:0x00ec, inners: #2, #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0201 A[Catch: all -> 0x0168, LoadingException -> 0x016d, RemoteException -> 0x0172, TryCatch #8 {RemoteException -> 0x0172, LoadingException -> 0x016d, all -> 0x0168, blocks: (B:33:0x00ec, B:39:0x00f8, B:41:0x00ff, B:42:0x0132, B:46:0x0138, B:48:0x0140, B:50:0x0144, B:51:0x0150, B:58:0x015b, B:66:0x018a, B:68:0x0192, B:69:0x0199, B:70:0x01a0, B:65:0x0177, B:73:0x01a3, B:74:0x01a4, B:75:0x01ab, B:76:0x01ac, B:77:0x01b3, B:80:0x01b6, B:81:0x01b7, B:83:0x01ee, B:85:0x0201, B:87:0x0209, B:93:0x0241, B:95:0x0247, B:96:0x0250, B:97:0x0257, B:88:0x0218, B:89:0x021f, B:91:0x0222, B:92:0x0232, B:98:0x0258, B:99:0x025f, B:100:0x0260, B:101:0x0267, B:107:0x0273, B:52:0x0151, B:56:0x0158, B:43:0x0133, B:44:0x0135, B:34:0x00ed, B:36:0x00f3, B:37:0x00f5, B:104:0x026a, B:105:0x0271), top: B:156:0x00ec, inners: #2, #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0209 A[Catch: all -> 0x0168, LoadingException -> 0x016d, RemoteException -> 0x0172, TryCatch #8 {RemoteException -> 0x0172, LoadingException -> 0x016d, all -> 0x0168, blocks: (B:33:0x00ec, B:39:0x00f8, B:41:0x00ff, B:42:0x0132, B:46:0x0138, B:48:0x0140, B:50:0x0144, B:51:0x0150, B:58:0x015b, B:66:0x018a, B:68:0x0192, B:69:0x0199, B:70:0x01a0, B:65:0x0177, B:73:0x01a3, B:74:0x01a4, B:75:0x01ab, B:76:0x01ac, B:77:0x01b3, B:80:0x01b6, B:81:0x01b7, B:83:0x01ee, B:85:0x0201, B:87:0x0209, B:93:0x0241, B:95:0x0247, B:96:0x0250, B:97:0x0257, B:88:0x0218, B:89:0x021f, B:91:0x0222, B:92:0x0232, B:98:0x0258, B:99:0x025f, B:100:0x0260, B:101:0x0267, B:107:0x0273, B:52:0x0151, B:56:0x0158, B:43:0x0133, B:44:0x0135, B:34:0x00ed, B:36:0x00f3, B:37:0x00f5, B:104:0x026a, B:105:0x0271), top: B:156:0x00ec, inners: #2, #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x0218 A[Catch: all -> 0x0168, LoadingException -> 0x016d, RemoteException -> 0x0172, TryCatch #8 {RemoteException -> 0x0172, LoadingException -> 0x016d, all -> 0x0168, blocks: (B:33:0x00ec, B:39:0x00f8, B:41:0x00ff, B:42:0x0132, B:46:0x0138, B:48:0x0140, B:50:0x0144, B:51:0x0150, B:58:0x015b, B:66:0x018a, B:68:0x0192, B:69:0x0199, B:70:0x01a0, B:65:0x0177, B:73:0x01a3, B:74:0x01a4, B:75:0x01ab, B:76:0x01ac, B:77:0x01b3, B:80:0x01b6, B:81:0x01b7, B:83:0x01ee, B:85:0x0201, B:87:0x0209, B:93:0x0241, B:95:0x0247, B:96:0x0250, B:97:0x0257, B:88:0x0218, B:89:0x021f, B:91:0x0222, B:92:0x0232, B:98:0x0258, B:99:0x025f, B:100:0x0260, B:101:0x0267, B:107:0x0273, B:52:0x0151, B:56:0x0158, B:43:0x0133, B:44:0x0135, B:34:0x00ed, B:36:0x00f3, B:37:0x00f5, B:104:0x026a, B:105:0x0271), top: B:156:0x00ec, inners: #2, #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x0220 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x0222 A[Catch: all -> 0x0168, LoadingException -> 0x016d, RemoteException -> 0x0172, TryCatch #8 {RemoteException -> 0x0172, LoadingException -> 0x016d, all -> 0x0168, blocks: (B:33:0x00ec, B:39:0x00f8, B:41:0x00ff, B:42:0x0132, B:46:0x0138, B:48:0x0140, B:50:0x0144, B:51:0x0150, B:58:0x015b, B:66:0x018a, B:68:0x0192, B:69:0x0199, B:70:0x01a0, B:65:0x0177, B:73:0x01a3, B:74:0x01a4, B:75:0x01ab, B:76:0x01ac, B:77:0x01b3, B:80:0x01b6, B:81:0x01b7, B:83:0x01ee, B:85:0x0201, B:87:0x0209, B:93:0x0241, B:95:0x0247, B:96:0x0250, B:97:0x0257, B:88:0x0218, B:89:0x021f, B:91:0x0222, B:92:0x0232, B:98:0x0258, B:99:0x025f, B:100:0x0260, B:101:0x0267, B:107:0x0273, B:52:0x0151, B:56:0x0158, B:43:0x0133, B:44:0x0135, B:34:0x00ed, B:36:0x00f3, B:37:0x00f5, B:104:0x026a, B:105:0x0271), top: B:156:0x00ec, inners: #2, #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0232 A[Catch: all -> 0x0168, LoadingException -> 0x016d, RemoteException -> 0x0172, TryCatch #8 {RemoteException -> 0x0172, LoadingException -> 0x016d, all -> 0x0168, blocks: (B:33:0x00ec, B:39:0x00f8, B:41:0x00ff, B:42:0x0132, B:46:0x0138, B:48:0x0140, B:50:0x0144, B:51:0x0150, B:58:0x015b, B:66:0x018a, B:68:0x0192, B:69:0x0199, B:70:0x01a0, B:65:0x0177, B:73:0x01a3, B:74:0x01a4, B:75:0x01ab, B:76:0x01ac, B:77:0x01b3, B:80:0x01b6, B:81:0x01b7, B:83:0x01ee, B:85:0x0201, B:87:0x0209, B:93:0x0241, B:95:0x0247, B:96:0x0250, B:97:0x0257, B:88:0x0218, B:89:0x021f, B:91:0x0222, B:92:0x0232, B:98:0x0258, B:99:0x025f, B:100:0x0260, B:101:0x0267, B:107:0x0273, B:52:0x0151, B:56:0x0158, B:43:0x0133, B:44:0x0135, B:34:0x00ed, B:36:0x00f3, B:37:0x00f5, B:104:0x026a, B:105:0x0271), top: B:156:0x00ec, inners: #2, #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x0247 A[Catch: all -> 0x0168, LoadingException -> 0x016d, RemoteException -> 0x0172, TryCatch #8 {RemoteException -> 0x0172, LoadingException -> 0x016d, all -> 0x0168, blocks: (B:33:0x00ec, B:39:0x00f8, B:41:0x00ff, B:42:0x0132, B:46:0x0138, B:48:0x0140, B:50:0x0144, B:51:0x0150, B:58:0x015b, B:66:0x018a, B:68:0x0192, B:69:0x0199, B:70:0x01a0, B:65:0x0177, B:73:0x01a3, B:74:0x01a4, B:75:0x01ab, B:76:0x01ac, B:77:0x01b3, B:80:0x01b6, B:81:0x01b7, B:83:0x01ee, B:85:0x0201, B:87:0x0209, B:93:0x0241, B:95:0x0247, B:96:0x0250, B:97:0x0257, B:88:0x0218, B:89:0x021f, B:91:0x0222, B:92:0x0232, B:98:0x0258, B:99:0x025f, B:100:0x0260, B:101:0x0267, B:107:0x0273, B:52:0x0151, B:56:0x0158, B:43:0x0133, B:44:0x0135, B:34:0x00ed, B:36:0x00f3, B:37:0x00f5, B:104:0x026a, B:105:0x0271), top: B:156:0x00ec, inners: #2, #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0250 A[Catch: all -> 0x0168, LoadingException -> 0x016d, RemoteException -> 0x0172, TryCatch #8 {RemoteException -> 0x0172, LoadingException -> 0x016d, all -> 0x0168, blocks: (B:33:0x00ec, B:39:0x00f8, B:41:0x00ff, B:42:0x0132, B:46:0x0138, B:48:0x0140, B:50:0x0144, B:51:0x0150, B:58:0x015b, B:66:0x018a, B:68:0x0192, B:69:0x0199, B:70:0x01a0, B:65:0x0177, B:73:0x01a3, B:74:0x01a4, B:75:0x01ab, B:76:0x01ac, B:77:0x01b3, B:80:0x01b6, B:81:0x01b7, B:83:0x01ee, B:85:0x0201, B:87:0x0209, B:93:0x0241, B:95:0x0247, B:96:0x0250, B:97:0x0257, B:88:0x0218, B:89:0x021f, B:91:0x0222, B:92:0x0232, B:98:0x0258, B:99:0x025f, B:100:0x0260, B:101:0x0267, B:107:0x0273, B:52:0x0151, B:56:0x0158, B:43:0x0133, B:44:0x0135, B:34:0x00ed, B:36:0x00f3, B:37:0x00f5, B:104:0x026a, B:105:0x0271), top: B:156:0x00ec, inners: #2, #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x0258 A[Catch: all -> 0x0168, LoadingException -> 0x016d, RemoteException -> 0x0172, TryCatch #8 {RemoteException -> 0x0172, LoadingException -> 0x016d, all -> 0x0168, blocks: (B:33:0x00ec, B:39:0x00f8, B:41:0x00ff, B:42:0x0132, B:46:0x0138, B:48:0x0140, B:50:0x0144, B:51:0x0150, B:58:0x015b, B:66:0x018a, B:68:0x0192, B:69:0x0199, B:70:0x01a0, B:65:0x0177, B:73:0x01a3, B:74:0x01a4, B:75:0x01ab, B:76:0x01ac, B:77:0x01b3, B:80:0x01b6, B:81:0x01b7, B:83:0x01ee, B:85:0x0201, B:87:0x0209, B:93:0x0241, B:95:0x0247, B:96:0x0250, B:97:0x0257, B:88:0x0218, B:89:0x021f, B:91:0x0222, B:92:0x0232, B:98:0x0258, B:99:0x025f, B:100:0x0260, B:101:0x0267, B:107:0x0273, B:52:0x0151, B:56:0x0158, B:43:0x0133, B:44:0x0135, B:34:0x00ed, B:36:0x00f3, B:37:0x00f5, B:104:0x026a, B:105:0x0271), top: B:156:0x00ec, inners: #2, #4, #6 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r30v0, types: [com.google.android.gms.dynamite.DynamiteModule$VersionPolicy] */
    @NonNull
    public static DynamiteModule load(@NonNull Context context, @NonNull VersionPolicy versionPolicy, @NonNull String str) throws LoadingException {
        int i2;
        DynamiteModule dynamiteModuleZze;
        Cursor cursor;
        int i3;
        Boolean bool;
        zzp zzpVarZzg;
        int i4;
        IObjectWrapper iObjectWrapperZze;
        Object objUnwrap;
        zzn zznVar;
        zzq zzqVar;
        zzn zznVar2;
        boolean z2;
        IObjectWrapper iObjectWrapperZze2;
        Cursor cursor2;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            throw new LoadingException("null application Context");
        }
        ThreadLocal threadLocal = zzh;
        zzn zznVar3 = (zzn) threadLocal.get();
        zzn zznVar4 = new zzn();
        threadLocal.set(zznVar4);
        ThreadLocal threadLocal2 = zzi;
        Long l2 = (Long) threadLocal2.get();
        long jLongValue = l2.longValue();
        try {
            threadLocal2.set(Long.valueOf(SystemClock.uptimeMillis()));
            VersionPolicy.SelectionResult selectionResultSelectModule = versionPolicy.selectModule(context, str, zzj);
            int i5 = selectionResultSelectModule.localVersion;
            int i6 = selectionResultSelectModule.remoteVersion;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 26 + String.valueOf(i5).length() + 19 + String.valueOf(str).length() + 1 + String.valueOf(i6).length());
            sb.append("Considering local module ");
            sb.append(str);
            sb.append(":");
            sb.append(i5);
            sb.append(" and remote module ");
            sb.append(str);
            sb.append(":");
            sb.append(i6);
            Log.i("DynamiteModule", sb.toString());
            int i7 = selectionResultSelectModule.selection;
            if (i7 != 0) {
                if (i7 != -1) {
                    if (i7 == 1 || selectionResultSelectModule.remoteVersion != 0) {
                        if (i7 == -1) {
                            DynamiteModule dynamiteModuleZze2 = zze(applicationContext, str);
                            if (jLongValue == 0) {
                                threadLocal2.remove();
                            } else {
                                threadLocal2.set(l2);
                            }
                            cursor2 = zznVar4.zza;
                            if (cursor2 != null) {
                                cursor2.close();
                            }
                            threadLocal.set(zznVar3);
                            return dynamiteModuleZze2;
                        }
                        ?? r2 = 1;
                        if (i7 == 1) {
                            StringBuilder sb2 = new StringBuilder(String.valueOf(i7).length() + 36);
                            sb2.append("VersionPolicy returned invalid code:");
                            sb2.append(i7);
                            throw new LoadingException(sb2.toString());
                        }
                        try {
                            try {
                                i3 = selectionResultSelectModule.remoteVersion;
                                try {
                                    synchronized (DynamiteModule.class) {
                                        if (zzb(context)) {
                                            throw new LoadingException("Remote loading disabled");
                                        }
                                        bool = zzc;
                                    }
                                    if (bool != null) {
                                        throw new LoadingException("Failed to determine which loading route to use.");
                                    }
                                    if (bool.booleanValue()) {
                                        StringBuilder sb3 = new StringBuilder(String.valueOf(str).length() + 40 + String.valueOf(i3).length());
                                        sb3.append("Selected remote version of ");
                                        sb3.append(str);
                                        sb3.append(", version >= ");
                                        sb3.append(i3);
                                        Log.i("DynamiteModule", sb3.toString());
                                        synchronized (DynamiteModule.class) {
                                            zzqVar = zzm;
                                        }
                                        if (zzqVar != null) {
                                            throw new LoadingException("DynamiteLoaderV2 was not cached.");
                                        }
                                        zznVar2 = (zzn) threadLocal.get();
                                        if (zznVar2 != null || zznVar2.zza == null) {
                                            throw new LoadingException("No result cursor");
                                        }
                                        Context applicationContext2 = context.getApplicationContext();
                                        Cursor cursor3 = zznVar2.zza;
                                        ObjectWrapper.wrap(null);
                                        synchronized (DynamiteModule.class) {
                                            z2 = zzf >= 2;
                                        }
                                        if (z2) {
                                            iObjectWrapperZze2 = zzqVar.zzf(ObjectWrapper.wrap(applicationContext2), str, i3, ObjectWrapper.wrap(cursor3));
                                        } else {
                                            Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to loadModule2");
                                            iObjectWrapperZze2 = zzqVar.zze(ObjectWrapper.wrap(applicationContext2), str, i3, ObjectWrapper.wrap(cursor3));
                                        }
                                        Context context2 = (Context) ObjectWrapper.unwrap(iObjectWrapperZze2);
                                        if (context2 == null) {
                                            throw new LoadingException("Failed to get module context");
                                        }
                                        dynamiteModuleZze = new DynamiteModule(context2);
                                    } else {
                                        StringBuilder sb4 = new StringBuilder(String.valueOf(str).length() + 40 + String.valueOf(i3).length());
                                        sb4.append("Selected remote version of ");
                                        sb4.append(str);
                                        sb4.append(", version >= ");
                                        sb4.append(i3);
                                        Log.i("DynamiteModule", sb4.toString());
                                        zzpVarZzg = zzg(context);
                                        if (zzpVarZzg != null) {
                                            throw new LoadingException("Failed to create IDynamiteLoader.");
                                        }
                                        Parcel parcelZzB = zzpVarZzg.zzB(zzpVarZzg.zza(), 6);
                                        i4 = parcelZzB.readInt();
                                        parcelZzB.recycle();
                                        if (i4 >= 3) {
                                            zznVar = (zzn) threadLocal.get();
                                            if (zznVar != null) {
                                                throw new LoadingException("No cached result cursor holder");
                                            }
                                            iObjectWrapperZze = zzpVarZzg.zzk(ObjectWrapper.wrap(context), str, i3, ObjectWrapper.wrap(zznVar.zza));
                                        } else if (i4 == 2) {
                                            Log.w("DynamiteModule", "IDynamite loader version = 2");
                                            iObjectWrapperZze = zzpVarZzg.zzg(ObjectWrapper.wrap(context), str, i3);
                                        } else {
                                            Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                                            iObjectWrapperZze = zzpVarZzg.zze(ObjectWrapper.wrap(context), str, i3);
                                        }
                                        objUnwrap = ObjectWrapper.unwrap(iObjectWrapperZze);
                                        if (objUnwrap != null) {
                                            throw new LoadingException("Failed to load remote module.");
                                        }
                                        dynamiteModuleZze = new DynamiteModule((Context) objUnwrap);
                                    }
                                    if (jLongValue == 0) {
                                        zzi.remove();
                                    } else {
                                        zzi.set(l2);
                                    }
                                    cursor = zznVar4.zza;
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    zzh.set(zznVar3);
                                    return dynamiteModuleZze;
                                } catch (RemoteException e2) {
                                    throw new LoadingException("Failed to load remote module.", e2);
                                } catch (LoadingException e3) {
                                    throw e3;
                                } catch (Throwable th) {
                                    CrashUtils.addDynamiteErrorToDropBox(context, th);
                                    throw new LoadingException("Failed to load remote module.", th);
                                }
                            } catch (LoadingException e4) {
                                e = e4;
                                String message = e.getMessage();
                                StringBuilder sb5 = new StringBuilder(String.valueOf(message).length() + 30);
                                sb5.append("Failed to load remote module: ");
                                sb5.append(message);
                                Log.w("DynamiteModule", sb5.toString());
                                i2 = selectionResultSelectModule.localVersion;
                                if (i2 != 0 || versionPolicy.selectModule(r2, str, new zzo(i2)).selection != -1) {
                                    throw new LoadingException("Remote load failed. No local fallback found.", e);
                                }
                                dynamiteModuleZze = zze(applicationContext, str);
                            }
                        } catch (LoadingException e5) {
                            e = e5;
                            r2 = context;
                            String message2 = e.getMessage();
                            StringBuilder sb6 = new StringBuilder(String.valueOf(message2).length() + 30);
                            sb6.append("Failed to load remote module: ");
                            sb6.append(message2);
                            Log.w("DynamiteModule", sb6.toString());
                            i2 = selectionResultSelectModule.localVersion;
                            if (i2 != 0) {
                            }
                            throw new LoadingException("Remote load failed. No local fallback found.", e);
                        }
                    }
                } else if (selectionResultSelectModule.localVersion != 0) {
                    i7 = -1;
                    if (i7 == 1) {
                    }
                    if (i7 == -1) {
                        DynamiteModule dynamiteModuleZze3 = zze(applicationContext, str);
                        if (jLongValue == 0) {
                            threadLocal2.remove();
                        } else {
                            threadLocal2.set(l2);
                        }
                        cursor2 = zznVar4.zza;
                        if (cursor2 != null) {
                            cursor2.close();
                        }
                        threadLocal.set(zznVar3);
                        return dynamiteModuleZze3;
                    }
                    ?? r3 = 1;
                    if (i7 == 1) {
                        StringBuilder sb7 = new StringBuilder(String.valueOf(i7).length() + 36);
                        sb7.append("VersionPolicy returned invalid code:");
                        sb7.append(i7);
                        throw new LoadingException(sb7.toString());
                    }
                    i3 = selectionResultSelectModule.remoteVersion;
                    synchronized (DynamiteModule.class) {
                        if (zzb(context)) {
                            throw new LoadingException("Remote loading disabled");
                        }
                        bool = zzc;
                        if (bool != null) {
                            throw new LoadingException("Failed to determine which loading route to use.");
                        }
                        if (bool.booleanValue()) {
                            StringBuilder sb8 = new StringBuilder(String.valueOf(str).length() + 40 + String.valueOf(i3).length());
                            sb8.append("Selected remote version of ");
                            sb8.append(str);
                            sb8.append(", version >= ");
                            sb8.append(i3);
                            Log.i("DynamiteModule", sb8.toString());
                            synchronized (DynamiteModule.class) {
                                zzqVar = zzm;
                                if (zzqVar != null) {
                                    throw new LoadingException("DynamiteLoaderV2 was not cached.");
                                }
                                zznVar2 = (zzn) threadLocal.get();
                                if (zznVar2 != null) {
                                }
                                throw new LoadingException("No result cursor");
                            }
                        }
                        StringBuilder sb9 = new StringBuilder(String.valueOf(str).length() + 40 + String.valueOf(i3).length());
                        sb9.append("Selected remote version of ");
                        sb9.append(str);
                        sb9.append(", version >= ");
                        sb9.append(i3);
                        Log.i("DynamiteModule", sb9.toString());
                        zzpVarZzg = zzg(context);
                        if (zzpVarZzg != null) {
                            throw new LoadingException("Failed to create IDynamiteLoader.");
                        }
                        Parcel parcelZzB2 = zzpVarZzg.zzB(zzpVarZzg.zza(), 6);
                        i4 = parcelZzB2.readInt();
                        parcelZzB2.recycle();
                        if (i4 >= 3) {
                            zznVar = (zzn) threadLocal.get();
                            if (zznVar != null) {
                                throw new LoadingException("No cached result cursor holder");
                            }
                            iObjectWrapperZze = zzpVarZzg.zzk(ObjectWrapper.wrap(context), str, i3, ObjectWrapper.wrap(zznVar.zza));
                        } else if (i4 == 2) {
                            Log.w("DynamiteModule", "IDynamite loader version = 2");
                            iObjectWrapperZze = zzpVarZzg.zzg(ObjectWrapper.wrap(context), str, i3);
                        } else {
                            Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                            iObjectWrapperZze = zzpVarZzg.zze(ObjectWrapper.wrap(context), str, i3);
                        }
                        objUnwrap = ObjectWrapper.unwrap(iObjectWrapperZze);
                        if (objUnwrap != null) {
                            throw new LoadingException("Failed to load remote module.");
                        }
                        dynamiteModuleZze = new DynamiteModule((Context) objUnwrap);
                        if (jLongValue == 0) {
                            zzi.remove();
                        } else {
                            zzi.set(l2);
                        }
                        cursor = zznVar4.zza;
                        if (cursor != null) {
                            cursor.close();
                        }
                        zzh.set(zznVar3);
                        return dynamiteModuleZze;
                    }
                }
            }
            int i8 = selectionResultSelectModule.localVersion;
            int i9 = selectionResultSelectModule.remoteVersion;
            StringBuilder sb10 = new StringBuilder(String.valueOf(str).length() + 46 + String.valueOf(i8).length() + 23 + String.valueOf(i9).length() + 1);
            sb10.append("No acceptable module ");
            sb10.append(str);
            sb10.append(" found. Local version is ");
            sb10.append(i8);
            sb10.append(" and remote version is ");
            sb10.append(i9);
            sb10.append(InstructionFileId.DOT);
            throw new LoadingException(sb10.toString());
        } catch (Throwable th2) {
            if (jLongValue == 0) {
                zzi.remove();
            } else {
                zzi.set(l2);
            }
            Cursor cursor4 = zznVar4.zza;
            if (cursor4 != null) {
                cursor4.close();
            }
            zzh.set(zznVar3);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x009c A[Catch: all -> 0x003a, TryCatch #8 {all -> 0x003a, blocks: (B:10:0x002a, B:12:0x0036, B:50:0x00a5, B:17:0x003f, B:19:0x0045, B:21:0x004b, B:26:0x0052, B:28:0x0056, B:32:0x0060, B:34:0x0068, B:37:0x006f, B:41:0x0084, B:42:0x008c, B:40:0x0076, B:45:0x008f, B:48:0x0092, B:49:0x009c, B:18:0x0042), top: B:134:0x002a, inners: #3 }] */
    public static int zza(@NonNull Context context, @NonNull String str, boolean z2) {
        Throwable th;
        RemoteException remoteException;
        int i2;
        Cursor cursor;
        try {
            synchronized (DynamiteModule.class) {
                Boolean bool = zzc;
                Cursor cursor2 = null;
                if (bool == null) {
                    try {
                        Field declaredField = context.getApplicationContext().getClassLoader().loadClass(DynamiteLoaderClassLoader.class.getName()).getDeclaredField("sClassLoader");
                        synchronized (declaredField.getDeclaringClass()) {
                            try {
                                ClassLoader classLoader = (ClassLoader) declaredField.get(null);
                                if (classLoader == ClassLoader.getSystemClassLoader()) {
                                    bool = Boolean.FALSE;
                                } else if (classLoader != null) {
                                    try {
                                        zzf(classLoader);
                                    } catch (LoadingException unused) {
                                    }
                                    bool = Boolean.TRUE;
                                } else {
                                    if (!zzb(context)) {
                                        return 0;
                                    }
                                    if (zze) {
                                        declaredField.set(null, ClassLoader.getSystemClassLoader());
                                        bool = Boolean.FALSE;
                                    } else {
                                        Boolean bool2 = Boolean.TRUE;
                                        if (bool2.equals(null)) {
                                            declaredField.set(null, ClassLoader.getSystemClassLoader());
                                            bool = Boolean.FALSE;
                                        } else {
                                            try {
                                                int iZzc = zzc(context, str, z2, true);
                                                String str2 = zzd;
                                                if (str2 != null && !str2.isEmpty()) {
                                                    ClassLoader classLoaderZza = zzb.zza();
                                                    if (classLoaderZza == null) {
                                                        String str3 = zzd;
                                                        Preconditions.checkNotNull(str3);
                                                        classLoaderZza = new DelegateLastClassLoader(str3, ClassLoader.getSystemClassLoader());
                                                    }
                                                    zzf(classLoaderZza);
                                                    declaredField.set(null, classLoaderZza);
                                                    zzc = bool2;
                                                    return iZzc;
                                                }
                                                return iZzc;
                                            } catch (LoadingException unused2) {
                                                declaredField.set(null, ClassLoader.getSystemClassLoader());
                                                bool = Boolean.FALSE;
                                            }
                                        }
                                    }
                                }
                                zzc = bool;
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e2) {
                        String string = e2.toString();
                        StringBuilder sb = new StringBuilder(string.length() + 30);
                        sb.append("Failed to load module via V2: ");
                        sb.append(string);
                        Log.w("DynamiteModule", sb.toString());
                        bool = Boolean.FALSE;
                    }
                }
                if (bool.booleanValue()) {
                    try {
                        return zzc(context, str, z2, false);
                    } catch (LoadingException e3) {
                        String message = e3.getMessage();
                        StringBuilder sb2 = new StringBuilder(String.valueOf(message).length() + 42);
                        sb2.append("Failed to retrieve remote module version: ");
                        sb2.append(message);
                        Log.w("DynamiteModule", sb2.toString());
                        return 0;
                    }
                }
                zzp zzpVarZzg = zzg(context);
                try {
                    if (zzpVarZzg == null) {
                        return 0;
                    }
                    try {
                        Parcel parcelZzB = zzpVarZzg.zzB(zzpVarZzg.zza(), 6);
                        int i3 = parcelZzB.readInt();
                        parcelZzB.recycle();
                        if (i3 >= 3) {
                            zzn zznVar = (zzn) zzh.get();
                            if (zznVar != null && (cursor = zznVar.zza) != null) {
                                return cursor.getInt(0);
                            }
                            Cursor cursor3 = (Cursor) ObjectWrapper.unwrap(zzpVarZzg.zzj(ObjectWrapper.wrap(context), str, z2, ((Long) zzi.get()).longValue()));
                            if (cursor3 != null) {
                                try {
                                    if (cursor3.moveToFirst()) {
                                        i2 = cursor3.getInt(0);
                                        cursor2 = (i2 <= 0 || !zzd(cursor3)) ? cursor3 : null;
                                        if (cursor2 != null) {
                                            cursor2.close();
                                        }
                                    }
                                } catch (RemoteException e4) {
                                    remoteException = e4;
                                    cursor2 = cursor3;
                                    String message2 = remoteException.getMessage();
                                    StringBuilder sb3 = new StringBuilder(String.valueOf(message2).length() + 42);
                                    sb3.append("Failed to retrieve remote module version: ");
                                    sb3.append(message2);
                                    Log.w("DynamiteModule", sb3.toString());
                                    if (cursor2 == null) {
                                        return 0;
                                    }
                                    cursor2.close();
                                    return 0;
                                } catch (Throwable th3) {
                                    th = th3;
                                    cursor2 = cursor3;
                                    if (cursor2 == null) {
                                        throw th;
                                    }
                                    cursor2.close();
                                    throw th;
                                }
                            }
                            Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                            if (cursor3 == null) {
                                return 0;
                            }
                            cursor3.close();
                            return 0;
                        }
                        if (i3 == 2) {
                            Log.w("DynamiteModule", "IDynamite loader version = 2, no high precision latency measurement.");
                            IObjectWrapper iObjectWrapperWrap = ObjectWrapper.wrap(context);
                            Parcel parcelZza = zzpVarZzg.zza();
                            com.google.android.gms.internal.common.zzc.zze(parcelZza, iObjectWrapperWrap);
                            parcelZza.writeString(str);
                            parcelZza.writeInt(z2 ? 1 : 0);
                            Parcel parcelZzB2 = zzpVarZzg.zzB(parcelZza, 5);
                            i2 = parcelZzB2.readInt();
                            parcelZzB2.recycle();
                        } else {
                            Log.w("DynamiteModule", "IDynamite loader version < 2, falling back to getModuleVersion2");
                            IObjectWrapper iObjectWrapperWrap2 = ObjectWrapper.wrap(context);
                            Parcel parcelZza2 = zzpVarZzg.zza();
                            com.google.android.gms.internal.common.zzc.zze(parcelZza2, iObjectWrapperWrap2);
                            parcelZza2.writeString(str);
                            parcelZza2.writeInt(z2 ? 1 : 0);
                            Parcel parcelZzB3 = zzpVarZzg.zzB(parcelZza2, 3);
                            i2 = parcelZzB3.readInt();
                            parcelZzB3.recycle();
                        }
                        return i2;
                    } catch (RemoteException e5) {
                        remoteException = e5;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            }
        } catch (Throwable th5) {
            CrashUtils.addDynamiteErrorToDropBox(context, th5);
            throw th5;
        }
    }

    private static boolean zzb(Context context) {
        ApplicationInfo applicationInfo;
        Boolean bool = Boolean.TRUE;
        if (bool.equals(null) || bool.equals(zzg)) {
            return true;
        }
        boolean z2 = false;
        if (zzg == null) {
            ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.chimera", true != PlatformVersion.isAtLeastQ() ? 0 : 268435456);
            if (GoogleApiAvailabilityLight.getInstance().isGooglePlayServicesAvailable(context, 10000000) == 0 && providerInfoResolveContentProvider != null && "com.google.android.gms".equals(providerInfoResolveContentProvider.packageName)) {
                z2 = true;
            }
            zzg = Boolean.valueOf(z2);
            if (z2 && (applicationInfo = providerInfoResolveContentProvider.applicationInfo) != null && (applicationInfo.flags & 129) == 0) {
                Log.i("DynamiteModule", "Non-system-image GmsCore APK, forcing V1");
                zze = true;
            }
        }
        if (!z2) {
            Log.e("DynamiteModule", "Invalid GmsCore APK, remote loading disabled.");
        }
        return z2;
    }

    /* JADX WARN: Code duplicated, block: B:77:0x0129 A[PHI: r3
      0x0129: PHI (r3v4 boolean) = (r3v3 boolean), (r3v6 boolean) binds: [B:58:0x00f1, B:75:0x0126] A[DONT_GENERATE, DONT_INLINE]] */
    private static int zzc(Context context, String str, boolean z2, boolean z3) throws Throwable {
        Exception exc;
        Throwable th;
        MatrixCursor matrixCursor;
        MatrixCursor matrixCursor2 = null;
        try {
            try {
                boolean z4 = true;
                Uri uriBuild = new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").path(true != z2 ? ScanConstantsKt.CAMERA_API_PROPERTY : "api_force_staging").appendPath(str).appendQueryParameter("requestStartUptime", String.valueOf(((Long) zzi.get()).longValue())).build();
                ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(uriBuild);
                boolean z5 = false;
                if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                    matrixCursor = null;
                } else {
                    try {
                        Cursor cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(uriBuild, null, null, null, null);
                        if (cursorQuery == null) {
                            contentProviderClientAcquireUnstableContentProviderClient.release();
                            matrixCursor = null;
                        } else {
                            try {
                                int count = cursorQuery.getCount();
                                int columnCount = cursorQuery.getColumnCount();
                                matrixCursor = new MatrixCursor(cursorQuery.getColumnNames(), count);
                                for (int i2 = 0; i2 < count; i2++) {
                                    if (!cursorQuery.moveToPosition(i2)) {
                                        throw new RemoteException("Cursor read incomplete (ContentProvider dead?)");
                                    }
                                    Object[] objArr = new Object[columnCount];
                                    for (int i3 = 0; i3 < columnCount; i3++) {
                                        int type = cursorQuery.getType(i3);
                                        if (type == 0) {
                                            objArr[i3] = null;
                                        } else if (type == 1) {
                                            objArr[i3] = Long.valueOf(cursorQuery.getLong(i3));
                                        } else if (type == 2) {
                                            objArr[i3] = Double.valueOf(cursorQuery.getDouble(i3));
                                        } else if (type == 3) {
                                            objArr[i3] = cursorQuery.getString(i3);
                                        } else {
                                            if (type != 4) {
                                                throw new RemoteException("Unknown column type");
                                            }
                                            objArr[i3] = cursorQuery.getBlob(i3);
                                        }
                                    }
                                    matrixCursor.addRow(objArr);
                                }
                                cursorQuery.close();
                                contentProviderClientAcquireUnstableContentProviderClient.release();
                            } catch (Throwable th2) {
                                try {
                                    cursorQuery.close();
                                    throw th2;
                                } catch (Throwable th3) {
                                    th2.addSuppressed(th3);
                                    throw th2;
                                }
                            }
                        }
                    } catch (RemoteException unused) {
                    } catch (Throwable th4) {
                        contentProviderClientAcquireUnstableContentProviderClient.release();
                        throw th4;
                    }
                }
                if (matrixCursor != null) {
                    try {
                        if (matrixCursor.moveToFirst()) {
                            int i4 = matrixCursor.getInt(0);
                            if (i4 > 0) {
                                synchronized (DynamiteModule.class) {
                                    try {
                                        zzd = matrixCursor.getString(2);
                                        int columnIndex = matrixCursor.getColumnIndex("loaderVersion");
                                        if (columnIndex >= 0) {
                                            zzf = matrixCursor.getInt(columnIndex);
                                        }
                                        int columnIndex2 = matrixCursor.getColumnIndex("disableStandaloneDynamiteLoader2");
                                        if (columnIndex2 >= 0) {
                                            if (matrixCursor.getInt(columnIndex2) == 0) {
                                                z4 = false;
                                            }
                                            zze = z4;
                                            z5 = z4;
                                        }
                                    } catch (Throwable th5) {
                                        throw th5;
                                    }
                                }
                                matrixCursor2 = zzd(matrixCursor) ? null : matrixCursor;
                            }
                            if (z3 && z5) {
                                throw new LoadingException("forcing fallback to container DynamiteLoader impl");
                            }
                            if (matrixCursor2 != null) {
                                matrixCursor2.close();
                            }
                            return i4;
                        }
                    } catch (Exception e2) {
                        exc = e2;
                        if (exc instanceof LoadingException) {
                            throw exc;
                        }
                        String message = exc.getMessage();
                        StringBuilder sb = new StringBuilder(String.valueOf(message).length() + 25);
                        sb.append("V2 version check failed: ");
                        sb.append(message);
                        throw new LoadingException(sb.toString(), exc);
                    } catch (Throwable th6) {
                        th = th6;
                        matrixCursor2 = matrixCursor;
                        if (matrixCursor2 == null) {
                            throw th;
                        }
                        matrixCursor2.close();
                        throw th;
                    }
                }
                Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                throw new LoadingException("Failed to connect to dynamite module ContentResolver.");
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (Exception e3) {
            exc = e3;
        }
    }

    private static boolean zzd(Cursor cursor) {
        zzn zznVar = (zzn) zzh.get();
        if (zznVar == null || zznVar.zza != null) {
            return false;
        }
        zznVar.zza = cursor;
        return true;
    }

    private static DynamiteModule zze(Context context, String str) {
        Log.i("DynamiteModule", "Selected local version of ".concat(String.valueOf(str)));
        return new DynamiteModule(context);
    }

    private static void zzf(ClassLoader classLoader) throws LoadingException {
        try {
            zzq zzqVar = null;
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(null).newInstance(null);
            if (iBinder != null) {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                zzqVar = iInterfaceQueryLocalInterface instanceof zzq ? (zzq) iInterfaceQueryLocalInterface : new zzq(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2");
            }
            zzm = zzqVar;
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e2) {
            throw new LoadingException("Failed to instantiate dynamite loader", e2);
        }
    }

    private static zzp zzg(Context context) {
        zzp zzpVar;
        synchronized (DynamiteModule.class) {
            zzp zzpVar2 = zzl;
            if (zzpVar2 != null) {
                return zzpVar2;
            }
            try {
                IBinder iBinder = (IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                if (iBinder == null) {
                    zzpVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                    zzpVar = iInterfaceQueryLocalInterface instanceof zzp ? (zzp) iInterfaceQueryLocalInterface : new zzp(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader");
                }
                if (zzpVar != null) {
                    zzl = zzpVar;
                    return zzpVar;
                }
            } catch (Exception e2) {
                String message = e2.getMessage();
                StringBuilder sb = new StringBuilder(String.valueOf(message).length() + 45);
                sb.append("Failed to load IDynamiteLoader from GmsCore: ");
                sb.append(message);
                Log.e("DynamiteModule", sb.toString());
            }
            return null;
        }
    }

    @NonNull
    public final IBinder instantiate(@NonNull String str) throws LoadingException {
        try {
            return (IBinder) this.zzk.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e2) {
            throw new LoadingException("Failed to instantiate module class: ".concat(str), e2);
        }
    }
}
