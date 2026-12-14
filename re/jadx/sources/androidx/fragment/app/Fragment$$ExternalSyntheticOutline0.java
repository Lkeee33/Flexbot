package androidx.fragment.app;

import android.app.Activity;
import android.content.Intent;
import aws.sdk.kotlin.runtime.endpoint.functions.PartitionConfig;
import com.amazon.lastmile.linkedcheckinflowmodule.NativeLinkedCheckinFlowLauncher;
import com.amazon.rabbit.android.business.navigation.NavigationEvent;
import com.amazon.rabbit.android.presentation.itinerary.ItineraryActivity;
import com.amazon.rabbit.android.react.NativeModuleInitializer;
import io.reactivex.rxjava3.functions.Predicate;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class Fragment$$ExternalSyntheticOutline0 implements Predicate, NativeLinkedCheckinFlowLauncher.LinkedCheckinIntentFactory {
    public static double m(double d2, double d3, double d4) {
        return d4 - (Math.cos(d2) * d3);
    }

    public static String m(String str, Fragment fragment, String str2) {
        return str + fragment + str2;
    }

    public static String m(String str, String str2, String str3, String str4, List list) {
        return str + list + str2 + str3 + str4;
    }

    public static Pair m(int i2, String str) {
        return TuplesKt.to(str, new PartitionConfig(i2));
    }

    @Override // com.amazon.lastmile.linkedcheckinflowmodule.NativeLinkedCheckinFlowLauncher.LinkedCheckinIntentFactory
    public Intent createLinkedCheckinIntent(Activity activity) {
        return NativeModuleInitializer.registerCheckinPickupModules$lambda$6(activity);
    }

    @Override // io.reactivex.rxjava3.functions.Predicate
    public boolean test(Object obj) {
        return ItineraryActivity.lambda$onStart$0((NavigationEvent) obj);
    }
}
