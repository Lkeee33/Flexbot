package com.amazon.rabbit.android.shared.resources;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import java.util.Arrays;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PluralsResourceProvider.kt */
/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred(parameters = 0)
@Singleton
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J1\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\u0012\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\f\"\u00020\u0001H\u0016¢\u0006\u0002\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/shared/resources/PluralsResourceProvider;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getQuantityString", "", "pluralsResName", "quantity", "", "formatArgs", "", "(Ljava/lang/String;I[Ljava/lang/Object;)Ljava/lang/String;", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class PluralsResourceProvider {
    public static final int $stable = 8;
    private final Context context;

    @Inject
    public PluralsResourceProvider(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public String getQuantityString(String pluralsResName, int quantity, Object... formatArgs) {
        Intrinsics.checkNotNullParameter(pluralsResName, "pluralsResName");
        Intrinsics.checkNotNullParameter(formatArgs, "formatArgs");
        Integer numValueOf = Integer.valueOf(this.context.getResources().getIdentifier(pluralsResName, "plurals", this.context.getPackageName()));
        if (numValueOf.intValue() == 0) {
            numValueOf = null;
        }
        if (numValueOf == null) {
            return "";
        }
        String quantityString = this.context.getResources().getQuantityString(numValueOf.intValue(), quantity, Arrays.copyOf(formatArgs, formatArgs.length));
        return quantityString != null ? quantityString : "";
    }
}
