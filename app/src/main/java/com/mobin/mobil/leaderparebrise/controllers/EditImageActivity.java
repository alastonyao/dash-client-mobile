package com.mobin.mobil.leaderparebrise.controllers;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.preference.PreferenceManager;
import android.provider.MediaStore;
import android.support.annotation.NonNull;
import android.support.design.widget.Snackbar;
import android.support.v4.app.FragmentActivity;
import android.support.v7.app.AlertDialog;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.Toast;

import com.fxn.pix.Pix;
import com.fxn.utility.PermUtil;
import com.leaderparebrise.R;
import com.mobin.mobil.leaderparebrise.DataBase.DatabaseHandler;
import com.mobin.mobil.leaderparebrise.fragment.StickerBSFragment;
import com.mobin.mobil.leaderparebrise.gallaryclasses.Action;
import com.mobin.mobil.leaderparebrise.gallaryclasses.CustomGallery;
import com.nostra13.universalimageloader.cache.memory.impl.WeakMemoryCache;
import com.nostra13.universalimageloader.core.DisplayImageOptions;
import com.nostra13.universalimageloader.core.ImageLoader;
import com.nostra13.universalimageloader.core.ImageLoaderConfiguration;
import com.nostra13.universalimageloader.core.assist.ImageScaleType;
import com.theartofdev.edmodo.cropper.CropImage;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import ja.burhanrashid52.photoeditor.PhotoEditor;
import ja.burhanrashid52.photoeditor.PhotoEditorView;

import static com.mobin.mobil.leaderparebrise.controllers.PackageActivity1.SelectedImageURI;


public class EditImageActivity extends FragmentActivity implements View.OnClickListener,StickerBSFragment.StickerListener/*BaseActivity implements OnPhotoEditorListener,
        View.OnClickListener,
        StickerBSFragment.StickerListener*/ {

    private static final String TAG = EditImageActivity.class.getSimpleName();
    public static final String EXTRA_IMAGE_PATHS = "extra_image_paths";
    private PhotoEditor mPhotoEditor;
    private PhotoEditorView mPhotoEditorView;
    private StickerBSFragment mStickerBSFragment;
    private ImageView ivTakePhotos;

    private ProgressDialog mProgressDialog;
    ImageLoader imageLoader;
    DatabaseHandler db;

    /**
     * launch editor with multiple image
     *
     * @param context
     * @param imagesPath
     */
    public static void launch(Context context, ArrayList<String> imagesPath) {
        Intent starter = new Intent(context, EditImageActivity.class);
        starter.putExtra(EXTRA_IMAGE_PATHS, imagesPath);
        context.startActivity(starter);
    }

    /**
     * launch editor with single image
     *
     * @param context
     * @param imagePath
     */
    public static void launch(Context context, String imagePath) {
        ArrayList<String> imagePaths = new ArrayList<>();
        imagePaths.add(imagePath);
        launch(context, imagePaths);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        makeFullScreen();
        setContentView(R.layout.activity_edit_image);

        db=new DatabaseHandler(EditImageActivity.this);

        ImageView imgClose;
        ImageView imgSticker;
        ImageView imgUndo;
        ImageView imgRedo;
        ImageView imgSave;

        ivTakePhotos=(ImageView)findViewById(R.id.ivTakePhotos);

        mPhotoEditorView = findViewById(R.id.photoEditorView);

        imgClose = findViewById(R.id.imgClose);
        imgClose.setOnClickListener(this);

        imgSticker = findViewById(R.id.imgSticker);
        imgSticker.setOnClickListener(this);

        imgUndo = findViewById(R.id.imgUndo);
        imgUndo.setOnClickListener(this);

        imgRedo = findViewById(R.id.imgRedo);
        imgRedo.setOnClickListener(this);

        imgSave = findViewById(R.id.imgSave);
        imgSave.setOnClickListener(this);

        mStickerBSFragment = new StickerBSFragment();
        mStickerBSFragment.setStickerListener(this);


        if(!SelectedImageURI.equalsIgnoreCase(""))
        {
            try
            {
                String urlParh= SelectedImageURI;//;
                urlParh  = String.valueOf(urlParh).replace("file://", "" );

                File imgFile = new  File(urlParh);
                if (imgFile.exists())
                {
                    Bitmap myBitmap = BitmapFactory.decodeFile(imgFile.getAbsolutePath());
                    mPhotoEditorView.getSource().setImageBitmap(myBitmap);
                }else
                {
                    //Bitmap carIcon = BitmapFactory.decodeResource(getResources(), R.drawable.car_no_options);
                    //mPhotoEditorView.getSource().setImageBitmap(carIcon);
                }

            } catch (Exception e)
            {

            }

        }
        else
        {
            try {
                String urlParh = PackageActivity1.plumberJobsSession.getDamge_image();

                if(! urlParh.equalsIgnoreCase(""))
                {
                    urlParh = urlParh.replace("file://", "");
                    Uri imageUri = Uri.fromFile(new File(urlParh));
                    Bitmap bitmap = MediaStore.Images.Media.getBitmap(this.getContentResolver(), imageUri);
                    mPhotoEditorView.getSource().setImageBitmap(bitmap);
                }else
                {
                    //Bitmap carIcon = BitmapFactory.decodeResource(getResources(), R.drawable.car_no_options);
                    //mPhotoEditorView.getSource().setImageBitmap(carIcon);
                }

            } catch (Exception e) {

            }

        }

        mPhotoEditor = new PhotoEditor.Builder(this, mPhotoEditorView)
                .setPinchTextScalable(true) // set flag to make text scalable when pinch
                .build(); // build photo editor sdk

        initImageLoader();

        ivTakePhotos.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                Pix.start(EditImageActivity.this, 100, 10);
               // selectImage();
            }
        });

    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String permissions[], int[] grantResults) {
        switch (requestCode) {
            case PermUtil.REQUEST_CODE_ASK_MULTIPLE_PERMISSIONS: {
                // If request is cancelled, the result arrays are empty.
                if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                    Pix.start(EditImageActivity.this, 100, 10);
                } else {
                    Toast.makeText(EditImageActivity.this, "Approve permissions to open Pix ImagePicker", Toast.LENGTH_LONG).show();
                }
                return;
            }

            // other 'case' lines to check for other
            // permissions this app might request.
        }
    }


    // Alert dialog for select image
//    private void selectImage() {
//        final CharSequence[] items = { getResources().getString(R.string.camera), getResources().getString(R.string.choose_from_gallery),
//                getResources().getString(R.string.cancel) };
//        AlertDialog.Builder builder = new AlertDialog.Builder(EditImageActivity.this);
//        builder.setTitle(getResources().getString(R.string.select_photo));
//        builder.setItems(items, new DialogInterface.OnClickListener() {
//            @Override
//            public void onClick(DialogInterface dialog, int item) {
//                if (items[item].equals(getResources().getString(R.string.camera))) {
//                    Intent pictureIntent = new Intent( MediaStore.ACTION_IMAGE_CAPTURE);
//                    if(pictureIntent.resolveActivity(getPackageManager()) != null)
//                    {
//                        startActivityForResult(pictureIntent, 100);
//                    }
//                } else if (items[item].equals(getResources().getString(R.string.choose_from_gallery))) {
//                    Intent i = new Intent(Action.ACTION_MULTIPLE_PICK);
//                    startActivityForResult(i, 200);
//                } else if (items[item].equals(getResources().getString(R.string.cancel))) {
//                    dialog.dismiss();
//                }
//            }
//        });
//        builder.show();
//    }

    private void initImageLoader() {
        DisplayImageOptions defaultOptions = new DisplayImageOptions.Builder()
                .cacheOnDisc().imageScaleType(ImageScaleType.EXACTLY_STRETCHED)
                .bitmapConfig(Bitmap.Config.RGB_565).build();
        ImageLoaderConfiguration.Builder builder = new ImageLoaderConfiguration.Builder(
                this).defaultDisplayImageOptions(defaultOptions).memoryCache(
                new WeakMemoryCache());

        ImageLoaderConfiguration config = builder.build();
        imageLoader = ImageLoader.getInstance();
        imageLoader.init(config);
        PackageActivity1.arrPhotoList = new ArrayList<CustomGallery>();
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        //Log.e("val", "requestCode ->  " + requestCode+"  resultCode "+resultCode);
        switch (requestCode) {
            case (100): {
                if (resultCode == Activity.RESULT_OK)
                {
                    ArrayList<String> returnValue = data.getStringArrayListExtra(Pix.IMAGE_RESULTS);

                    PackageActivity1.arrPhotoList = new ArrayList<CustomGallery>();

                    for (String string : returnValue) {
                        CustomGallery item = new CustomGallery();
                        item.sdcardPath = string;

                        PackageActivity1.arrPhotoList.add(item);
                        Log.d(TAG,"200 = "+item.sdcardPath);
                    }

                    Toast.makeText(EditImageActivity.this,"Total Photos="+PackageActivity1.arrPhotoList.size(),Toast.LENGTH_LONG).show();

                    //myAdapter.AddImage(returnValue);

                }
            }
            break;
        }
    }

/*    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == 100 && resultCode == RESULT_OK) {

            Bitmap photo = (Bitmap) data.getExtras().get("data");

            // CALL THIS METHOD TO GET THE URI FROM THE BITMAP
            Uri tempUri = getImageUri(getApplicationContext(), photo);
            Log.e("uri file= ", " "+tempUri);

            // CALL THIS METHOD TO GET THE ACTUAL PATH
            File finalFile = new File(getRealPathFromURI(tempUri));
            Log.e("final file= ", " "+finalFile);

            PackageActivity1.arrPhotoList = new ArrayList<CustomGallery>();
            CustomGallery item = new CustomGallery();
            item.sdcardPath = finalFile.toString();
            PackageActivity1.arrPhotoList.add(item);
            Toast.makeText(EditImageActivity.this,"Total Photos="+PackageActivity1.arrPhotoList.size(),Toast.LENGTH_LONG).show();
            Log.d(TAG,"100 = "+item.sdcardPath);



        } else if (requestCode == 200 && resultCode == RESULT_OK) {
            String[] all_path = data.getStringArrayExtra("all_path");

            PackageActivity1.arrPhotoList = new ArrayList<CustomGallery>();

            for (String string : all_path) {
                CustomGallery item = new CustomGallery();
                item.sdcardPath = string;

                PackageActivity1.arrPhotoList.add(item);
                Log.d(TAG,"200 = "+item.sdcardPath);
            }

            Toast.makeText(EditImageActivity.this,"Total Photos="+PackageActivity1.arrPhotoList.size(),Toast.LENGTH_LONG).show();
        }
    }*/

/*    // URI image path
    public Uri getImageUri(Context inContext, Bitmap inImage) {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        inImage.compress(Bitmap.CompressFormat.JPEG, 100, bytes);
        String path = MediaStore.Images.Media.insertImage(inContext.getContentResolver(), inImage, "Title", null);
        return Uri.parse(path);
    }

    // real path from URI
    public String getRealPathFromURI(Uri uri) {
        Cursor cursor = getContentResolver().query(uri, null, null, null, null);
        cursor.moveToFirst();
        int idx = cursor.getColumnIndex(MediaStore.Images.ImageColumns.DATA);
        return cursor.getString(idx);
    }

    private void onCaptureImageResult(Intent data) {
        Bitmap thumbnail = (Bitmap) data.getExtras().get("data");
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        thumbnail.compress(Bitmap.CompressFormat.JPEG, 90, bytes);
        File destination = new File(Environment.getExternalStorageDirectory(),
                System.currentTimeMillis() + ".jpg");
        FileOutputStream fo;
        try {
            destination.createNewFile();
            fo = new FileOutputStream(destination);
            fo.write(bytes.toByteArray());
            fo.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
        //ivImage.setImageBitmap(thumbnail);
    }*/

    @Override
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.imgUndo:
                if (!mPhotoEditor.isCacheEmpty()) {
                    mPhotoEditor.undo();
                }
                break;

            case R.id.imgRedo:
                if (!mPhotoEditor.isCacheEmpty()) {
                    mPhotoEditor.redo();
                }
                break;

            case R.id.imgSave:
                if (!mPhotoEditor.isCacheEmpty())
                {
                    //Toast.makeText(EditImageActivity.this,"Comming soon",Toast.LENGTH_LONG).show();
                    saveImage();
                }
                break;

            case R.id.imgClose:
//                if (!mPhotoEditor.isCacheEmpty())
//                {
                    AlertDialog.Builder builder1 = new AlertDialog.Builder(EditImageActivity.this);
                    builder1.setMessage("Voulez-vous enregistrer vos modifications ou le supprimer?");
                    builder1.setCancelable(true);

                    builder1.setPositiveButton("Retirer",new DialogInterface.OnClickListener()
                    {
                        public void onClick(DialogInterface dialog, int id)
                        {
                            dialog.cancel();
                            try
                            {
                                Bitmap carIcon = BitmapFactory.decodeResource(getResources(), R.drawable.car_no_options);
                                mPhotoEditorView.getSource().setImageBitmap(carIcon);
                                SelectedImageURI="";
                                PackageActivity1.imgSelectedCarImage.setImageBitmap(carIcon);
                                PackageActivity1.checkBoxSkipimage.setClickable(true);

                                PackageActivity1.plumberJobsSession.setDamge_image("");
                                PackageActivity1.plumberJobsSession.setDamge_image_arr("");
                                db.updateSessionJobs(PackageActivity1.plumberJobsSession);

                                onBackPressed();
                                finish();

                            } catch (Exception e)
                            {

                            }

                        }
                    });
                    builder1.setNegativeButton("sauvegarder",new DialogInterface.OnClickListener()
                    {
                        public void onClick(DialogInterface dialog, int id)
                        {
                            dialog.cancel();
                            saveImage();
                            //showSaveDialog();
                        }
                    });

                    AlertDialog alert11 = builder1.create();
                    alert11.show();

//                } else {
//                    onBackPressed();
//                }
                break;

            case R.id.imgSticker:
                mStickerBSFragment.show(getSupportFragmentManager(), mStickerBSFragment.getTag());
                break;

        }
    }

    @SuppressLint("MissingPermission")
    private void saveImage() {

        showLoading("Appliquer...");
        File file = new File(Environment.getExternalStorageDirectory()
                + File.separator + ""
                + System.currentTimeMillis() + ".png");
        try {
            file.createNewFile();
            mPhotoEditor.saveImage(file.getAbsolutePath(), new PhotoEditor.OnSaveListener() {
                @Override
                public void onSuccess(@NonNull String imagePath) {
                    hideLoading();
                    showSnackbar("Appliqué avec succès");

                    mPhotoEditorView.getSource().setImageURI(Uri.fromFile(new File(imagePath)));
                    SelectedImageURI=String.valueOf(Uri.fromFile(new File(imagePath)));
                    PackageActivity1.imgSelectedCarImage.setImageURI(Uri.fromFile(new File(imagePath)));
                    PackageActivity1.checkBoxSkipimage.setClickable(false);

                    PackageActivity1.plumberJobsSession.setDamge_image(SelectedImageURI);
                    //PackageActivity1.plumberJobsSession.setDamge_image_arr("");
                    db.updateSessionJobs(PackageActivity1.plumberJobsSession);

                    onBackPressed();
                    finish();
                }

                @Override
                public void onFailure(@NonNull Exception exception) {
                    hideLoading();
                    showSnackbar("Échec de l'enregistrement de l'image");
                }
            });
        } catch (IOException e) {
            e.printStackTrace();
        }

    }



    @Override
    public void onStickerClick(Bitmap bitmap) {
        mPhotoEditor.addImage(bitmap);

    }


    private void showSaveDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage("Voulez-vous quitter sans enregistrer l'image?");
        builder.setPositiveButton("sauvegarder", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                saveImage();
            }
        });
        builder.setNegativeButton("Annuler", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
            }
        });

        builder.setNeutralButton("Jeter", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                finish();
            }
        });
        builder.create().show();

    }



    public void makeFullScreen() {
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
    }

    void showLoading(@NonNull String message) {
        mProgressDialog = new ProgressDialog(this);
        mProgressDialog.setMessage(message);
        mProgressDialog.setProgressStyle(ProgressDialog.STYLE_SPINNER);
        mProgressDialog.setCancelable(false);
        mProgressDialog.show();
    }

    void hideLoading() {
        if (mProgressDialog != null) {
            mProgressDialog.dismiss();
        }
    }

    void showSnackbar(@NonNull String message) {
        View view = findViewById(android.R.id.content);
        if (view != null) {
            Snackbar.make(view, message, Snackbar.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
        }
    }
}
