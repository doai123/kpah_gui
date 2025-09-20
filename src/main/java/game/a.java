package game;

import defpackage.gj;
import javax.microedition.io.Connector;
import javax.wireless.messaging.MessageConnection;
import javax.wireless.messaging.TextMessage;

/* loaded from: KPAH_225.jar:game/a.class */
final class a implements Runnable {
    private final String a;
    private final String b;
    private final gj c;
    private final gj d;

    a(String str, String str2, gj gjVar, gj gjVar2) {
        this.a = str;
        this.b = str2;
        this.c = gjVar;
        this.d = gjVar2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            MessageConnection messageConnectionOpen = Connector.open(this.a);
            TextMessage textMessageNewMessage = messageConnectionOpen.newMessage("text");
            textMessageNewMessage.setAddress(this.a);
            textMessageNewMessage.setPayloadText(this.b);
            messageConnectionOpen.send(textMessageNewMessage);
            this.c.a();
        } catch (Exception unused) {
            this.d.a();
        }
    }
}
