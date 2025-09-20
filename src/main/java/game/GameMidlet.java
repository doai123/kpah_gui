package game;

import defpackage.aco;
import defpackage.acv;
import defpackage.bi;
import defpackage.gj;
import defpackage.go;
import defpackage.ls;
import defpackage.yi;
import defpackage.yv;
import java.io.IOException;
import java.io.InputStream;
import javax.microedition.io.Connector;
import javax.microedition.io.HttpConnection;
import javax.microedition.lcdui.Display;
import javax.microedition.midlet.MIDlet;

/* loaded from: KPAH_225.jar:game/GameMidlet.class */
public class GameMidlet extends MIDlet {
    private static acv i;
    public static GameMidlet a;
    public static String b = "2.2.5";
    public static String c = "0";
    public static String d = "-1";
    public static String e = "-1";
    public static String f = "";
    public static boolean g = false;
    public static int h = 72;

    public GameMidlet() {
        a = this;
        i = new acv();
        Display.getDisplay(this).setCurrent(i);
        i.d();
        yi.S.f = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v24, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v34, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v37 */
    /* JADX WARN: Type inference failed for: r0v38 */
    /* JADX WARN: Type inference failed for: r0v39 */
    /* JADX WARN: Type inference failed for: r0v40 */
    public final void a() throws IOException {
        i.c();
        i.sizeChanged(0, 0);
        yi.b();
        aco.a().a(bi.a());
        go.a().a = aco.a();
        yi.f();
        ls.a(0, (byte[]) null);
        yv.e().a();
        acv.z = false;
        InputStream resourceAsStream = getClass().getResourceAsStream("/agent.txt");
        if (resourceAsStream != null) {
            StringBuffer stringBuffer = new StringBuffer();
            StringBuffer Trim = stringBuffer;
            while (true) {
                try {
                    int i2 = resourceAsStream.read();
                    if (i2 == -1) {
                        break;
                    } else {
                        Trim = stringBuffer.append((char) i2);
                    }
                } catch (Exception e2) {
                    Trim.printStackTrace();
                }
            }
            Trim = stringBuffer.toString().trim();
            e = Trim;
        }
        InputStream resourceAsStream2 = getClass().getResourceAsStream("/provider.txt");
        if (resourceAsStream2 != null) {
            StringBuffer stringBuffer2 = new StringBuffer();
            StringBuffer Trim2 = stringBuffer2;
            while (true) {
                try {
                    int i3 = resourceAsStream2.read();
                    if (i3 == -1) {
                        break;
                    } else {
                        Trim2 = stringBuffer2.append((char) i3);
                    }
                } catch (Exception e3) {
                    Trim2.printStackTrace();
                }
            }
            Trim2 = stringBuffer2.toString().trim();
            d = Trim2;
        }
        System.out.println(new StringBuffer("agent: ================").append(e).toString());
        System.out.println(new StringBuffer("provider: =============").append(d).toString());
        System.out.println(new StringBuffer("client pro : =======").append(c).toString());
        System.out.println(new StringBuffer("ban thuong ").append(b).toString());
    }

    public static String a(String str) throws IOException {
        try {
            HttpConnection httpConnectionOpen = Connector.open(str);
            httpConnectionOpen.setRequestMethod("GET");
            httpConnectionOpen.setRequestProperty("Content-Type", "//text plain");
            httpConnectionOpen.setRequestProperty("Connection", "close");
            if (httpConnectionOpen.getResponseCode() != 200) {
                return null;
            }
            String str2 = "";
            InputStream inputStreamOpenInputStream = httpConnectionOpen.openInputStream();
            int length = (int) httpConnectionOpen.getLength();
            if (length != -1) {
                byte[] bArr = new byte[length];
                inputStreamOpenInputStream.read(bArr);
                str2 = new String(bArr, "UTF-8");
            }
            return str2;
        } catch (IOException unused) {
            return null;
        }
    }

    protected void destroyApp(boolean z) {
    }

    protected void pauseApp() {
    }

    protected void startApp() {
    }

    public static void b(String str) {
        try {
            a.platformRequest(str);
            a.notifyDestroyed();
        } catch (Exception unused) {
        }
    }

    public static void a(String str, String str2, gj gjVar, gj gjVar2) {
        new Thread(new a(str2, str, gjVar, gjVar2)).start();
    }
}
