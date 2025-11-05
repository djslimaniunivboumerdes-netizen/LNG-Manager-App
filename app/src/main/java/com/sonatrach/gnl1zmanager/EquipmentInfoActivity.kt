package com.sonatrach.gnl1zmanager

     import android.os.Bundle
     import android.widget.Button
     import android.widget.TextView
     import android.widget.Toast
     import androidx.appcompat.app.AppCompatActivity

     class EquipmentInfoActivity : AppCompatActivity() {

         override fun onCreate(savedInstanceState: Bundle?) {
             super.onCreate(savedInstanceState)
             setContentView(R.layout.activity_equipment_info)

             val code = intent.getStringExtra("code") ?: ""
             val designation = intent.getStringExtra("designation") ?: ""
             val pressure = intent.getStringExtra("pressure") ?: ""
             val serial = intent.getStringExtra("serial") ?: ""

             findViewById<TextView>(R.id.infoCode).text = code
             findViewById<TextView>(R.id.infoDesignation).text = "Désignation: $designation"
             findViewById<TextView>(R.id.infoPressure).text = "Pression: $pressure"
             findViewById<TextView>(R.id.infoSerie).text = "N° de Série: $serial"

             findViewById<Button>(R.id.btnOpenPid).setOnClickListener {
                 Toast.makeText(this, "Ouvrir P&ID depuis la page principale", Toast.LENGTH_SHORT).show()
             }
         }
     }