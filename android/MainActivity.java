package io.github.wz211206.wordclaw;
import android.app.Activity;
import android.os.*;
import android.webkit.*;
import android.view.*;
import android.content.Intent;
import android.net.Uri;
import android.widget.*;
import android.speech.tts.TextToSpeech;
import java.util.Locale;
import java.io.*;

public class MainActivity extends Activity {
    private WebView web;
    private ValueCallback<Uri[]> choosing;
    private TextToSpeech tts;
    private volatile boolean ready;
    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        FrameLayout frame=new FrameLayout(this);
        web=new WebView(this);
        frame.addView(web);
        if(Build.VERSION.SDK_INT>=35)frame.setOnApplyWindowInsetsListener((v,w)->{
            android.graphics.Insets s=w.getInsets(WindowInsets.Type.systemBars()|WindowInsets.Type.displayCutout());
            v.setPadding(s.left,s.top,s.right,s.bottom);return WindowInsets.CONSUMED;
        });
        setContentView(frame);
        WebSettings s=web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setBlockNetworkLoads(true);
        s.setAllowContentAccess(false);
        s.setAllowFileAccess(false);
        web.setWebViewClient(new WebViewClient(){
            @Override public boolean shouldOverrideUrlLoading(WebView v,WebResourceRequest r){return true;}
        });
        web.setWebChromeClient(new WebChromeClient(){
            @Override public boolean onShowFileChooser(WebView v,ValueCallback<Uri[]> cb,FileChooserParams params){
                if(choosing!=null)choosing.onReceiveValue(null);
                choosing=cb;
                Intent intent=new Intent(Intent.ACTION_OPEN_DOCUMENT).addCategory(Intent.CATEGORY_OPENABLE).setType("*/*");
                try{startActivityForResult(intent,42);}
                catch(Exception ignored){cb.onReceiveValue(null);choosing=null;}
                return true;
            }
        });
        if("wordclaw".equals("wordclaw")){
            tts=new TextToSpeech(this,code->{if(code==TextToSpeech.SUCCESS && tts!=null){
                ready=tts.setLanguage(Locale.US)>=0;tts.setSpeechRate(.86f);
            }});
            web.addJavascriptInterface(new Reader(),"LocalReader");
        }
        try(InputStream in=getAssets().open("index.html");ByteArrayOutputStream data=new ByteArrayOutputStream()){
            byte[] buffer=new byte[8192];int n;
            while((n=in.read(buffer))!=-1)data.write(buffer,0,n);
            web.loadDataWithBaseURL("https://wordclaw.invalid/",data.toString("UTF-8"),"text/html","UTF-8",null);
        }catch(IOException ex){finish();}
    }
    @Override protected void onActivityResult(int code,int result,Intent data){
        super.onActivityResult(code,result,data);
        if(code==42&&choosing!=null){
            Uri u=data==null?null:data.getData();
            choosing.onReceiveValue(result==RESULT_OK&&u!=null&&"content".equals(u.getScheme())?new Uri[]{u}:null);
            choosing=null;
        }
    }
    public final class Reader{
        @JavascriptInterface public void speak(String text){
            if(text==null||text.length()>80)return;
            runOnUiThread(()->{
                if(!ready||tts==null||tts.speak(text,TextToSpeech.QUEUE_FLUSH,null,"word")==TextToSpeech.ERROR)
                    Toast.makeText(MainActivity.this,"请先启用系统英文语音包",Toast.LENGTH_SHORT).show();
            });
        }
    }
    @Override public void onBackPressed(){
        web.evaluateJavascript("(function(){const d=document.querySelector('dialog[open]');if(d){d.close();return true}return false})()",result->{
            if(!"true".equals(result))moveTaskToBack(true);
        });
    }
    @Override protected void onPause(){web.onPause();super.onPause();}
    @Override protected void onResume(){super.onResume();web.onResume();}
    @Override protected void onDestroy(){
        if(tts!=null)tts.shutdown();
        if(choosing!=null)choosing.onReceiveValue(null);
        web.destroy();super.onDestroy();
    }
}
