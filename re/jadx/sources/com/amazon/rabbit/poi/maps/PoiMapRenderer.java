package com.amazon.rabbit.poi.maps;

import androidx.annotation.UiThread;
import com.amazon.lmmaps.poisearch.TripOption;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: PoiMapLoader.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\bg\u0018\u00002\u00020\u0001:\u0001\u0018J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH&J\u0010\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH&J\u0018\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0012H&J\b\u0010\u0013\u001a\u00020\u000bH&J\b\u0010\u0014\u001a\u00020\u000bH&J\b\u0010\u0015\u001a\u00020\u000bH&J\b\u0010\u0016\u001a\u00020\u000bH&J\b\u0010\u0017\u001a\u00020\u000bH&R\u001a\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u0004\u0018\u00010\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u0019À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/poi/maps/PoiMapRenderer;", "", "tripOptions", "", "Lcom/amazon/lmmaps/poisearch/TripOption;", "getTripOptions", "()Ljava/util/List;", "selectedOption", "getSelectedOption", "()Lcom/amazon/lmmaps/poisearch/TripOption;", "addListener", "", "listener", "Lcom/amazon/rabbit/poi/maps/PoiMapRenderer$Listener;", "removeListener", "renderPoi", "tripOption", "isSelected", "", "hidePoi", "showPoi", "clearPoi", "clearUnselectedPoi", "clearSelection", "Listener", "RabbitPOI-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@UiThread
public interface PoiMapRenderer {

    /* JADX INFO: compiled from: PoiMapLoader.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/poi/maps/PoiMapRenderer$Listener;", "", "selectedOptionChanged", "", "selectedOption", "Lcom/amazon/lmmaps/poisearch/TripOption;", "unselectedOption", "RabbitPOI-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    @UiThread
    public interface Listener {
        void selectedOptionChanged(TripOption selectedOption, TripOption unselectedOption);
    }

    void addListener(Listener listener);

    void clearPoi();

    void clearSelection();

    void clearUnselectedPoi();

    TripOption getSelectedOption();

    List<TripOption> getTripOptions();

    void hidePoi();

    void removeListener(Listener listener);

    void renderPoi(TripOption tripOption, boolean isSelected);

    void showPoi();
}
