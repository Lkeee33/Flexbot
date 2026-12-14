package com.amazon.rabbit.profiler;

import android.os.AsyncTask;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.pickup.commingle.metrics.CommingledMetricsDelegate;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProfilingAsyncTask.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0003\b'\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0004B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u00028\u00022\u0012\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\r\"\u00028\u0000H\u0004¢\u0006\u0002\u0010\u000eJ!\u0010\u000f\u001a\u00028\u00022\u0012\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\r\"\u00028\u0000H$¢\u0006\u0002\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/profiler/ProfilingAsyncTask;", "Params", CommingledMetricsDelegate.PAGE.PROGRESS, "Result", "Landroid/os/AsyncTask;", "tag", "", "<init>", "(Ljava/lang/String;)V", "getTag", "()Ljava/lang/String;", "doInBackground", "params", "", "([Ljava/lang/Object;)Ljava/lang/Object;", "profileInBackground", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ProfilingAsyncTask<Params, Progress, Result> extends AsyncTask<Params, Progress, Result> {
    public static final int $stable = 8;
    private final String tag;

    public ProfilingAsyncTask(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.tag = tag;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.AsyncTask
    public final Result doInBackground(Params... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Profiler profiler = Profiler.INSTANCE;
        String str = this.tag;
        StringBuilder sb = new StringBuilder("AsyncTask:");
        sb.append(str);
        sb.append(":doInBackground");
        return (Result) profileInBackground(Arrays.copyOf(params, params.length));
    }

    public final String getTag() {
        return this.tag;
    }

    public abstract Result profileInBackground(Params... params);
}
