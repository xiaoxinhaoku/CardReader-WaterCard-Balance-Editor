package com.ppy.nfclib;

import android.content.Intent;
import android.nfc.Tag;
import androidx.activity.ComponentActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import com.ppy.nfclib.reader.BaseCardReader;
import com.ppy.nfclib.reader.NfcCardReader;
import com.ppy.nfclib.util.Logger;
import com.ppy.nfclib.util.Printer;
import com.ppy.nfclib.util.Util;
import java.io.IOException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NfcManagerCompat.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002*\u0002\u0010\u0019\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\fJ\u0012\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0002J\b\u0010#\u001a\u00020\u0007H\u0016J\u0010\u0010$\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0016J\u0010\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0016J\u0010\u0010)\u001a\u00020(2\u0006\u0010'\u001a\u00020(H\u0016R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0011R\u001b\u0010\u0012\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u0018\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u0006*"}, d2 = {"Lcom/ppy/nfclib/NfcManagerCompat;", "Lcom/ppy/nfclib/INfcManagerCompat;", "activity", "Landroidx/activity/ComponentActivity;", "delay", "", "enableSound", "", "printer", "Lcom/ppy/nfclib/util/Printer;", "cardOperatorListener", "Lcom/ppy/nfclib/CardOperatorListener;", "(Landroidx/activity/ComponentActivity;IZLcom/ppy/nfclib/util/Printer;Lcom/ppy/nfclib/CardOperatorListener;)V", "getCardOperatorListener", "()Lcom/ppy/nfclib/CardOperatorListener;", "mCallback", "com/ppy/nfclib/NfcManagerCompat$mCallback$1", "Lcom/ppy/nfclib/NfcManagerCompat$mCallback$1;", "mCardReader", "Lcom/ppy/nfclib/reader/BaseCardReader;", "getMCardReader", "()Lcom/ppy/nfclib/reader/BaseCardReader;", "mCardReader$delegate", "Lkotlin/Lazy;", "mNfcStateBroadcastReceiver", "com/ppy/nfclib/NfcManagerCompat$mNfcStateBroadcastReceiver$2$1", "getMNfcStateBroadcastReceiver", "()Lcom/ppy/nfclib/NfcManagerCompat$mNfcStateBroadcastReceiver$2$1;", "mNfcStateBroadcastReceiver$delegate", "getPrinter", "()Lcom/ppy/nfclib/util/Printer;", "dispatchIntent", "", "intent", "Landroid/content/Intent;", "isCardConnect", "onNewIntent", "sendData", "", "data", "", "tranceive", "nfclib_release"}, k = 1, mv = {1, 5, 1}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
public final class NfcManagerCompat implements INfcManagerCompat {
    private final CardOperatorListener cardOperatorListener;
    private int delay;
    private final NfcManagerCompat$mCallback$1 mCallback;

    /* JADX INFO: renamed from: mCardReader$delegate, reason: from kotlin metadata */
    private final Lazy mCardReader;

    /* JADX INFO: renamed from: mNfcStateBroadcastReceiver$delegate, reason: from kotlin metadata */
    private final Lazy mNfcStateBroadcastReceiver;
    private final Printer printer;

    public NfcManagerCompat(final ComponentActivity activity, int i, boolean z, Printer printer, CardOperatorListener cardOperatorListener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(printer, "printer");
        this.delay = i;
        this.printer = printer;
        this.cardOperatorListener = cardOperatorListener;
        this.mCallback = new NfcManagerCompat$mCallback$1(this);
        this.mCardReader = LazyKt.lazy(new Function0<BaseCardReader>() { // from class: com.ppy.nfclib.NfcManagerCompat$mCardReader$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final BaseCardReader invoke() {
                return NfcCardReader.INSTANCE.invoke(activity, this.mCallback);
            }
        });
        this.mNfcStateBroadcastReceiver = LazyKt.lazy(new Function0<NfcManagerCompat$mNfcStateBroadcastReceiver$2.AnonymousClass1>() { // from class: com.ppy.nfclib.NfcManagerCompat$mNfcStateBroadcastReceiver$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v0, types: [com.ppy.nfclib.NfcManagerCompat$mNfcStateBroadcastReceiver$2$1] */
            @Override // kotlin.jvm.functions.Function0
            public final AnonymousClass1 invoke() {
                final NfcManagerCompat nfcManagerCompat = this.this$0;
                return new NfcStatusChangeBroadcastReceiver() { // from class: com.ppy.nfclib.NfcManagerCompat$mNfcStateBroadcastReceiver$2.1
                    @Override // com.ppy.nfclib.NfcStatusChangeBroadcastReceiver
                    protected void onCardPayMode() {
                        super.onCardPayMode();
                        CardOperatorListener cardOperatorListener2 = nfcManagerCompat.getCardOperatorListener();
                        if (cardOperatorListener2 == null) {
                            return;
                        }
                        cardOperatorListener2.onCardPay();
                    }

                    @Override // com.ppy.nfclib.NfcStatusChangeBroadcastReceiver
                    protected void onNfcOff() {
                        super.onNfcOff();
                        CardOperatorListener cardOperatorListener2 = nfcManagerCompat.getCardOperatorListener();
                        if (cardOperatorListener2 == null) {
                            return;
                        }
                        cardOperatorListener2.onNfcEnable(false);
                    }

                    @Override // com.ppy.nfclib.NfcStatusChangeBroadcastReceiver
                    protected void onNfcOn() {
                        super.onNfcOn();
                        CardOperatorListener cardOperatorListener2 = nfcManagerCompat.getCardOperatorListener();
                        if (cardOperatorListener2 == null) {
                            return;
                        }
                        cardOperatorListener2.onNfcEnable(true);
                    }

                    @Override // com.ppy.nfclib.NfcStatusChangeBroadcastReceiver
                    protected void onNfcTurningOff() {
                        super.onNfcTurningOff();
                        CardOperatorListener cardOperatorListener2 = nfcManagerCompat.getCardOperatorListener();
                        if (cardOperatorListener2 == null) {
                            return;
                        }
                        cardOperatorListener2.onNfcTurning(false);
                    }

                    @Override // com.ppy.nfclib.NfcStatusChangeBroadcastReceiver
                    protected void onNfcTurningOn() {
                        super.onNfcTurningOn();
                        CardOperatorListener cardOperatorListener2 = nfcManagerCompat.getCardOperatorListener();
                        if (cardOperatorListener2 == null) {
                            return;
                        }
                        cardOperatorListener2.onNfcTurning(true);
                    }
                };
            }
        });
        Logger.INSTANCE.get().setUserPrinter(printer);
        if (this.delay < 0) {
            this.delay = 0;
        }
        getMCardReader().enablePlatformSound(z);
        getMCardReader().setReaderPresenceCheckDelay(this.delay);
        activity.getLifecycle().addObserver(new LifecycleObserver() { // from class: com.ppy.nfclib.NfcManagerCompat.1
            @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
            public final void onCreate() {
                activity.registerReceiver(this.getMNfcStateBroadcastReceiver(), NfcStatusChangeBroadcastReceiver.INSTANCE.getNfcBroadcastReceiverIntentFilter());
                this.dispatchIntent(activity.getIntent());
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
            public final void onResume() {
                if (this.getMCardReader().checkNfc()) {
                    this.getMCardReader().enableCardReader();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
            public final void onPause() {
                this.getMCardReader().disableCardReader();
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                activity.unregisterReceiver(this.getMNfcStateBroadcastReceiver());
                this.getMCardReader().stopCheckThread();
            }
        });
    }

    public /* synthetic */ NfcManagerCompat(ComponentActivity componentActivity, int i, boolean z, Printer printer, CardOperatorListener cardOperatorListener, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(componentActivity, (i2 & 2) != 0 ? 0 : i, (i2 & 4) != 0 ? true : z, printer, (i2 & 16) != 0 ? null : cardOperatorListener);
    }

    @Override // com.ppy.nfclib.INfcManagerCompat
    public String sendData(String str) throws IOException {
        return INfcManagerCompat.DefaultImpls.sendData(this, str);
    }

    @Override // com.ppy.nfclib.INfcManagerCompat
    public byte[] tranceive(String str) throws IOException {
        return INfcManagerCompat.DefaultImpls.tranceive(this, str);
    }

    public final CardOperatorListener getCardOperatorListener() {
        return this.cardOperatorListener;
    }

    public final Printer getPrinter() {
        return this.printer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BaseCardReader getMCardReader() {
        return (BaseCardReader) this.mCardReader.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NfcManagerCompat$mNfcStateBroadcastReceiver$2.AnonymousClass1 getMNfcStateBroadcastReceiver() {
        return (NfcManagerCompat$mNfcStateBroadcastReceiver$2.AnonymousClass1) this.mNfcStateBroadcastReceiver.getValue();
    }

    @Override // com.ppy.nfclib.INfcManagerCompat
    public boolean isCardConnect() {
        return getMCardReader().isCardConnected$nfclib_release();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dispatchIntent(Intent intent) {
        if (intent == null) {
            return;
        }
        Tag tag = (Tag) intent.getParcelableExtra("android.nfc.extra.TAG");
        if (tag != null) {
            getMCardReader().dispatchTag(tag);
        } else {
            Logger.INSTANCE.get().println("dispatchIntent: tag is null");
        }
    }

    @Override // com.ppy.nfclib.INfcManagerCompat
    public void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        dispatchIntent(intent);
    }

    @Override // com.ppy.nfclib.INfcManagerCompat
    public String sendData(byte[] data) throws IOException {
        Intrinsics.checkNotNullParameter(data, "data");
        return Util.INSTANCE.byteArrayToHexString(getMCardReader().transceive(data));
    }

    @Override // com.ppy.nfclib.INfcManagerCompat
    public byte[] tranceive(byte[] data) throws IOException {
        Intrinsics.checkNotNullParameter(data, "data");
        return getMCardReader().transceive(data);
    }
}
