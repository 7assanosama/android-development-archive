package com.simWall.android;

import android.app.Activity;
import android.app.Dialog;
import android.app.WallpaperManager;
import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.net.Uri;
import android.provider.MediaStore;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;

public class ImageAdapter extends RecyclerView.Adapter<ImageAdapter.ViewHolder> {
    Activity context;
    private final ArrayList<File> mData;
    private final LayoutInflater mInflater;

    boolean mainAct;
    private ItemClickListener mClickListener;


    public ImageAdapter(Activity context, ArrayList<File> data, boolean mainAct) {
        this.context = context;
        this.mInflater = LayoutInflater.from(context);
        this.mData = data;
        this.mainAct = mainAct;
    }


    // inflates the row layout from xml when needed
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = mInflater.inflate(R.layout.img_item, parent, false);
        return new ViewHolder(view);
    }

    // binds the data to the TextView in each row
    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Bitmap bm = BitmapFactory.decodeFile(mData.get(holder.getAdapterPosition()).getAbsolutePath());
        holder.imageView.setImageBitmap(bm);
        if (itInFavorite(mData.get(holder.getAdapterPosition())))
            holder.fav.setColorFilter(Color.RED);

        holder.fav.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mClickListener.onItemClick();
                favWall(mData.get(holder.getAdapterPosition()), holder.getAdapterPosition());
                try {
                    if (itInFavorite(mData.get(holder.getAdapterPosition())))
                        holder.fav.setColorFilter(Color.RED);
                    else holder.fav.setColorFilter(Color.TRANSPARENT);
                } catch (Exception ignored) {
                }
            }
        });
        holder.setWall.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mClickListener.onItemClick();
                setWall(mData.get(holder.getAdapterPosition()));
            }
        });
        holder.save.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mClickListener.onItemClick();
                saveWall(mData.get(holder.getAdapterPosition()));
            }
        });

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mClickListener.onItemClick();
                Dialog dialog = new Dialog(context, R.style.WideDialog);
                dialog.setContentView(R.layout.view_dialog);
                dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
                ImageView img = dialog.findViewById(R.id.viewImg);
                img.setImageBitmap(bm);
                dialog.show();
            }
        });
    }

    public void removeAt(int position) {
        if (mainAct) return;
        mData.remove(position);
        notifyItemRemoved(position);
        notifyItemRangeChanged(position, mData.size());
    }

    // total number of rows
    @Override
    public int getItemCount() {
        return mData.size();
    }

    // stores and recycles views as they are scrolled off screen
    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imageView;
        ImageView fav;
        ImageView setWall;
        ImageView save;

        ViewHolder(View itemView) {
            super(itemView);
            imageView = itemView.findViewById(R.id.imgView);
            fav = itemView.findViewById(R.id.fav);
            setWall = itemView.findViewById(R.id.setWall);
            save = itemView.findViewById(R.id.save);
        }
    }

    @Override
    public int getItemViewType(int position) {
        return position;
    }

    void saveWall(File file) {
        ContentResolver cr = context.getContentResolver();
        ContentValues values = new ContentValues();
        values.put(MediaStore.Images.Media.TITLE, file.getName());
        values.put(MediaStore.Images.Media.DISPLAY_NAME, file.getName());
        values.put(MediaStore.Images.Media.DESCRIPTION, context.getString(R.string.app_name));
        values.put(MediaStore.MediaColumns.RELATIVE_PATH, "Pictures/" + context.getString(R.string.app_name));
        values.put(MediaStore.Images.Media.MIME_TYPE, "image/jpeg");
        // Add the date meta data to ensure the image is added at the front of the gallery
        values.put(MediaStore.Images.Media.DATE_ADDED, System.currentTimeMillis());
        values.put(MediaStore.Images.Media.DATE_TAKEN, System.currentTimeMillis());

        Uri url = null;

        try {
            url = cr.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values);

            Bitmap source = BitmapFactory.decodeFile(file.getAbsolutePath());

            if (source != null) {
                try (OutputStream imageOut = cr.openOutputStream(url)) {
                    source.compress(Bitmap.CompressFormat.JPEG, 100, imageOut);
                }

                long id = ContentUris.parseId(url);
                // create the matrix to scale it
                Matrix matrix = new Matrix();

                float scaleX = 50F / source.getWidth();
                float scaleY = 50F / source.getHeight();

                matrix.setScale(scaleX, scaleY);

                Bitmap thumb = Bitmap.createBitmap(source, 0, 0, source.getWidth(), source.getHeight(), matrix, true);

                ContentValues v = new ContentValues(4);
                v.put(MediaStore.Images.Thumbnails.KIND, MediaStore.Images.Thumbnails.MICRO_KIND);
                v.put(MediaStore.Images.Thumbnails.IMAGE_ID, (int) id);
                v.put(MediaStore.Images.Thumbnails.HEIGHT, thumb.getHeight());
                v.put(MediaStore.Images.Thumbnails.WIDTH, thumb.getWidth());

                Uri u = cr.insert(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, v);

                try {
                    OutputStream thumbOut = cr.openOutputStream(u);
                    thumb.compress(Bitmap.CompressFormat.JPEG, 100, thumbOut);
                    thumbOut.close();
                } catch (Exception ignored) {
                }
                makeToast(context.getString(R.string.save_done));
            } else {
                cr.delete(url, null, null);
                url = null;
            }
        } catch (Exception e) {
            if (url != null) {
                cr.delete(url, null, null);
            }
        }
    }

    void setWall(File file) {
        try {
            WallpaperManager myWallpaperManager = WallpaperManager.getInstance(context.getApplicationContext());
            myWallpaperManager.setBitmap(scaleCenterCrop(BitmapFactory.decodeFile(file.getAbsolutePath()), Resources.getSystem().getDisplayMetrics().heightPixels, Resources.getSystem().getDisplayMetrics().widthPixels));
            makeToast(context.getString(R.string.wallpaper_set));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    void favWall(File file, int position) {
        if (itInFavorite(file)) {
            removeAt(position);
            removeFromFavorite(file);
            return;
        }
        try {
            File dir = new File(context.getApplicationInfo().dataDir + File.separator + "fav" + File.separator);
            if (!dir.exists()) dir.mkdir();
            OutputStream outputStream = new FileOutputStream(new File(dir, file.getName()));
            InputStream inputStream = new FileInputStream(file);
            byte[] buffer = new byte[1024];
            int read;
            while ((read = inputStream.read(buffer)) != -1) {
                outputStream.write(buffer, 0, read);
            }
            outputStream.flush();
            outputStream.close();
            inputStream.close();
            makeToast(context.getString(R.string.added_to_favorite));
        } catch (Exception ignored) {
        }
    }

    boolean itInFavorite(File file) {
        return new File(new File(context.getApplicationInfo().dataDir + File.separator + "fav" + File.separator), file.getName()).exists();
    }

    void removeFromFavorite(File file) {
        try {
            File f = new File(new File(context.getApplicationInfo().dataDir + File.separator + "fav" + File.separator), file.getName());
            if (f.exists()) f.delete();
        } catch (Exception ignored) {
        }
    }

    void makeToast(String msg) {
        Toast.makeText(context, msg, Toast.LENGTH_LONG).show();
    }

    public Bitmap scaleCenterCrop(Bitmap source, int newHeight, int newWidth) {
        int sourceWidth = source.getWidth();
        int sourceHeight = source.getHeight();

        // Compute the scaling factors to fit the new height and width, respectively.
        // To cover the final image, the final scaling will be the bigger
        // of these two.
        float xScale = (float) newWidth / sourceWidth;
        float yScale = (float) newHeight / sourceHeight;
        float scale = Math.max(xScale, yScale);

        // Now get the size of the source bitmap when scaled
        float scaledWidth = scale * sourceWidth;
        float scaledHeight = scale * sourceHeight;

        // Let's find out the upper left coordinates if the scaled bitmap
        // should be centered in the new size give by the parameters
        float left = (newWidth - scaledWidth) / 2;
        float top = (newHeight - scaledHeight) / 2;

        // The target rectangle for the new, scaled version of the source bitmap will now
        // be
        RectF targetRect = new RectF(left, top, left + scaledWidth, top + scaledHeight);

        // Finally, we create a new bitmap of the specified size and draw our new,
        // scaled bitmap onto it.
        Bitmap dest = Bitmap.createBitmap(newWidth, newHeight, source.getConfig());
        Canvas canvas = new Canvas(dest);
        canvas.drawBitmap(source, null, targetRect, null);

        return dest;
    }

    // allows clicks events to be caught
    public void setClickListener(ItemClickListener itemClickListener) {
        this.mClickListener = itemClickListener;
    }

    // parent activity will implement this method to respond to click events
    public interface ItemClickListener {
        void onItemClick();
    }
}
