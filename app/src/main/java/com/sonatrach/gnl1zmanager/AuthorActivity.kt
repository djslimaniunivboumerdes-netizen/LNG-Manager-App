package com.sonatrach.gnl1zmanager

     import android.content.Intent
     import android.net.Uri
     import android.os.Bundle
     import android.widget.Button
     import android.widget.Toast
     import androidx.appcompat.app.AppCompatActivity

     class AuthorActivity : AppCompatActivity() {
         override fun onCreate(savedInstanceState: Bundle?) {
             super.onCreate(savedInstanceState)
             setContentView(R.layout.activity_author)

             findViewById<Button>(R.id.btnEmail).setOnClickListener {
                 val email = "dj.slimani.univ.boumerdes@gmail.com"
                 val subject = "Contact depuis l'App LNG Manager"

                 val intent = Intent(Intent.ACTION_SENDTO).apply {
                     data = Uri.parse("mailto:")
                     putExtra(Intent.EXTRA_EMAIL, arrayOf(email))
                     putExtra(Intent.EXTRA_SUBJECT, subject)
                 }

                 try {
                     startActivity(intent)
                 } catch (e: Exception) {
                     Toast.makeText(this, "Aucune application email trouvée", Toast.LENGTH_SHORT).show()
                 }
             }
         }
     }