package id.supercharts.ai;

import android.app.*;
import android.os.Bundle;
import android.graphics.*;
import android.view.*;
import android.view.inputmethod.*;
import android.widget.*;
import android.text.InputType;
import java.util.*;

public class MainActivity extends Activity {
  LinearLayout root, body, nav; EditText prompt; TextView output; ChartView chart;
  int page=0; double price=2650.0;
  int dp(float v){return (int)(v*getResources().getDisplayMetrics().density+.5f);}
  public void onCreate(Bundle b){super.onCreate(b); getWindow().setStatusBarColor(Color.rgb(12,16,24)); getWindow().setNavigationBarColor(Color.rgb(12,16,24)); show();}
  TextView text(String s,int size,int color){TextView t=new TextView(this);t.setText(s);t.setTextSize(size);t.setTextColor(color);t.setPadding(dp(10),dp(9),dp(10),dp(9));return t;}
  Button btn(String s){Button b=new Button(this);b.setText(s);b.setTextColor(Color.WHITE);b.setAllCaps(false);return b;}
  void show(){
    root=new LinearLayout(this);root.setOrientation(1);root.setBackgroundColor(Color.rgb(12,16,24));setContentView(root);
    TextView title=text("◈ SUPERCHARTS AI     •     v0.1 DEMO",18,Color.WHITE);title.setBackgroundColor(Color.rgb(17,23,34));root.addView(title);
    body=new LinearLayout(this);body.setOrientation(1);ScrollView sc=new ScrollView(this);sc.addView(body);root.addView(sc,new LinearLayout.LayoutParams(-1,0,1));
    nav=new LinearLayout(this);nav.setBackgroundColor(Color.rgb(23,29,41));String[] labels={"Chart","AI Assistant","Akun","Private Admin"};for(int i=0;i<4;i++){final int n=i;Button b=btn(labels[i]);b.setTextSize(10);b.setOnClickListener(v->{page=n;show();});nav.addView(b,new LinearLayout.LayoutParams(0,dp(55),1));}root.addView(nav);
    if(page==0) chartPage(); else if(page==1) aiPage(); else if(page==2) accountPage(); else adminPage();
  }
  void chartPage(){
    body.addView(text("XAUUSD  •  15m     2,650.00",20,Color.WHITE));chart=new ChartView();body.addView(chart,new LinearLayout.LayoutParams(-1,dp(330)));
    body.addView(text("Timeframe",13,Color.LTGRAY));LinearLayout row=new LinearLayout(this);for(String x:new String[]{"M1","M5","M15","M30","H1","H4","D1"})row.addView(btn(x),new LinearLayout.LayoutParams(0,dp(45),1));body.addView(row);
    body.addView(text("Indikator demo: EMA20. Chart masih menggunakan candle ilustratif, belum data pasar live.",12,0xffffc86b));
  }
  void aiPage(){
    body.addView(text("✦ AI ASSISTANT",20,Color.WHITE));body.addView(text("Ketik permintaan analisis atau setup. Contoh: Buat setup XAUUSD BUY RR 1:3",13,0xffaab6c8));
    LinearLayout quick=new LinearLayout(this);for(String s:new String[]{"Analisis market","Setup BUY 1:3","Setup SELL 1:3"}){Button b=btn(s);b.setTextSize(10);b.setOnClickListener(v->{prompt.setText(s);respond();});quick.addView(b,new LinearLayout.LayoutParams(0,dp(48),1));}body.addView(quick);
    prompt=new EditText(this);prompt.setSingleLine(false);prompt.setMinLines(2);prompt.setHint("Tulis perintah AI di sini...");prompt.setTextColor(Color.WHITE);prompt.setHintTextColor(0xff8995a8);body.addView(prompt);
    Button send=btn("Kirim perintah");send.setOnClickListener(v->respond());body.addView(send);
    output=text("AI Demo siap. Data harga dan jawaban masih simulasi lokal; model AI dan feed live belum terhubung.",14,Color.WHITE);body.addView(output);
  }
  void respond(){String q=prompt.getText().toString().toLowerCase(Locale.ROOT);boolean sell=q.contains("sell")||q.contains("short");double e=price, risk=3.0, sl=sell?e+risk:e-risk;double tp=sell?e-risk*3:e+risk*3;String result="Permintaan diterima.\n";
    if(q.contains("setup")||q.contains("entry")||q.contains("buy")||q.contains("sell")){result+="RANCANGAN SETUP SIMULASI\nArah: "+(sell?"SELL":"BUY")+"\nEntry: "+String.format(Locale.US,"%.2f",e)+"\nStop Loss: "+String.format(Locale.US,"%.2f",sl)+"\nTake Profit 1: "+String.format(Locale.US,"%.2f",tp)+"\nRisk/Reward: 1:3\n\n";}else result+="Analisis teknikal, multi-timeframe, support/resistance dan Fibonacci memerlukan data candle aktual.\n\n";
    result+="PERINGATAN: angka ini hanya contoh statis, bukan sinyal trading. Versi berikutnya perlu integrasi data live dan AI sungguhan.";output.setText(result);}
  void accountPage(){body.addView(text("PENGELOLAAN AKUN MT5",20,Color.WHITE));body.addView(text("Label akun",13,Color.LTGRAY));EditText a=new EditText(this);a.setHint("Nama akun");body.addView(a);EditText b=new EditText(this);b.setHint("Nomor login (opsional)");body.addView(b);EditText c=new EditText(this);c.setHint("Server broker");body.addView(c);body.addView(text("Versi ini hanya menyimpan label lokal. Belum melakukan autentikasi atau koneksi ke MetaTrader 5.",12,0xffffc86b));}
  void adminPage(){body.addView(text("PRIVATE ADMIN • LOKAL",20,Color.WHITE));EditText pin=new EditText(this);pin.setHint("Buat / masukkan PIN demo");pin.setInputType(InputType.TYPE_CLASS_NUMBER|InputType.TYPE_NUMBER_VARIATION_PASSWORD);body.addView(pin);Button save=btn("Simpan PIN lokal");save.setOnClickListener(v->{getPreferences(0).edit().putString("admin_pin",pin.getText().toString()).apply();Toast.makeText(this,"PIN demo tersimpan di perangkat",Toast.LENGTH_SHORT).show();});body.addView(save);body.addView(text("Ini hanya kunci lokal prototipe, bukan sistem keamanan produksi atau autentikasi server.",12,0xffffc86b));}
  class ChartView extends View {Paint p=new Paint(3);Random r=new Random(7);ChartView(){super(MainActivity.this);}protected void onDraw(Canvas c){super.onDraw(c);float w=getWidth(),h=getHeight();c.drawColor(Color.rgb(15,21,32));p.setColor(0xff29364a);for(int i=1;i<6;i++)c.drawLine(0,h*i/6,w,h*i/6,p);float v=h*.55f;for(int i=0;i<45;i++){float x=dp(8)+i*(w-dp(16))/45f;float o=v;v+=(r.nextFloat()-.48f)*dp(24);float cl=v;p.setColor(cl<o?0xffff647c:0xff20c997);c.drawLine(x,Math.min(o,cl)-dp(8),x,Math.max(o,cl)+dp(8),p);c.drawRect(x-dp(2),Math.min(o,cl),x+dp(3),Math.max(o,cl)+dp(1),p);}p.setColor(0xffe6b85c);p.setStrokeWidth(dp(2));c.drawLine(0,h*.48f,w,h*.48f,p);}}
}
