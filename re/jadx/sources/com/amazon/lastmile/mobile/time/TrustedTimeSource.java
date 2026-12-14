package com.amazon.lastmile.mobile.time;

import android.app.Application;
import android.util.Log;
import androidx.media3.common.MimeTypes;
import com.amazon.lastmile.mobile.common.Confidence;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.time.TrustedTime;
import com.google.android.gms.time.TrustedTimeClient;
import com.google.android.gms.time.trustedtime.TimeSignal;
import com.withpersona.sdk2.commonmark.parser.Parser$Builder$$ExternalSyntheticLambda0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import software.amazon.app.platform.scope.Scope;
import software.amazon.app.platform.scope.Scoped;

/* JADX INFO: compiled from: TrustedTimeSource.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u000f\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0002\u0010\u001bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\fX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u0010X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/amazon/lastmile/mobile/time/TrustedTimeSource;", "Lcom/amazon/lastmile/mobile/time/TimeProviderSource;", "Lsoftware/amazon/app/platform/scope/Scoped;", MimeTypes.BASE_TYPE_APPLICATION, "Landroid/app/Application;", "<init>", "(Landroid/app/Application;)V", ExtendedNewsfeedRow.PRIORITY, "", "getPriority", "()I", "name", "", "getName", "()Ljava/lang/String;", "confidence", "Lcom/amazon/lastmile/mobile/common/Confidence;", "getConfidence", "()Lcom/amazon/lastmile/mobile/common/Confidence;", "trustedTimeClient", "Lcom/google/android/gms/time/TrustedTimeClient;", "onEnterScope", "", "scope", "Lsoftware/amazon/app/platform/scope/Scope;", "getEpochMillisOrNull", "", "()Ljava/lang/Long;", "impl-gms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TrustedTimeSource implements TimeProviderSource, Scoped {
    private final Application application;
    private final Confidence confidence;
    private final String name;
    private final int priority;
    private volatile TrustedTimeClient trustedTimeClient;

    public TrustedTimeSource(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        this.application = application;
        this.priority = 40;
        this.name = "TrustedTime";
        this.confidence = Confidence.HIGH;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onEnterScope$lambda$0(TrustedTimeSource trustedTimeSource, boolean z2, TrustedTimeClient trustedTimeClient) {
        trustedTimeSource.trustedTimeClient = trustedTimeClient;
        trustedTimeClient.addTimeSignalListener(new TrustedTimeSource$$ExternalSyntheticLambda0());
        Log.i("TrustedTimeSource", "Signal obtained (time: " + trustedTimeSource.getEpochMillisOrNull() + ", sync: " + z2 + CrashDetailKeys.CLOSED_PARENTHESIS);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onEnterScope$lambda$0$0(TimeSignal it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Log.i("TrustedTimeSource", "Signal received");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onEnterScope$lambda$2(Exception exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        Log.w("TrustedTimeSource", "Failed to create client", exception);
    }

    @Override // com.amazon.lastmile.mobile.time.TimeProviderSource
    public Confidence getConfidence() {
        return this.confidence;
    }

    @Override // com.amazon.lastmile.mobile.time.TimeProviderSource
    public Long getEpochMillisOrNull() {
        TrustedTimeClient trustedTimeClient = this.trustedTimeClient;
        if (trustedTimeClient == null) {
            return null;
        }
        try {
            return trustedTimeClient.computeCurrentUnixEpochMillis();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.amazon.lastmile.mobile.time.TimeProviderSource
    public String getName() {
        return this.name;
    }

    @Override // com.amazon.lastmile.mobile.time.TimeProviderSource
    public int getPriority() {
        return this.priority;
    }

    @Override // software.amazon.app.platform.scope.Scoped
    public void onEnterScope(Scope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Task<TrustedTimeClient> taskCreateClient = TrustedTime.createClient(this.application);
        Intrinsics.checkNotNullExpressionValue(taskCreateClient, "createClient(...)");
        final boolean zIsComplete = taskCreateClient.isComplete();
        taskCreateClient.addOnSuccessListener(new TrustedTimeSource$$ExternalSyntheticLambda2(new Function1() { // from class: com.amazon.lastmile.mobile.time.TrustedTimeSource$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TrustedTimeSource.onEnterScope$lambda$0(this.f$0, zIsComplete, (TrustedTimeClient) obj);
            }
        })).addOnFailureListener(new Parser$Builder$$ExternalSyntheticLambda0());
    }

    @Override // software.amazon.app.platform.scope.Scoped
    public /* bridge */ void onExitScope() {
    }
}
