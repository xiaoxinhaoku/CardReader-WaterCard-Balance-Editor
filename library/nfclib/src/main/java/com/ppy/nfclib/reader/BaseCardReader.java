package com.ppy.nfclib.reader;

import android.app.Activity;
import android.nfc.NfcAdapter;
import android.nfc.Tag;
import android.nfc.TagLostException;
import android.nfc.tech.IsoDep;
import android.os.Handler;
import android.os.HandlerThread;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.ppy.nfclib.CardReaderInnerCallback;
import com.ppy.nfclib.exception.ConnectTagException;
import com.ppy.nfclib.util.Logger;
import java.io.IOException;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: BaseCardReader.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\b\u0010#\u001a\u00020$H\u0002J\u0010\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020'H\u0002J\u0010\u0010(\u001a\u00020$2\u0006\u0010&\u001a\u00020'H\u0016J\u0010\u0010)\u001a\u00020$2\u0006\u0010*\u001a\u00020\nH\u0002J\b\u0010+\u001a\u00020$H\u0002J\u0006\u0010,\u001a\u00020$J\u0010\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020.H\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u00020\n8@X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0011\u001a\u0004\u0018\u00010\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0017\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010\u001c\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u0016\u001a\u0004\b\u001e\u0010\u001fR\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/ppy/nfclib/reader/BaseCardReader;", "Lcom/ppy/nfclib/reader/NfcCardReader;", "activity", "Landroid/app/Activity;", "mCardReaderInnerCallback", "Lcom/ppy/nfclib/CardReaderInnerCallback;", "(Landroid/app/Activity;Lcom/ppy/nfclib/CardReaderInnerCallback;)V", "getActivity", "()Landroid/app/Activity;", "isCardConnected", "", "isCardConnected$nfclib_release", "()Z", "setCardConnected$nfclib_release", "(Z)V", "getMCardReaderInnerCallback", "()Lcom/ppy/nfclib/CardReaderInnerCallback;", "mDefaultNfcAdapter", "Landroid/nfc/NfcAdapter;", "getMDefaultNfcAdapter", "()Landroid/nfc/NfcAdapter;", "mDefaultNfcAdapter$delegate", "Lkotlin/Lazy;", "mHandler", "Landroid/os/Handler;", "getMHandler", "()Landroid/os/Handler;", "mHandler$delegate", "mHandlerThread", "Landroid/os/HandlerThread;", "getMHandlerThread", "()Landroid/os/HandlerThread;", "mHandlerThread$delegate", "mIsoDep", "Landroid/nfc/tech/IsoDep;", "checkConnected", "", "connectCard", "tag", "Landroid/nfc/Tag;", "dispatchTag", "doOnCardConnected", "isConnected", "startCheckThread", "stopCheckThread", "transceive", "", "data", "nfclib_release"}, k = 1, mv = {1, 5, 1}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
public abstract class BaseCardReader implements NfcCardReader {
    private final Activity activity;
    private boolean isCardConnected;
    private final CardReaderInnerCallback mCardReaderInnerCallback;

    /* JADX INFO: renamed from: mDefaultNfcAdapter$delegate, reason: from kotlin metadata */
    private final Lazy mDefaultNfcAdapter;

    /* JADX INFO: renamed from: mHandler$delegate, reason: from kotlin metadata */
    private final Lazy mHandler;

    /* JADX INFO: renamed from: mHandlerThread$delegate, reason: from kotlin metadata */
    private final Lazy mHandlerThread;
    private IsoDep mIsoDep;

    public BaseCardReader(Activity activity, CardReaderInnerCallback cardReaderInnerCallback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
        this.mCardReaderInnerCallback = cardReaderInnerCallback;
        this.mDefaultNfcAdapter = LazyKt.lazy(new Function0<NfcAdapter>() { // from class: com.ppy.nfclib.reader.BaseCardReader$mDefaultNfcAdapter$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final NfcAdapter invoke() {
                return NfcAdapter.getDefaultAdapter(this.this$0.getActivity());
            }
        });
        this.mHandlerThread = LazyKt.lazy(new Function0<HandlerThread>() { // from class: com.ppy.nfclib.reader.BaseCardReader$mHandlerThread$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final HandlerThread invoke() {
                return new HandlerThread("checkConnectThread");
            }
        });
        this.mHandler = LazyKt.lazy(new Function0<Handler>() { // from class: com.ppy.nfclib.reader.BaseCardReader$mHandler$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Handler invoke() {
                return new Handler(this.this$0.getMHandlerThread().getLooper());
            }
        });
        startCheckThread();
    }

    @Override // com.ppy.nfclib.reader.NfcCardReader
    public boolean checkNfc() {
        return NfcCardReader.DefaultImpls.checkNfc(this);
    }

    @Override // com.ppy.nfclib.reader.NfcCardReader
    public void disableCardReader() {
        NfcCardReader.DefaultImpls.disableCardReader(this);
    }

    @Override // com.ppy.nfclib.reader.NfcCardReader
    public void enablePlatformSound(boolean z) {
        NfcCardReader.DefaultImpls.enablePlatformSound(this, z);
    }

    @Override // com.ppy.nfclib.reader.NfcCardReader
    public Activity getActivity() {
        return this.activity;
    }

    @Override // com.ppy.nfclib.reader.NfcCardReader
    public CardReaderInnerCallback getMCardReaderInnerCallback() {
        return this.mCardReaderInnerCallback;
    }

    @Override // com.ppy.nfclib.reader.NfcCardReader
    public void setReaderPresenceCheckDelay(int i) {
        NfcCardReader.DefaultImpls.setReaderPresenceCheckDelay(this, i);
    }

    public final void setCardConnected$nfclib_release(boolean z) {
        this.isCardConnected = z;
    }

    public final boolean isCardConnected$nfclib_release() {
        if (!this.isCardConnected) {
            return false;
        }
        IsoDep isoDep = this.mIsoDep;
        return isoDep == null ? false : isoDep.isConnected();
    }

    public final NfcAdapter getMDefaultNfcAdapter() {
        return (NfcAdapter) this.mDefaultNfcAdapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HandlerThread getMHandlerThread() {
        return (HandlerThread) this.mHandlerThread.getValue();
    }

    private final Handler getMHandler() {
        return (Handler) this.mHandler.getValue();
    }

    @Override // com.ppy.nfclib.reader.NfcCardReader
    public byte[] transceive(byte[] data) throws IOException {
        Intrinsics.checkNotNullParameter(data, "data");
        IsoDep isoDep = this.mIsoDep;
        byte[] bArrTransceive = isoDep == null ? null : isoDep.transceive(data);
        if (bArrTransceive != null) {
            return bArrTransceive;
        }
        throw new TagLostException("IsoDep is null");
    }

    public synchronized void dispatchTag(Tag tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Logger.INSTANCE.get().println(Intrinsics.stringPlus("dispatchTag: ", Arrays.toString(tag.getTechList())));
        String string = Arrays.toString(tag.getTechList());
        Intrinsics.checkNotNullExpressionValue(string, "toString(tag.techList)");
        String name = IsoDep.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "IsoDep::class.java.name");
        if (StringsKt.contains$default((CharSequence) string, (CharSequence) name, false, 2, (Object) null)) {
            connectCard(tag);
        }
    }

    private final synchronized void connectCard(Tag tag) {
        CardReaderInnerCallback mCardReaderInnerCallback;
        try {
            if (this.mIsoDep != null) {
                Logger.INSTANCE.get().println("connectCard(): card connecting");
                return;
            }
            IsoDep isoDep = IsoDep.get(tag);
            this.mIsoDep = isoDep;
            Unit unit = null;
            if (isoDep != null) {
                try {
                    isoDep.connect();
                    doOnCardConnected(true);
                    unit = Unit.INSTANCE;
                } catch (IOException e) {
                    Logger.INSTANCE.get().println(Intrinsics.stringPlus("connectCard exception = ", e.getMessage()), e);
                    this.mIsoDep = null;
                    CardReaderInnerCallback mCardReaderInnerCallback2 = getMCardReaderInnerCallback();
                    if (mCardReaderInnerCallback2 != null) {
                        mCardReaderInnerCallback2.onException(new ConnectTagException("BasicTagTechnology connect fail"));
                        unit = Unit.INSTANCE;
                    }
                }
            }
            if (unit == null && (mCardReaderInnerCallback = getMCardReaderInnerCallback()) != null) {
                mCardReaderInnerCallback.onException(new ConnectTagException("IsoDep is null"));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private final void doOnCardConnected(boolean isConnected) {
        this.isCardConnected = isConnected;
        if (isConnected) {
            CardReaderInnerCallback mCardReaderInnerCallback = getMCardReaderInnerCallback();
            if (mCardReaderInnerCallback != null) {
                mCardReaderInnerCallback.onCardConnected(true);
            }
            checkConnected();
            return;
        }
        this.mIsoDep = null;
        CardReaderInnerCallback mCardReaderInnerCallback2 = getMCardReaderInnerCallback();
        if (mCardReaderInnerCallback2 == null) {
            return;
        }
        mCardReaderInnerCallback2.onCardConnected(false);
    }

    private final void checkConnected() {
        getMHandler().postDelayed(new Runnable() { // from class: com.ppy.nfclib.reader.BaseCardReader$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                BaseCardReader.m165checkConnected$lambda3(this.f$0);
            }
        }, 500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: checkConnected$lambda-3, reason: not valid java name */
    public static final void m165checkConnected$lambda3(BaseCardReader this$0) {
        Unit unit;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        IsoDep isoDep = this$0.mIsoDep;
        if (isoDep == null) {
            unit = null;
        } else {
            if (isoDep.isConnected()) {
                this$0.checkConnected();
            } else {
                this$0.doOnCardConnected(false);
            }
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            this$0.doOnCardConnected(false);
        }
    }

    private final void startCheckThread() {
        getMHandlerThread().start();
    }

    public final void stopCheckThread() {
        getMHandler().removeCallbacksAndMessages(null);
        getMHandlerThread().quitSafely();
    }
}
