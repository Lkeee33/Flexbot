package com.amazon.identity.auth.device;

import android.annotation.SuppressLint;
import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.os.Binder;
import com.amazon.identity.auth.device.api.DeviceDataStoreException;
import com.amazon.identity.auth.device.framework.RemoteMAPException;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class rb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f2322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ContentResolver f2323b;

    /* JADX INFO: compiled from: DCP */
    public class a implements q3<Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Uri f2324a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f2325b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String[] f2326c;

        public a(Uri uri, String str, String[] strArr) {
            this.f2324a = uri;
            this.f2325b = str;
            this.f2326c = strArr;
        }

        @Override // com.amazon.identity.auth.device.q3
        public final Integer a(ContentProviderClient contentProviderClient) throws Exception {
            return Integer.valueOf(rb.this.f2323b.delete(this.f2324a, this.f2325b, this.f2326c));
        }
    }

    /* JADX INFO: compiled from: DCP */
    public class b implements q3<Uri> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Uri f2328a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ContentValues f2329b;

        public b(Uri uri, ContentValues contentValues) {
            this.f2328a = uri;
            this.f2329b = contentValues;
        }

        @Override // com.amazon.identity.auth.device.q3
        public final Uri a(ContentProviderClient contentProviderClient) throws Exception {
            return rb.this.f2323b.insert(this.f2328a, this.f2329b);
        }
    }

    /* JADX INFO: compiled from: DCP */
    public class c implements q3<Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Uri f2331a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ContentValues f2332b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f2333c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String[] f2334d;

        public c(Uri uri, ContentValues contentValues, String str, String[] strArr) {
            this.f2331a = uri;
            this.f2332b = contentValues;
            this.f2333c = str;
            this.f2334d = strArr;
        }

        @Override // com.amazon.identity.auth.device.q3
        public final Integer a(ContentProviderClient contentProviderClient) throws Exception {
            return Integer.valueOf(rb.this.f2323b.update(this.f2331a, this.f2332b, this.f2333c, this.f2334d));
        }
    }

    public rb(Context context) {
        this(context, context.getContentResolver());
    }

    public rb(Context context, ContentResolver contentResolver) {
        this.f2322a = context;
        this.f2323b = contentResolver;
    }

    public final int a(Uri uri, ContentValues contentValues, String str, String[] strArr) throws RemoteMAPException {
        return ((Integer) a(uri, new c(uri, contentValues, str, strArr))).intValue();
    }

    public final int a(Uri uri, String str, String[] strArr) throws RemoteMAPException {
        return ((Integer) a(uri, new a(uri, str, strArr))).intValue();
    }

    public final Uri a(Uri uri, ContentValues contentValues) throws RemoteMAPException {
        return (Uri) a(uri, new b(uri, contentValues));
    }

    @SuppressLint({"NewApi"})
    public final <T> T a(Uri uri, q3<T> q3Var) throws RemoteMAPException {
        try {
            Context context = this.f2322a;
            ProviderInfo providerInfoA = com.amazon.identity.auth.device.framework.p.a(uri, context.getPackageManager());
            if (providerInfoA == null) {
                throw new IllegalStateException("Authority " + uri.getAuthority() + " does not exist on the device");
            }
            int i2 = 0;
            if (!new com.amazon.identity.auth.device.framework.p(context, false).d(providerInfoA.packageName)) {
                o7.a("SecurityHelpers", "Package is an unauthorized caller");
                throw new SecurityException();
            }
            while (true) {
                long jClearCallingIdentity = Binder.clearCallingIdentity();
                ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = null;
                try {
                    try {
                        contentProviderClientAcquireUnstableContentProviderClient = this.f2323b.acquireUnstableContentProviderClient(uri);
                        T tA = q3Var.a(contentProviderClientAcquireUnstableContentProviderClient);
                        if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                            contentProviderClientAcquireUnstableContentProviderClient.release();
                        }
                        Binder.restoreCallingIdentity(jClearCallingIdentity);
                        return tA;
                    } catch (Exception e2) {
                        if (i2 >= 1) {
                            o7.a("SecureContentResolver", "Got exception querying " + uri + ". Failing after " + i2 + " retries.", e2, "ContentProviderFailure");
                            throw new RemoteMAPException(e2);
                        }
                        try {
                            o7.c("SecureContentResolver", "Got exception querying " + uri + ". Retrying." + e2.getMessage(), "ContentProviderRetry");
                            if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                                contentProviderClientAcquireUnstableContentProviderClient.release();
                            }
                            Binder.restoreCallingIdentity(jClearCallingIdentity);
                            if (i2 < 1) {
                                try {
                                    Thread.sleep(10L);
                                } catch (InterruptedException e3) {
                                    o7.a("SecureContentResolver", "Got an InterruptedException while retrying calling " + uri, e3);
                                    Thread.currentThread().interrupt();
                                }
                            }
                            i2++;
                        } catch (Throwable th) {
                            if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                                contentProviderClientAcquireUnstableContentProviderClient.release();
                            }
                            Binder.restoreCallingIdentity(jClearCallingIdentity);
                            throw th;
                        }
                    }
                } catch (DeviceDataStoreException e4) {
                    throw new RemoteMAPException(e4);
                }
            }
        } catch (Exception e5) {
            throw new RemoteMAPException(e5);
        }
    }
}
