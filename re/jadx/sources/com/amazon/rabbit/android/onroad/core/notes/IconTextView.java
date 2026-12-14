package com.amazon.rabbit.android.onroad.core.notes;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.core.text.HtmlCompat;
import com.amazon.meridian.icon.MeridianIcon;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.onroad.core.R;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import com.amazon.rds.icon.MeridianIconExtensionKt;
import com.amazon.rds.icon.RDSIcon;
import com.facebook.react.uimanager.ViewProps;
import com.withpersona.sdk2.inquiry.shared.ui.Pi2NavigationBar$$ExternalSyntheticLambda0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: IconTextView.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bB!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bB-\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0004\u0010\u0012J\u000e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\rJ\u000e\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020 J\u000e\u0010!\u001a\u00020\u001c2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0010\u0010\"\u001a\u00020\u001c2\b\u0010#\u001a\u0004\u0018\u00010\u0011J\u000e\u0010$\u001a\u00020\u001c2\u0006\u0010\u000e\u001a\u00020\u000fJ\u001c\u0010%\u001a\u00020\u001c2\u0006\u0010&\u001a\u00020\u000f2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u001c0(J\b\u0010)\u001a\u00020\u001cH\u0002J\u001a\u0010*\u001a\u00020\u001c2\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\nH\u0002R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/notes/IconTextView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", ExtendedNewsfeedRow.ICON, "Lcom/amazon/rds/icon/RDSIcon;", "text", "", "textType", "Lcom/amazon/meridian/text/MeridianText$Type;", "(Landroid/content/Context;Lcom/amazon/rds/icon/RDSIcon;Ljava/lang/String;Lcom/amazon/meridian/text/MeridianText$Type;)V", "titleIconView", "Lcom/amazon/meridian/icon/MeridianIcon;", "getTitleIconView", "()Lcom/amazon/meridian/icon/MeridianIcon;", "bulletView", "Lcom/amazon/meridian/text/MeridianText;", "bodyTextView", "linkTextView", "setIcon", "", "drawableRes", "setBulletVisible", ViewProps.VISIBLE, "", "setBodyText", "setBodyType", "type", "setBodyTextSpanned", "setLinkView", "linkText", ViewProps.ON_CLICK, "Lkotlin/Function0;", "onViewUpdated", "initView", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class IconTextView extends LinearLayout {
    private final MeridianText bodyTextView;
    private final MeridianText bulletView;
    private final MeridianText linkTextView;
    private final MeridianIcon titleIconView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IconTextView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        View.inflate(getContext(), R.layout.icon_text_view, this);
        View viewFindViewById = findViewById(R.id.icon_image);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.titleIconView = (MeridianIcon) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.bullet_dark);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.bulletView = (MeridianText) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.icon_text_display_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.bodyTextView = (MeridianText) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.link_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.linkTextView = (MeridianText) viewFindViewById4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IconTextView(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        View.inflate(getContext(), R.layout.icon_text_view, this);
        View viewFindViewById = findViewById(R.id.icon_image);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.titleIconView = (MeridianIcon) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.bullet_dark);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.bulletView = (MeridianText) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.icon_text_display_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.bodyTextView = (MeridianText) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.link_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.linkTextView = (MeridianText) viewFindViewById4;
        initView$default(this, attrs, 0, 2, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IconTextView(Context context, AttributeSet attrs, int i2) {
        super(context, attrs, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        View.inflate(getContext(), R.layout.icon_text_view, this);
        View viewFindViewById = findViewById(R.id.icon_image);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.titleIconView = (MeridianIcon) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.bullet_dark);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.bulletView = (MeridianText) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.icon_text_display_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.bodyTextView = (MeridianText) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.link_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.linkTextView = (MeridianText) viewFindViewById4;
        initView(attrs, i2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IconTextView(Context context, RDSIcon icon, String text, MeridianText.Type type) {
        this(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(text, "text");
        setIcon(icon);
        setBodyText(text);
        setBodyType(type);
        setBulletVisible(false);
    }

    public /* synthetic */ IconTextView(Context context, RDSIcon rDSIcon, String str, MeridianText.Type type, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, rDSIcon, str, (i2 & 8) != 0 ? null : type);
    }

    private final void initView(AttributeSet attrs, int defStyleAttr) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, R.styleable.IconTextView, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        setBulletVisible(typedArrayObtainStyledAttributes.getBoolean(R.styleable.IconTextView_bulletVisibility, false));
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.IconTextView_displayIcon)) {
            this.titleIconView.setCustomIcon(typedArrayObtainStyledAttributes.getDrawable(R.styleable.IconTextView_displayIcon));
        }
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.IconTextView_displayBodyText);
        if (string == null) {
            string = "";
        }
        setBodyText(string);
    }

    public static /* synthetic */ void initView$default(IconTextView iconTextView, AttributeSet attributeSet, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        iconTextView.initView(attributeSet, i2);
    }

    private final void onViewUpdated() {
        invalidate();
        requestLayout();
    }

    public final MeridianIcon getTitleIconView() {
        return this.titleIconView;
    }

    public final void setBodyText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.bodyTextView.setText(text);
        this.bodyTextView.setVisibility(StringsKt__StringsKt.isBlank(text) ^ true ? 0 : 8);
        onViewUpdated();
    }

    public final void setBodyTextSpanned(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.bodyTextView.setText(HtmlCompat.fromHtml(text, 0));
        this.bodyTextView.setVisibility(StringsKt__StringsKt.isBlank(text) ^ true ? 0 : 8);
        onViewUpdated();
    }

    public final void setBodyType(MeridianText.Type type) {
        if (type != null) {
            this.bodyTextView.setType(type);
        }
    }

    public final void setBulletVisible(boolean visible) {
        this.bulletView.setVisibility(visible ? 0 : 8);
        onViewUpdated();
    }

    public final void setIcon(RDSIcon drawableRes) {
        Intrinsics.checkNotNullParameter(drawableRes, "drawableRes");
        MeridianIconExtensionKt.setRdsIcon(this.titleIconView, drawableRes);
        if (drawableRes == RDSIcon.SAFETY_DOG) {
            this.titleIconView.setTint(getResources().getColor(R.color.meridianRed400, getContext().getTheme()));
        }
        if (drawableRes == RDSIcon.ACCESSIBILITY) {
            this.titleIconView.setTint(getResources().getColor(R.color.meridianBlue500, getContext().getTheme()));
        }
        onViewUpdated();
    }

    public final void setLinkView(String linkText, Function0<Unit> onClick) {
        Intrinsics.checkNotNullParameter(linkText, "linkText");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.linkTextView.setText(linkText);
        this.linkTextView.setOnClickListener(new Pi2NavigationBar$$ExternalSyntheticLambda0(1, onClick));
        this.linkTextView.setVisibility(0);
    }
}
