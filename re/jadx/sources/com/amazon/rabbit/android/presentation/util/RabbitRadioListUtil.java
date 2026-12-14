package com.amazon.rabbit.android.presentation.util;

import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.util.Pair;
import com.amazon.meridian.radiobutton.MeridianRadioButton;
import com.amazon.rabbit.android.presentation.widget.RabbitRadioListItem;
import com.amazon.rabbit.android.presentation.widget.RadioListSubtextType;
import com.amazon.rabbit.android.presentation.widget.TextRadioListItem;
import com.amazon.rabbit.android.shared.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RabbitRadioListUtil.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005H\u0007J2\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\u0006\u0010\t\u001a\u00020\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0005H\u0007J6\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0018\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u000e0\u00052\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0005H\u0007R\u001c\u0010\u0010\u001a\u00020\u00118\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\u0003\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/presentation/util/RabbitRadioListUtil;", "", "<init>", "()V", "getTextRadioListItems", "", "Lcom/amazon/rabbit/android/presentation/widget/RabbitRadioListItem;", "optionStrings", "", "warningText", "showWarning", "", "getTextRadioListItemsForPairs", "optionPairs", "Landroidx/core/util/Pair;", "locks", "mOnChildViewClickListener", "Landroid/view/View$OnClickListener;", "getMOnChildViewClickListener$annotations", "getMOnChildViewClickListener", "()Landroid/view/View$OnClickListener;", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RabbitRadioListUtil {
    public static final RabbitRadioListUtil INSTANCE = new RabbitRadioListUtil();
    private static final View.OnClickListener mOnChildViewClickListener = new RabbitRadioListUtil$$ExternalSyntheticLambda0();
    public static final int $stable = 8;

    private RabbitRadioListUtil() {
    }

    public static final View.OnClickListener getMOnChildViewClickListener() {
        return mOnChildViewClickListener;
    }

    @JvmStatic
    public static /* synthetic */ void getMOnChildViewClickListener$annotations() {
    }

    @JvmStatic
    public static final List<RabbitRadioListItem> getTextRadioListItems(List<String> optionStrings) {
        Intrinsics.checkNotNullParameter(optionStrings, "optionStrings");
        List<String> list = optionStrings;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new TextRadioListItem((String) it.next(), false, false, (String) null, (Set) null, 24, (DefaultConstructorMarker) null));
        }
        return arrayList;
    }

    @JvmStatic
    public static final List<RabbitRadioListItem> getTextRadioListItems(List<String> optionStrings, String warningText, List<Boolean> showWarning) {
        Intrinsics.checkNotNullParameter(optionStrings, "optionStrings");
        Intrinsics.checkNotNullParameter(warningText, "warningText");
        Intrinsics.checkNotNullParameter(showWarning, "showWarning");
        List<String> list = optionStrings;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            arrayList.add(new TextRadioListItem((String) obj, false, false, warningText, (Set<? extends RadioListSubtextType>) (((i2 < 0 || i2 >= showWarning.size()) ? Boolean.FALSE : showWarning.get(i2)).booleanValue() ? SetsKt__SetsJVMKt.setOf(RadioListSubtextType.WARNING) : SetsKt__SetsKt.emptySet())));
            i2 = i3;
        }
        return arrayList;
    }

    @JvmStatic
    public static final List<RabbitRadioListItem> getTextRadioListItemsForPairs(List<? extends Pair<String, String>> optionPairs, List<Boolean> locks) {
        Intrinsics.checkNotNullParameter(optionPairs, "optionPairs");
        Intrinsics.checkNotNullParameter(locks, "locks");
        ArrayList arrayList = new ArrayList();
        int size = optionPairs.size();
        int i2 = 0;
        while (i2 < size) {
            arrayList.add(new TextRadioListItem((Pair) optionPairs.get(i2), ((i2 < 0 || i2 >= locks.size()) ? Boolean.FALSE : locks.get(i2)).booleanValue(), false, (String) null, (Set) null, 24, (DefaultConstructorMarker) null));
            i2++;
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mOnChildViewClickListener$lambda$0(View view) {
        View viewFindViewById = view.findViewById(R.id.rabbit_radio_button);
        if (viewFindViewById == null || !(viewFindViewById instanceof MeridianRadioButton)) {
            return;
        }
        ((MeridianRadioButton) viewFindViewById).setChecked(true);
    }
}
