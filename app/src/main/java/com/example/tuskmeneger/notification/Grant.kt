package com.example.tuskmeneger.notification

import android.Manifest
import android.content.pm.LauncherApps
import android.content.pm.PackageManager
import android.os.Build
import android.util.Log
import androidx.activity.result.contract.ActivityResultContract
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.example.tuskmeneger.MainActivity
import java.security.Permission

class Grant(
   val activity: AppCompatActivity
) {
      private val Launcher = activity.registerForActivityResult(
          ActivityResultContracts.RequestPermission()
      ){ isGranted: Boolean ->
          if(isGranted){
              Log.d("NOFC","разрешение получено")
          }else{

          }
      }
      public fun Permission(){

        if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(activity.applicationContext, Manifest.permission.POST_NOTIFICATIONS) ==
                PackageManager.PERMISSION_GRANTED
            ) {
                Log.d("NOFC","разрешение есть")
            } else {

                Launcher.launch(Manifest.permission.POST_NOTIFICATIONS)
            }
        }
      }
}