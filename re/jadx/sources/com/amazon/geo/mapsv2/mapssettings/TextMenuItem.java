package com.amazon.geo.mapsv2.mapssettings;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.amazon.geo.mapsv2.R;
import com.amazon.maps.visual.model.MapsSettingsMenuItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TextMenuItem.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0013"}, d2 = {"Lcom/amazon/geo/mapsv2/mapssettings/TextMenuItem;", "Lcom/amazon/maps/visual/model/MapsSettingsMenuItem;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "text", "", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "onCloseListener", "Lcom/amazon/maps/visual/model/MapsSettingsMenuItem$OnCloseListener;", "getOnCloseListener", "()Lcom/amazon/maps/visual/model/MapsSettingsMenuItem$OnCloseListener;", "setOnCloseListener", "(Lcom/amazon/maps/visual/model/MapsSettingsMenuItem$OnCloseListener;)V", "onAttach", "", "getView", "Landroid/view/View;", "Astrogator_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class TextMenuItem extends FrameLayout implements MapsSettingsMenuItem {
    private MapsSettingsMenuItem.OnCloseListener onCloseListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextMenuItem(Context context, String text) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(text, "text");
        LayoutInflater.from(context).inflate(R.layout.maps_settings_text_item, this);
        ((TextView) findViewById(R.id.instruction_text)).setText(text);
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
        setClickable(false);
    }

    @Override // com.amazon.maps.visual.model.MapsSettingsMenuItem
    public void setOnCloseListener(MapsSettingsMenuItem.OnCloseListener onCloseListener) {
        this.onCloseListener = onCloseListener;
    }
}
