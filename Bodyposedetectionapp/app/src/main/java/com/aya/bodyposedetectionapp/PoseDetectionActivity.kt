package com.aya.bodyposedetectionapp

import android.content.ContextWrapper
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.drawable.BitmapDrawable
import android.os.Bundle
import android.util.Log
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.pose.Pose
import com.google.mlkit.vision.pose.PoseDetection
import com.google.mlkit.vision.pose.PoseLandmark
import com.google.mlkit.vision.pose.accurate.AccuratePoseDetectorOptions
import java.io.File
import kotlin.math.abs


class PoseDetectionActivity : AppCompatActivity() {
    private lateinit var imageView: ImageView
    private lateinit var result: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_pose_detection)

        imageView = findViewById(R.id.imageView)
        result = findViewById(R.id.result)

        val imgFile = File(ContextWrapper(applicationContext).filesDir.absolutePath + "/img.jpg")
        val myBitmap = BitmapFactory.decodeFile(imgFile.absolutePath)
        imageView.setImageBitmap(myBitmap)

        val options: AccuratePoseDetectorOptions = AccuratePoseDetectorOptions.Builder()
            .setDetectorMode(AccuratePoseDetectorOptions.SINGLE_IMAGE_MODE).build()

        val poseDetector = PoseDetection.getClient(options)

        val bitmap = (imageView.drawable as BitmapDrawable).bitmap
        val image = InputImage.fromBitmap(bitmap, 0)

        try {
            poseDetector.process(image).addOnSuccessListener {
                Toast.makeText(this, "Success ", Toast.LENGTH_LONG).show()

                processPose(it, bitmap)

            }.addOnFailureListener {
                Toast.makeText(this, "Failed", Toast.LENGTH_LONG).show()
            }
        } catch (_: Exception) {
        }
    }

    private fun processPose(pose: Pose, bitmap: Bitmap) {
        try {
            val bmbCpy = bitmap.copy(Bitmap.Config.ARGB_8888, true)
            val canvas = Canvas(bmbCpy)
            val paint = Paint()
            paint.strokeWidth = 9F

            val leftShoulder = pose.getPoseLandmark(PoseLandmark.LEFT_SHOULDER)
            val rightShoulder = pose.getPoseLandmark(PoseLandmark.RIGHT_SHOULDER)


            val leftHip = pose.getPoseLandmark(PoseLandmark.LEFT_HIP)
            val rightHip = pose.getPoseLandmark(PoseLandmark.RIGHT_HIP)


            val leftKnee = pose.getPoseLandmark(PoseLandmark.LEFT_KNEE)
            val rightKnee = pose.getPoseLandmark(PoseLandmark.RIGHT_KNEE)

            val leftHipP = leftHip?.position
            val lHipX = leftHipP?.x
            val lHipY = leftHipP?.y

            val rightHipP = rightHip?.position
            val rHipX = rightHipP?.x
            val rHipY = rightHipP?.y

            val leftShoulderP = leftShoulder?.position
            val lShoulderX = leftShoulderP?.x
            val lShoulderY = leftShoulderP?.y

            val rightShoulderP = rightShoulder?.position
            val rShoulderX = rightShoulderP?.x
            val rShoulderY = rightShoulderP?.y

            val leftKneeP = leftKnee?.position
            val lKneeX = leftKneeP?.x
            val lKneeY = leftKneeP?.y
            val rightKneeP = rightKnee?.position
            val rKneeX = rightKneeP?.x
            val rKneeY = rightKneeP?.y

            if ((abs(lHipX!! - rHipX!!) / 10) >= 5) {
                if (((abs(lShoulderX!! - lHipX) > abs(lHipX - rHipX) / 10) || (abs(rShoulderX!! - rHipX) > abs(
                        lHipX - rHipX
                    ) / 10))
                ) {
                    paint.color = Color.RED
                    result.setTextColor(Color.RED)
                    result.text = "Correct the way you sit, you will suffer from back and neck pain"
                } else {
                    paint.color = Color.GREEN
                    result.setTextColor(Color.GREEN)
                    result.text = "You are in the correct sitting position"
                }
            } else {
                paint.color = Color.GREEN
                result.setTextColor(Color.GREEN)
                result.text = "You are in the correct sitting position"
            }

            canvas.drawLine(lShoulderX!!, lShoulderY!!, lHipX, lHipY!!, paint)
            canvas.drawLine(rShoulderX!!, rShoulderY!!, rHipX, rHipY!!, paint)
            canvas.drawLine(rShoulderX, rShoulderY, lShoulderX, lShoulderY, paint)
            canvas.drawLine(lHipX, lHipY, rHipX, rHipY, paint)
            canvas.drawLine(rKneeX!!, rKneeY!!, rHipX, rHipY, paint)
            canvas.drawLine(lKneeX!!, lKneeY!!, lHipX, lHipY, paint)

            imageView.setImageBitmap(bmbCpy)
        } catch (_: Exception) {
            result.setTextColor(Color.RED)
            result.text = "No people were found in the photo"
        }
    }
}