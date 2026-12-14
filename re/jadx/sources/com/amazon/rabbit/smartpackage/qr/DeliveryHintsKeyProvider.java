package com.amazon.rabbit.smartpackage.qr;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import com.amazon.lastmile.logger.LogExtensionsKt;
import com.amazon.lastmile.logger.LogLevel;
import com.amazon.lastmile.logger.Logger;
import com.amazon.rabbit.android.data.stops.MagicStopsDaoConstants;
import com.amazon.rabbit.android.data.stops.model.Substop;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;

/* JADX INFO: compiled from: DeliveryHintsKeyProvider.kt */
/* JADX INFO: loaded from: classes17.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/smartpackage/qr/DeliveryHintsKeyProvider;", "Lcom/amazon/rabbit/smartpackage/qr/QrKeyProvider;", "<init>", "()V", "pattern", "Lkotlin/text/Regex;", "getSecurityKey", "", MagicStopsDaoConstants.TABLE_SUBSTOPS, "", "Lcom/amazon/rabbit/android/data/stops/model/Substop;", "RabbitAndroidSmartPackage_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DeliveryHintsKeyProvider implements QrKeyProvider {
    public static final int $stable = 8;
    private final Regex pattern = new Regex("(?i)kiosk\\s+code\\s*:?\\s*(\\d{5})(?!\\d)");

    @Inject
    public DeliveryHintsKeyProvider() {
    }

    @Override // com.amazon.rabbit.smartpackage.qr.QrKeyProvider
    public String getSecurityKey(List<Substop> substops) {
        List<String> groupValues;
        Intrinsics.checkNotNullParameter(substops, "substops");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = substops.iterator();
        while (it.hasNext()) {
            String friendlyDirections = ((Substop) it.next()).getLocation().getFriendlyDirections();
            if (friendlyDirections != null) {
                arrayList.add(friendlyDirections);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (true) {
            String str = null;
            if (!it2.hasNext()) {
                break;
            }
            MatchResult matchResultFind$default = Regex.find$default(this.pattern, (String) it2.next(), 0, 2, null);
            if (matchResultFind$default != null && (groupValues = matchResultFind$default.getGroupValues()) != null) {
                str = groupValues.get(1);
            }
            if (str != null) {
                arrayList2.add(str);
            }
        }
        List listDistinct = CollectionsKt___CollectionsKt.distinct(arrayList2);
        int size = listDistinct.size();
        if (size != 0) {
            if (size == 1) {
                return (String) CollectionsKt___CollectionsKt.single(listDistinct);
            }
            String logger = LogExtensionsKt.getLogger(this);
            LogLevel logLevel = LogLevel.WARN;
            int level = logLevel.getLevel();
            Logger.Companion companion = Logger.INSTANCE;
            if (level >= companion.getMinLevel().getLevel()) {
                companion.getLoggingStrategy().logMessage(logLevel, logger, Transition$$ExternalSyntheticLambda2.m(listDistinct.size(), "SmartPackage QR: ", " distinct kiosk codes found within a single building; skipping it"), null);
                return null;
            }
        }
        return null;
    }
}
