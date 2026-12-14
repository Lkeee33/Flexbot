package com.withpersona.sdk2.inquiry.shared.ui.dotsIndicator;

import androidx.viewpager2.widget.ViewPager2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Pi2DotsTabIndicator.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class Pager {
    public Pager$addOnPageChangeListener$onPageChangeCallback$1 onPageChangeCallback;
    public final ViewPager2 viewPager;

    public Pager(ViewPager2 viewPager) {
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        this.viewPager = viewPager;
    }
}
