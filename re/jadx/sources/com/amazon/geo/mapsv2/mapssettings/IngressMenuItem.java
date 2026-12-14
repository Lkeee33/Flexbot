package com.amazon.geo.mapsv2.mapssettings;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.amazon.geo.mapsv2.R;
import com.amazon.geo.mapsv2.util.SharedDebouncedOnClickListener;
import com.amazon.maps.visual.model.MapsSettingsMenuItem;
import com.facebook.react.uimanager.ViewProps;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IngressMenuItem.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u00012\u00020\u0002B#\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0012H&J\b\u0010\u0014\u001a\u00020\u0015H\u0016R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0016"}, d2 = {"Lcom/amazon/geo/mapsv2/mapssettings/IngressMenuItem;", "Lcom/amazon/maps/visual/model/MapsSettingsMenuItem;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "text", "", "iconResId", "", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Integer;)V", "onCloseListener", "Lcom/amazon/maps/visual/model/MapsSettingsMenuItem$OnCloseListener;", "getOnCloseListener", "()Lcom/amazon/maps/visual/model/MapsSettingsMenuItem$OnCloseListener;", "setOnCloseListener", "(Lcom/amazon/maps/visual/model/MapsSettingsMenuItem$OnCloseListener;)V", "onAttach", "", ViewProps.ON_CLICK, "getView", "Landroid/view/View;", "Astrogator_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class IngressMenuItem extends ConstraintLayout implements MapsSettingsMenuItem {
    private MapsSettingsMenuItem.OnCloseListener onCloseListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IngressMenuItem(Context context, String text, Integer num) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(text, "text");
        LayoutInflater.from(context).inflate(R.layout.maps_settings_ingress_link, this);
        ((TextView) findViewById(R.id.ingress_text)).setText(text);
        if (num != null) {
            int iIntValue = num.intValue();
            ImageView imageView = (ImageView) findViewById(R.id.settings_menu_ingress_icon);
            imageView.setVisibility(0);
            imageView.setImageResource(iIntValue);
        }
    }

    public /* synthetic */ IngressMenuItem(Context context, String str, Integer num, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, (i2 & 4) != 0 ? null : num);
    }

    @Override // com.amazon.maps.visual.model.MapsSettingsMenuItem
    public MapsSettingsMenuItem.OnCloseListener getOnCloseListener() {
        return this.onCloseListener;
    }

    @Override // com.amazon.maps.visual.model.MapsSettingsMenuItem
    public View getView() {
        return this;
    }

    @Override // com.amazon.maps.visual.model.MapsSettingsMenuItem
    public void onAttach() {
        setClickable(true);
        setOnClickListener(new SharedDebouncedOnClickListener() { // from class: com.amazon.geo.mapsv2.mapssettings.IngressMenuItem$onAttach$sharedDebouncedOnClickListener$1
            {
                super(0L, null, 3, null);
            }

            @Override // com.amazon.geo.mapsv2.util.SharedDebouncedOnClickListener
            public void doClick(View view) {
                this.this$0.onClick();
                MapsSettingsMenuItem.OnCloseListener onCloseListener = this.this$0.getOnCloseListener();
                if (onCloseListener != null) {
                    onCloseListener.onClose();
                }
            }
        });
    }

    public abstract void onClick();

    @Override // com.amazon.maps.visual.model.MapsSettingsMenuItem
    public void setOnCloseListener(MapsSettingsMenuItem.OnCloseListener onCloseListener) {
        this.onCloseListener = onCloseListener;
    }
}
