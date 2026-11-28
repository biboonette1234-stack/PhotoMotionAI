package com.photomotionai;
import android.app.*;import android.os.*;import android.content.*;import android.net.Uri;import android.graphics.*;import android.view.Gravity;import android.widget.*;import java.io.*;
public class MainActivity extends Activity {
 ImageView preview; Uri uri; EditText prompt; Button generate; TextView status; int purple=0xff8055ee;
 public void onCreate(Bundle b){super.onCreate(b); LinearLayout root=new LinearLayout(this);root.setOrientation(1);root.setPadding(22,20,22,20);root.setBackgroundColor(0xff171721);ScrollView sc=new ScrollView(this);sc.addView(root);setContentView(sc);
 TextView h=new TextView(this);h.setText("PhotoMotion AI");h.setTextSize(27);h.setTextColor(-1);h.setGravity(Gravity.CENTER);root.addView(h);
 preview=new ImageView(this);preview.setAdjustViewBounds(true);preview.setScaleType(ImageView.ScaleType.FIT_CENTER);preview.setMinimumHeight(260);root.addView(preview);
 Button pick=btn("Choisir une photo");root.addView(pick);pick.setOnClickListener(v->{Intent i=new Intent(Intent.ACTION_GET_CONTENT);i.setType("image/*");startActivityForResult(i,1);});
 prompt=new EditText(this);prompt.setTextColor(-1);prompt.setHintTextColor(0xffbbbbbb);prompt.setHint("Décris le mouvement (facultatif)");root.addView(prompt);
 Button preset=btn("Zoom cinématique");root.addView(preset);preset.setOnClickListener(v->prompt.setText("Zoom cinématique lent")); 
 generate=btn("Créer une vidéo MP4");root.addView(generate);status=new TextView(this);status.setTextColor(-1);status.setText("Animation simple avec zoom/panoramique, sans IA générative.");root.addView(status);
 generate.setOnClickListener(v->{if(uri==null){status.setText("Sélectionne d'abord une photo.");return;}generate.setEnabled(false);status.setText("Création en cours…");new Thread(()->{try{Bitmap src=decode(uri);File out=new File(getExternalFilesDir(Environment.DIRECTORY_MOVIES),"PhotoMotion-"+System.currentTimeMillis()+".mp4");MotionVideo.create(src,out);runOnUiThread(()->{status.setText("Vidéo enregistrée : "+out.getAbsolutePath());generate.setEnabled(true);new AlertDialog.Builder(this).setTitle("Vidéo créée").setMessage(out.getAbsolutePath()).setPositiveButton("OK",null).show();});}catch(Exception e){runOnUiThread(()->{status.setText("Échec : "+e.getMessage());generate.setEnabled(true);});}}).start();});
 }
 Bitmap decode(Uri u)throws Exception{return BitmapFactory.decodeStream(getContentResolver().openInputStream(u));}
 Button btn(String t){Button b=new Button(this);b.setText(t);b.setTextColor(-1);b.setBackgroundTintList(android.content.res.ColorStateList.valueOf(purple));return b;}
 protected void onActivityResult(int r,int c,Intent d){super.onActivityResult(r,c,d);if(r==1&&c==-1&&d!=null){uri=d.getData();preview.setImageURI(uri);status.setText("Photo sélectionnée. Prêt à créer.");}}
}
