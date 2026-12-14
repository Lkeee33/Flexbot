package com.amazon.rabbit.android.presentation.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.meridian.icon.MeridianIcon;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.R;
import com.amazon.rabbit.android.shared.util.ResourceUtils;
import com.amazon.rabbit.android.shared.view.TextViewExtensionsKt;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: SettingNavigationRowView.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bB!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u001a\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\nH\u0002J\u0010\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\"H\u0016R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R+\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00128F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R+\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00128F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001b\u0010\u0015\"\u0004\b\u001c\u0010\u0017¨\u0006#"}, d2 = {"Lcom/amazon/rabbit/android/presentation/widget/SettingNavigationRowView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "title", "Lcom/amazon/meridian/text/MeridianText;", "subtitle", ExtendedNewsfeedRow.ICON, "Lcom/amazon/meridian/icon/MeridianIcon;", "<set-?>", "", "titleText", "getTitleText", "()Ljava/lang/String;", "setTitleText", "(Ljava/lang/String;)V", "titleText$delegate", "Lkotlin/properties/ReadWriteProperty;", "subtitleText", "getSubtitleText", "setSubtitleText", "subtitleText$delegate", "initView", "", "setEnabled", "enabled", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SettingNavigationRowView extends LinearLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {new MutablePropertyReference1Impl(SettingNavigationRowView.class, "titleText", "getTitleText()Ljava/lang/String;", 0), new MutablePropertyReference1Impl(SettingNavigationRowView.class, "subtitleText", "getSubtitleText()Ljava/lang/String;", 0)};
    public static final int $stable = 8;
    private final MeridianIcon icon;
    private final MeridianText subtitle;

    /* JADX INFO: renamed from: subtitleText$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty subtitleText;
    private final MeridianText title;

    /* JADX INFO: renamed from: titleText$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty titleText;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingNavigationRowView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        View.inflate(getContext(), R.layout.setting_navigation_row, this);
        setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        ResourceUtils resourceUtils = ResourceUtils.INSTANCE;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        setBackgroundColor(ResourceUtils.getColorFromAttr$default(resourceUtils, context2, R.attr.meridianThemeBackgroundPrimaryDefault, null, false, 12, null));
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.margin_kratos_default);
        setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        setClickable(true);
        View viewFindViewById = findViewById(R.id.setting_navigation_row_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        MeridianText meridianText = (MeridianText) viewFindViewById;
        this.title = meridianText;
        View viewFindViewById2 = findViewById(R.id.setting_navigation_row_subtitle);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        MeridianText meridianText2 = (MeridianText) viewFindViewById2;
        this.subtitle = meridianText2;
        View viewFindViewById3 = findViewById(R.id.setting_navigation_row_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.icon = (MeridianIcon) viewFindViewById3;
        this.titleText = TextViewExtensionsKt.textDelegate(meridianText);
        this.subtitleText = TextViewExtensionsKt.textDelegate(meridianText2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingNavigationRowView(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        View.inflate(getContext(), R.layout.setting_navigation_row, this);
        setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        ResourceUtils resourceUtils = ResourceUtils.INSTANCE;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        setBackgroundColor(ResourceUtils.getColorFromAttr$default(resourceUtils, context2, R.attr.meridianThemeBackgroundPrimaryDefault, null, false, 12, null));
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.margin_kratos_default);
        setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        setClickable(true);
        View viewFindViewById = findViewById(R.id.setting_navigation_row_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        MeridianText meridianText = (MeridianText) viewFindViewById;
        this.title = meridianText;
        View viewFindViewById2 = findViewById(R.id.setting_navigation_row_subtitle);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        MeridianText meridianText2 = (MeridianText) viewFindViewById2;
        this.subtitle = meridianText2;
        View viewFindViewById3 = findViewById(R.id.setting_navigation_row_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.icon = (MeridianIcon) viewFindViewById3;
        this.titleText = TextViewExtensionsKt.textDelegate(meridianText);
        this.subtitleText = TextViewExtensionsKt.textDelegate(meridianText2);
        initView$default(this, attrs, 0, 2, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingNavigationRowView(Context context, AttributeSet attrs, int i2) {
        super(context, attrs, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        View.inflate(getContext(), R.layout.setting_navigation_row, this);
        setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        ResourceUtils resourceUtils = ResourceUtils.INSTANCE;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        setBackgroundColor(ResourceUtils.getColorFromAttr$default(resourceUtils, context2, R.attr.meridianThemeBackgroundPrimaryDefault, null, false, 12, null));
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.margin_kratos_default);
        setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        setClickable(true);
        View viewFindViewById = findViewById(R.id.setting_navigation_row_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        MeridianText meridianText = (MeridianText) viewFindViewById;
        this.title = meridianText;
        View viewFindViewById2 = findViewById(R.id.setting_navigation_row_subtitle);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        MeridianText meridianText2 = (MeridianText) viewFindViewById2;
        this.subtitle = meridianText2;
        View viewFindViewById3 = findViewById(R.id.setting_navigation_row_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.icon = (MeridianIcon) viewFindViewById3;
        this.titleText = TextViewExtensionsKt.textDelegate(meridianText);
        this.subtitleText = TextViewExtensionsKt.textDelegate(meridianText2);
        initView(attrs, i2);
    }

    private final void initView(AttributeSet attrs, int defStyleAttr) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, R.styleable.SettingNavigationRowView, defStyleAttr, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.title.setText(typedArrayObtainStyledAttributes.getString(R.styleable.SettingNavigationRowView_titleText));
        this.subtitle.setText(typedArrayObtainStyledAttributes.getString(R.styleable.SettingNavigationRowView_subtitleText));
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
    }

    public static /* synthetic */ void initView$default(SettingNavigationRowView settingNavigationRowView, AttributeSet attributeSet, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        settingNavigationRowView.initView(attributeSet, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getSubtitleText() {
        return (String) this.subtitleText.getValue(this, $$delegatedProperties[1]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getTitleText() {
        return (String) this.titleText.getValue(this, $$delegatedProperties[0]);
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        this.icon.setVisibility(enabled ? 0 : 8);
    }

    public final void setSubtitleText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.subtitleText.setValue(this, $$delegatedProperties[1], str);
    }

    public final void setTitleText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.titleText.setValue(this, $$delegatedProperties[0], str);
    }
}
