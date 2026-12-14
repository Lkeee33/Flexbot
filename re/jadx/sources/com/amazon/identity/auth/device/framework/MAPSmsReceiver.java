package com.amazon.identity.auth.device.framework;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.WebView;
import com.amazon.identity.auth.device.o7;
import com.amazon.identity.auth.device.pc;
import com.amazon.identity.auth.device.qa;
import com.amazon.identity.auth.device.wc;
import com.amazon.identity.auth.device.y9;
import com.amazon.identity.auth.device.yb;
import com.google.android.gms.auth.api.phone.SmsRetriever;
import com.google.android.gms.auth.api.phone.SmsRetrieverClient;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import java.net.MalformedURLException;
import java.net.URL;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public class MAPSmsReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f1677g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private wc f1678a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private WebView f1679b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private yb f1680c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Boolean f1681d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile boolean f1682e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile a f1683f = null;

    /* JADX INFO: compiled from: DCP */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final MAPSmsReceiver f1684a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile SmsRetrieverClient f1685b;

        /* JADX INFO: renamed from: com.amazon.identity.auth.device.framework.MAPSmsReceiver$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DCP */
        public class C0206a implements OnFailureListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Context f1686a;

            public C0206a(Context context) {
                this.f1686a = context;
            }

            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                MAPSmsReceiver.a(a.this.f1684a, this.f1686a, exc);
            }
        }

        /* JADX INFO: compiled from: DCP */
        public class b implements OnSuccessListener<Void> {
            public b() {
            }

            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Void r1) {
                MAPSmsReceiver.a(a.this.f1684a);
            }
        }

        public a(MAPSmsReceiver mAPSmsReceiver, Context context) {
            this.f1685b = null;
            this.f1684a = mAPSmsReceiver;
            qa.a(context, mAPSmsReceiver, a());
            this.f1685b = SmsRetriever.getClient(context);
            o7.b("MAPSmsReceiver");
            Task taskStartSmsRetriever = this.f1685b.startSmsRetriever();
            o7.b("MAPSmsReceiver", "mSmsRetrieverClient started");
            taskStartSmsRetriever.addOnSuccessListener(new b()).addOnFailureListener(new C0206a(context));
        }

        private static IntentFilter a() {
            return new IntentFilter("com.google.android.gms.auth.api.phone.SMS_RETRIEVED");
        }

        public static void a(a aVar, Context context) {
            context.unregisterReceiver(aVar.f1684a);
            aVar.f1685b = null;
        }
    }

    public MAPSmsReceiver(wc wcVar, WebView webView) {
        this.f1678a = wcVar;
        this.f1679b = webView;
        o7.b("MAPSmsReceiver", "instance created");
    }

    public static void a(MAPSmsReceiver mAPSmsReceiver) {
        synchronized (mAPSmsReceiver) {
            o7.b("MAPSmsReceiver", "sms retriever registered");
            mAPSmsReceiver.f1678a.a("MOA:RegisterReadSmsReceiver", 1.0d);
        }
    }

    public static void a(MAPSmsReceiver mAPSmsReceiver, Context context, Exception exc) {
        synchronized (mAPSmsReceiver) {
            o7.b("MAPSmsReceiver", "Not able to start sms retriever", exc);
            mAPSmsReceiver.f1678a.a("MOA:RegisterReadSmsReceiverFailed", 1.0d);
            mAPSmsReceiver.b(context);
        }
    }

    public static void a(MAPSmsReceiver mAPSmsReceiver, String str) {
        mAPSmsReceiver.getClass();
        pc.b(new h(mAPSmsReceiver, str, 0));
    }

    public static void a(MAPSmsReceiver mAPSmsReceiver, String str, int i2) {
        mAPSmsReceiver.getClass();
        pc.b(new h(mAPSmsReceiver, str, i2));
    }

    public final synchronized void a() {
        if (this.f1682e) {
            this.f1678a.a("MOA:AutoPVSuccess", 1.0d);
        }
    }

    public final synchronized void a(Context context, yb ybVar) {
        try {
            o7.b("MAPSmsReceiver", "registering sms retriever: " + this.f1683f);
            if (context != null && this.f1683f == null) {
                this.f1683f = new a(this, context);
                this.f1680c = ybVar;
            }
            o7.b("MAPSmsReceiver", "registered sms retriever: " + this.f1683f);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final boolean a(Context context) {
        if (this.f1681d == null) {
            this.f1681d = Boolean.valueOf(MAPRuntimePermissionHandler.b(context));
        }
        o7.b("MAPSmsReceiver", "sms retriever is supported: " + this.f1681d);
        return this.f1681d.booleanValue();
    }

    public final boolean a(Context context, String str) {
        String query;
        if (TextUtils.isEmpty(str)) {
            o7.a("MAPSmsReceiver", "url is null or empty");
            return false;
        }
        try {
            URL url = new URL(str);
            if (context != null && (("/ap/pv".equals(url.getPath()) || "/ap/cvf/request".equals(url.getPath())) && (query = url.getQuery()) != null && query.contains("spin=true") && query.contains("smsretriever=true"))) {
                return a(context);
            }
            return false;
        } catch (MalformedURLException unused) {
            o7.b("MAPSmsReceiver");
            return false;
        }
    }

    public final synchronized void b(Context context) {
        try {
            o7.b("MAPSmsReceiver", "unregistering sms retriever: " + this.f1683f);
            if (context != null && this.f1683f != null) {
                if (!this.f1682e) {
                    this.f1678a.a("MOA:AutoPVCancel", 1.0d);
                }
                a.a(this.f1683f, context);
                this.f1683f = null;
                this.f1680c = null;
            }
            o7.b("MAPSmsReceiver", "Unregistered MAP sms receiver");
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        try {
            if ("com.google.android.gms.auth.api.phone.SMS_RETRIEVED".equals(intent.getAction())) {
                Bundle extras = intent.getExtras();
                Status status = (Status) extras.get("com.google.android.gms.auth.api.phone.EXTRA_STATUS");
                int i2 = status.zza;
                if (i2 != 0) {
                    if (i2 == 15) {
                        o7.d("MAPSmsReceiver", "Receiving message timeout");
                        return;
                    }
                    o7.d("MAPSmsReceiver", "Receiving message get unknown status:" + status.zza);
                    return;
                }
                String str = (String) extras.get("com.google.android.gms.auth.api.phone.EXTRA_SMS_MESSAGE");
                o7.b("MAPSmsReceiver", "Receiving message");
                synchronized (this) {
                    try {
                        if (this.f1680c != null) {
                            o7.b("MAPSmsReceiver", "Consuming SMS message via SmsRetrieverManager");
                            this.f1680c.a(str);
                            return;
                        }
                        String strA = y9.a(str);
                        o7.b("MAPSmsReceiver", "submit code");
                        if (strA != null) {
                            this.f1678a.a("MOA:GetValidCodeFromSMS", 1.0d);
                        }
                        try {
                            Integer.parseInt(strA);
                            if (this.f1679b != null) {
                                pc.b(new g(this, strA));
                            }
                        } catch (NumberFormatException unused) {
                            o7.a("MAPSmsReceiver", "get an non-numeric code");
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        } catch (Exception e2) {
            o7.a(this.f1678a, "MAPSmsReceiver", "Unknown exception happened when reading the message.", "UnknownExceptionReadingSMS:".concat(e2.getClass().getName()));
        }
    }
}
