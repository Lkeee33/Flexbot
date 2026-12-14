package com.amazon.geo.mapsv2.mapssettings;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.amazon.geo.mapsv2.R;
import com.amazon.geo.mapsv2.util.PlatformExtensionsKt;
import com.amazon.majixplatform.log.MLog;
import com.amazon.majixplatform.settings.BottomSheet;
import com.amazon.majixplatform.settings.MapsThemeProvider;
import com.amazon.maps.visual.model.MapsSettingsMenuItem;
import com.amazon.maps.visual.model.MapsSettingsMenuOptions;
import com.amazon.maps.visual.model.SettingsMenuProvider;
import java.util.Comparator;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import org.maplibre.android.maps.MapView;

/* JADX INFO: compiled from: MapsSettingsMenu.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u000e\u001a\u00020\rJ\u000e\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\u0005J\u0018\u0010\u0013\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0010\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0002\u001a\u00020\u0003H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/amazon/geo/mapsv2/mapssettings/MapsSettingsMenu;", "", "context", "Landroid/content/Context;", "mapView", "Lorg/maplibre/android/maps/MapView;", "settingsMenuProvider", "Lcom/amazon/maps/visual/model/SettingsMenuProvider;", "<init>", "(Landroid/content/Context;Lorg/maplibre/android/maps/MapView;Lcom/amazon/maps/visual/model/SettingsMenuProvider;)V", "bottomSheet", "Lcom/amazon/majixplatform/settings/BottomSheet;", "show", "", "dismiss", "addMenuItem", "menuItem", "Lcom/amazon/maps/visual/model/MapsSettingsMenuItem;", "getMapView", "createMapsSettingsMenu", "setMenuTitle", "title", "", "getSeparator", "Landroid/view/View;", "Companion", "Astrogator_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MapsSettingsMenu {
    private static final String SEPARATOR_COLOR = "#999999";
    private static final int SEPARATOR_HEIGHT = 1;
    private BottomSheet bottomSheet;
    private final MapView mapView;
    private final SettingsMenuProvider settingsMenuProvider;

    public MapsSettingsMenu(Context context, MapView mapView, SettingsMenuProvider settingsMenuProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mapView, "mapView");
        Intrinsics.checkNotNullParameter(settingsMenuProvider, "settingsMenuProvider");
        this.mapView = mapView;
        this.settingsMenuProvider = settingsMenuProvider;
        MapsThemeProvider mapsThemeProvider = MapsThemeProvider.INSTANCE;
        Context context2 = mapView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        View viewInflate = LayoutInflater.from(mapsThemeProvider.getThemedWrappedContextWithIndigoSupport(context2)).inflate(R.layout.maps_settings_menu, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.LinearLayout");
        BottomSheet bottomSheet = BottomSheet.INSTANCE.getBottomSheet(context, (LinearLayout) viewInflate);
        this.bottomSheet = bottomSheet;
        ((ImageView) bottomSheet.getContentView().findViewById(R.id.close_maps_settings)).setOnClickListener(new MapsSettingsMenu$$ExternalSyntheticLambda0(this, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(MapsSettingsMenu mapsSettingsMenu, View view) {
        MLog mLog = MLog.INSTANCE;
        PlatformExtensionsKt.getLOG_TAG(mapsSettingsMenu);
        mapsSettingsMenu.bottomSheet.dismiss();
    }

    private final void createMapsSettingsMenu(BottomSheet bottomSheet, Context context) {
        MLog mLog = MLog.INSTANCE;
        PlatformExtensionsKt.getLOG_TAG(this);
        LinearLayout linearLayout = (LinearLayout) bottomSheet.getContentView().findViewById(R.id.maps_settings_menu_items);
        linearLayout.removeAllViews();
        String string = this.mapView.getContext().getString(R.string.maps_settings_menu_text);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        setMenuTitle(string);
        for (MapsSettingsMenuItem mapsSettingsMenuItem : CollectionsKt___CollectionsKt.sortedWith(this.settingsMenuProvider.getMenuItems(), new Comparator() { // from class: com.amazon.geo.mapsv2.mapssettings.MapsSettingsMenu$createMapsSettingsMenu$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(T t2, T t3) {
                return ComparisonsKt__ComparisonsKt.compareValues(((MapsSettingsMenuItem) t2).getSection(), ((MapsSettingsMenuItem) t3).getSection());
            }
        })) {
            if (ArraysKt___ArraysKt.contains(MapsSettingsMenuOptions.Section.values(), mapsSettingsMenuItem.getSection())) {
                MLog mLog2 = MLog.INSTANCE;
                PlatformExtensionsKt.getLOG_TAG(this);
                Objects.toString(mapsSettingsMenuItem.getSection());
                mapsSettingsMenuItem.onAttach();
                View view = mapsSettingsMenuItem.getView();
                view.setContentDescription(mapsSettingsMenuItem.getSection().toString());
                if (view.getParent() != null) {
                    ViewParent parent = view.getParent();
                    Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                    ((ViewGroup) parent).removeView(view);
                }
                linearLayout.addView(view);
                linearLayout.addView(getSeparator(context));
            }
        }
    }

    private final View getSeparator(Context context) {
        View view = new View(context);
        view.setLayoutParams(new ViewGroup.LayoutParams(-1, PlatformExtensionsKt.pixelsFromDisplayPixels(1, context)));
        view.setBackgroundColor(Color.parseColor(SEPARATOR_COLOR));
        return view;
    }

    private final void setMenuTitle(String title) {
        ((TextView) this.bottomSheet.getContentView().findViewById(R.id.maps_settings_title)).setText(title);
    }

    public final void addMenuItem(MapsSettingsMenuItem menuItem) {
        Intrinsics.checkNotNullParameter(menuItem, "menuItem");
        this.settingsMenuProvider.addMenuItem(menuItem);
    }

    public final void dismiss() {
        this.bottomSheet.dismiss();
    }

    public final MapView getMapView() {
        return this.mapView;
    }

    public final void show() {
        BottomSheet bottomSheet = this.bottomSheet;
        Context context = this.mapView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        createMapsSettingsMenu(bottomSheet, context);
        this.bottomSheet.show();
    }
}
