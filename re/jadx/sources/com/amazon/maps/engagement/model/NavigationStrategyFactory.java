package com.amazon.maps.engagement.model;

import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NavigationStrategy.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00062\u0018\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b0\u0007J\u000e\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\tR,\u0010\u0004\u001a \u0012\u0004\u0012\u00020\u0006\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b0\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/amazon/maps/engagement/model/NavigationStrategyFactory;", "", "<init>", "()V", "strategies", "", "", "Lkotlin/Lazy;", "Lkotlin/Function1;", "Lcom/amazon/maps/engagement/model/Sheet;", "Lcom/amazon/maps/engagement/model/NavigationStrategy;", "register", "", "sheetId", "creator", "createStrategy", "sheet", "MapsEngagementAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NavigationStrategyFactory {
    public static final NavigationStrategyFactory INSTANCE = new NavigationStrategyFactory();
    private static final Map<String, Lazy<Function1<Sheet, NavigationStrategy>>> strategies = new LinkedHashMap();

    private NavigationStrategyFactory() {
    }

    public final NavigationStrategy createStrategy(Sheet sheet) {
        Function1<Sheet, NavigationStrategy> value;
        NavigationStrategy navigationStrategyInvoke;
        Intrinsics.checkNotNullParameter(sheet, "sheet");
        Lazy<Function1<Sheet, NavigationStrategy>> lazy = strategies.get(sheet.getIdentifier());
        if (lazy == null || (value = lazy.getValue()) == null || (navigationStrategyInvoke = value.invoke(sheet)) == null) {
            throw new IllegalArgumentException(TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("No strategy registered for ", sheet.getIdentifier()));
        }
        return navigationStrategyInvoke;
    }

    public final void register(String sheetId, Lazy<? extends Function1<? super Sheet, ? extends NavigationStrategy>> creator) {
        Intrinsics.checkNotNullParameter(sheetId, "sheetId");
        Intrinsics.checkNotNullParameter(creator, "creator");
        strategies.put(sheetId, creator);
    }
}
