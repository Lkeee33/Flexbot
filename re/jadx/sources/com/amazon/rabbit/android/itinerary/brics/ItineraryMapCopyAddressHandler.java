package com.amazon.rabbit.android.itinerary.brics;

import com.amazon.rabbit.android.shared.resources.Clipboard;
import com.amazon.rabbitkirchhoff.locationcadence.LocationCadenceMessageParser;
import com.amazon.simplex.CommandHandler;
import com.amazon.simplex.EventDispatcher;
import com.amazon.simplex.SimplexScheduler;
import com.amazon.simplex.SimplexSchedulers;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ItineraryMapCopyAddressHandler.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00022\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0010H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/itinerary/brics/ItineraryMapCopyAddressHandler;", "Lcom/amazon/simplex/CommandHandler;", "Lcom/amazon/rabbit/android/itinerary/brics/ItineraryMapCommand;", "Lcom/amazon/rabbit/android/itinerary/brics/ItineraryMapEvent;", "clipboard", "Lcom/amazon/rabbit/android/shared/resources/Clipboard;", "<init>", "(Lcom/amazon/rabbit/android/shared/resources/Clipboard;)V", "simplexScheduler", "Lcom/amazon/simplex/SimplexScheduler;", "getSimplexScheduler", "()Lcom/amazon/simplex/SimplexScheduler;", "handleCommand", "", LocationCadenceMessageParser.KEY_COMMAND, "dispatcher", "Lcom/amazon/simplex/EventDispatcher;", "RabbitAndroidItinerary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class ItineraryMapCopyAddressHandler implements CommandHandler<ItineraryMapCommand, ItineraryMapEvent> {
    private final Clipboard clipboard;
    private final SimplexScheduler simplexScheduler;

    @Inject
    public ItineraryMapCopyAddressHandler(Clipboard clipboard) {
        Intrinsics.checkNotNullParameter(clipboard, "clipboard");
        this.clipboard = clipboard;
        this.simplexScheduler = SimplexSchedulers.INSTANCE.main();
    }

    @Override // com.amazon.simplex.CommandHandler
    public SimplexScheduler getSimplexScheduler() {
        return this.simplexScheduler;
    }

    @Override // com.amazon.simplex.CommandHandler
    public void handleCommand(ItineraryMapCommand command, EventDispatcher<? super ItineraryMapEvent> dispatcher) {
        Intrinsics.checkNotNullParameter(command, "command");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        if (command instanceof ItineraryMapCommand.CopyToClipBoard) {
            Clipboard.copyToClipboard$default(this.clipboard, null, ((ItineraryMapCommand.CopyToClipBoard) command).getAddress(), 1, null);
        }
    }

    @Override // com.amazon.simplex.CommandHandler
    public /* bridge */ void onDestroy() {
        super.onDestroy();
    }
}
